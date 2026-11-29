
package br.com.aluguel.controller;

import br.com.aluguel.model.PedidoAluguel;
import br.com.aluguel.model.Usuario;
import br.com.aluguel.repository.UsuarioRepository;
import br.com.aluguel.service.PedidoAluguelService;
import br.com.aluguel.service.AutomovelService;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pedidos")
public class PedidoAluguelController {

    private final PedidoAluguelService pedidoService;
    private final AutomovelService automovelService;
    private final UsuarioRepository usuarioRepository;

    public PedidoAluguelController(
            PedidoAluguelService pedidoService,
            AutomovelService automovelService,
            UsuarioRepository usuarioRepository) {
        this.pedidoService = pedidoService;
        this.automovelService = automovelService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public String listar(Authentication authentication, Model model) {
        Usuario usuario = buscarUsuario(authentication);

        boolean ehAgente = "AGENTE".equals(usuario.getTipo());
        model.addAttribute("ehAgente", ehAgente);

        if (ehAgente) {
            model.addAttribute("pedidos", pedidoService.listarTodos());
        } else {
            model.addAttribute("pedidos",
                    pedidoService.listarPorCliente(usuario.getPessoaId()));
        }

        return "pedidos/lista";
    }

    @GetMapping("/novo")
    public String novo(Authentication authentication, Model model) {
        Usuario usuario = buscarUsuario(authentication);

        if ("AGENTE".equals(usuario.getTipo())) {
            return "redirect:/pedidos";
        }

        PedidoAluguel pedido = new PedidoAluguel();
        pedido.setClienteId(usuario.getPessoaId());

        model.addAttribute("pedido", pedido);
        prepararFormulario(model);

        return "pedidos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("pedido") PedidoAluguel pedido,
            BindingResult resultado,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = buscarUsuario(authentication);

        if ("AGENTE".equals(usuario.getTipo())) {
            return "redirect:/pedidos";
        }

        pedido.setClienteId(usuario.getPessoaId());

        if (resultado.hasErrors()) {
            prepararFormulario(model);
            return "pedidos/formulario";
        }

        try {
            pedidoService.cadastrar(pedido);
            redirectAttributes.addFlashAttribute(
                    "mensagem", "Pedido cadastrado com sucesso!");
            return "redirect:/pedidos";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            prepararFormulario(model);
            return "pedidos/formulario";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(
            @PathVariable String id,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = buscarUsuario(authentication);

        if ("AGENTE".equals(usuario.getTipo())) {
            return "redirect:/pedidos";
        }

        try {
            model.addAttribute("pedido",
                    pedidoService.buscarPorIdDoCliente(id, usuario.getPessoaId()));
            prepararFormulario(model);
            return "pedidos/formulario";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/pedidos";
        }
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(
            @PathVariable String id,
            @Valid @ModelAttribute("pedido") PedidoAluguel pedido,
            BindingResult resultado,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = buscarUsuario(authentication);

        if ("AGENTE".equals(usuario.getTipo())) {
            return "redirect:/pedidos";
        }

        try {
            pedidoService.buscarPorIdDoCliente(id, usuario.getPessoaId());

            if (resultado.hasErrors()) {
                prepararFormulario(model);
                return "pedidos/formulario";
            }

            pedido.setClienteId(usuario.getPessoaId());
            pedidoService.atualizar(id, pedido);

            redirectAttributes.addFlashAttribute(
                    "mensagem", "Pedido atualizado com sucesso!");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/pedidos";
    }

    @PostMapping("/cancelar/{id}")
    public String cancelar(
            @PathVariable String id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = buscarUsuario(authentication);

        if ("AGENTE".equals(usuario.getTipo())) {
            return "redirect:/pedidos";
        }

        try {
            pedidoService.buscarPorIdDoCliente(id, usuario.getPessoaId());
            pedidoService.cancelar(id);

            redirectAttributes.addFlashAttribute(
                    "mensagem", "Pedido cancelado com sucesso!");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/pedidos";
    }

    private Usuario buscarUsuario(Authentication authentication) {
        return usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException("Usuário não encontrado."));
    }

    private void prepararFormulario(Model model) {
        model.addAttribute("automoveis", automovelService.listarTodos());
    }
}
