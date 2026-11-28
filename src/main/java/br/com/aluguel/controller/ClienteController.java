
package br.com.aluguel.controller;

import br.com.aluguel.model.Cliente;
import br.com.aluguel.model.VinculoEmpregaticio;
import br.com.aluguel.service.ClienteService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        return "clientes/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        Cliente cliente = new Cliente();
        prepararFormulario(cliente);
        model.addAttribute("cliente", cliente);
        return "clientes/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("cliente") Cliente cliente,
                         BindingResult resultado,
                         RedirectAttributes redirectAttributes) {

        limparVinculos(cliente);

        if (resultado.hasErrors()) {
            prepararFormulario(cliente);
            return "clientes/formulario";
        }

        try {
            clienteService.cadastrar(cliente);
            redirectAttributes.addFlashAttribute("mensagem", "Cliente cadastrado com sucesso!");
            return "redirect:/clientes";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/clientes/novo";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        Cliente cliente = clienteService.buscarPorId(id);
        prepararFormulario(cliente);
        model.addAttribute("cliente", cliente);
        return "clientes/formulario";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable String id,
                            @Valid @ModelAttribute("cliente") Cliente cliente,
                            BindingResult resultado,
                            RedirectAttributes redirectAttributes) {

        limparVinculos(cliente);

        if (resultado.hasErrors()) {
            prepararFormulario(cliente);
            return "clientes/formulario";
        }

        try {
            clienteService.atualizar(id, cliente);
            redirectAttributes.addFlashAttribute("mensagem", "Cliente atualizado com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/clientes";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable String id, RedirectAttributes redirectAttributes) {
        clienteService.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Cliente excluído com sucesso!");
        return "redirect:/clientes";
    }

    private void prepararFormulario(Cliente cliente) {
        if (cliente.getVinculosEmpregaticios() == null) {
            cliente.setVinculosEmpregaticios(new ArrayList<>());
        }

        while (cliente.getVinculosEmpregaticios().size() < 3) {
            cliente.getVinculosEmpregaticios().add(new VinculoEmpregaticio());
        }
    }

    private void limparVinculos(Cliente cliente) {
        List<VinculoEmpregaticio> vinculos = cliente.getVinculosEmpregaticios();

        if (vinculos != null) {
            vinculos.removeIf(vinculo ->
                    vinculo == null ||
                    ((vinculo.getEntidadeEmpregadora() == null ||
                      vinculo.getEntidadeEmpregadora().isBlank()) &&
                     vinculo.getRendimento() == null)
            );
        }
    }
}
