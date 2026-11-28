
package br.com.aluguel.controller;

import br.com.aluguel.model.Agente;
import br.com.aluguel.service.AgenteService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/agentes")
public class AgenteController {

    private final AgenteService agenteService;

    public AgenteController(AgenteService agenteService) {
        this.agenteService = agenteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("agentes", agenteService.listarTodos());
        return "agentes/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("agente", new Agente());
        return "agentes/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("agente") Agente agente,
                         BindingResult resultado,
                         RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            return "agentes/formulario";
        }

        try {
            agenteService.cadastrar(agente);
            redirectAttributes.addFlashAttribute("mensagem", "Agente cadastrado com sucesso!");
            return "redirect:/agentes";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/agentes/novo";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        model.addAttribute("agente", agenteService.buscarPorId(id));
        return "agentes/formulario";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable String id,
                            @Valid @ModelAttribute("agente") Agente agente,
                            BindingResult resultado,
                            RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            return "agentes/formulario";
        }

        try {
            agenteService.atualizar(id, agente);
            redirectAttributes.addFlashAttribute("mensagem", "Agente atualizado com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/agentes";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable String id, RedirectAttributes redirectAttributes) {
        agenteService.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Agente excluído com sucesso!");
        return "redirect:/agentes";
    }
}
