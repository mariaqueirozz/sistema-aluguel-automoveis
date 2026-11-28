
package br.com.aluguel.controller;

import br.com.aluguel.model.PedidoAluguel;
import br.com.aluguel.service.PedidoAluguelService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pedidos")
public class PedidoAluguelController {

    private final PedidoAluguelService pedidoService;

    public PedidoAluguelController(PedidoAluguelService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "pedidos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("pedido", new PedidoAluguel());
        return "pedidos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("pedido") PedidoAluguel pedido,
                         BindingResult resultado,
                         RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            return "pedidos/formulario";
        }

        try {
            pedidoService.cadastrar(pedido);
            redirectAttributes.addFlashAttribute("mensagem", "Pedido cadastrado com sucesso!");
            return "redirect:/pedidos";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/pedidos/novo";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        model.addAttribute("pedido", pedidoService.buscarPorId(id));
        return "pedidos/formulario";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable String id,
                            @Valid @ModelAttribute("pedido") PedidoAluguel pedido,
                            BindingResult resultado,
                            RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            return "pedidos/formulario";
        }

        try {
            pedidoService.atualizar(id, pedido);
            redirectAttributes.addFlashAttribute("mensagem", "Pedido atualizado com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/pedidos";
    }

    @PostMapping("/cancelar/{id}")
    public String cancelar(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            pedidoService.cancelar(id);
            redirectAttributes.addFlashAttribute("mensagem", "Pedido cancelado com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/pedidos";
    }
}
