
package br.com.aluguel.controller;

import br.com.aluguel.model.PedidoAluguel;
import br.com.aluguel.service.PedidoAluguelService;
import br.com.aluguel.service.ClienteService;
import br.com.aluguel.service.AutomovelService;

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
    private final ClienteService clienteService;
    private final AutomovelService automovelService;

    public PedidoAluguelController(
            PedidoAluguelService pedidoService,
            ClienteService clienteService,
            AutomovelService automovelService) {
        this.pedidoService = pedidoService;
        this.clienteService = clienteService;
        this.automovelService = automovelService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "pedidos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("pedido", new PedidoAluguel());
        prepararFormulario(model);
        return "pedidos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("pedido") PedidoAluguel pedido,
                         BindingResult resultado,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            prepararFormulario(model);
            return "pedidos/formulario";
        }

        try {
            pedidoService.cadastrar(pedido);
            redirectAttributes.addFlashAttribute("mensagem", "Pedido cadastrado com sucesso!");
            return "redirect:/pedidos";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            prepararFormulario(model);
            return "pedidos/formulario";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        model.addAttribute("pedido", pedidoService.buscarPorId(id));
        prepararFormulario(model);
        return "pedidos/formulario";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable String id,
                            @Valid @ModelAttribute("pedido") PedidoAluguel pedido,
                            BindingResult resultado,
                            Model model,
                            RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            prepararFormulario(model);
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

    private void prepararFormulario(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("automoveis", automovelService.listarTodos());
    }
}
