
package br.com.aluguel.controller;

import br.com.aluguel.model.Automovel;
import br.com.aluguel.service.AutomovelService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/automoveis")
public class AutomovelController {

    private final AutomovelService automovelService;

    public AutomovelController(AutomovelService automovelService) {
        this.automovelService = automovelService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("automoveis", automovelService.listarTodos());
        return "automoveis/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("automovel", new Automovel());
        return "automoveis/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("automovel") Automovel automovel,
                         BindingResult resultado,
                         RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            return "automoveis/formulario";
        }

        try {
            automovelService.cadastrar(automovel);
            redirectAttributes.addFlashAttribute("mensagem", "Automóvel cadastrado com sucesso!");
            return "redirect:/automoveis";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/automoveis/novo";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        model.addAttribute("automovel", automovelService.buscarPorId(id));
        return "automoveis/formulario";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable String id,
                            @Valid @ModelAttribute("automovel") Automovel automovel,
                            BindingResult resultado,
                            RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            return "automoveis/formulario";
        }

        try {
            automovelService.atualizar(id, automovel);
            redirectAttributes.addFlashAttribute("mensagem", "Automóvel atualizado com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/automoveis";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable String id, RedirectAttributes redirectAttributes) {
        automovelService.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Automóvel excluído com sucesso!");
        return "redirect:/automoveis";
    }
}
