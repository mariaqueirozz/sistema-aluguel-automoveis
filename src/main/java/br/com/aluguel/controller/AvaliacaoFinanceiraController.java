package br.com.aluguel.controller;

import br.com.aluguel.model.AvaliacaoFinanceira;
import br.com.aluguel.model.Usuario;
import br.com.aluguel.repository.UsuarioRepository;
import br.com.aluguel.service.AvaliacaoFinanceiraService;
import br.com.aluguel.service.PedidoAluguelService;
import br.com.aluguel.service.AgenteService;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/avaliacoes")
public class AvaliacaoFinanceiraController {

    private final AvaliacaoFinanceiraService avaliacaoService;
    private final PedidoAluguelService pedidoService;
    private final AgenteService agenteService;
    private final UsuarioRepository usuarioRepository;

    public AvaliacaoFinanceiraController(
            AvaliacaoFinanceiraService avaliacaoService,
            PedidoAluguelService pedidoService,
            AgenteService agenteService,
            UsuarioRepository usuarioRepository) {
        this.avaliacaoService = avaliacaoService;
        this.pedidoService = pedidoService;
        this.agenteService = agenteService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("avaliacoes", avaliacaoService.listarTodas());
        return "avaliacoes/lista";
    }

    @GetMapping("/pendentes")
    public String pendentes(Model model) {
        model.addAttribute("pedidos", pedidoService.listarPendentes());
        return "avaliacoes/pendentes";
    }

    @GetMapping("/nova/{pedidoId}")
    public String nova(@PathVariable String pedidoId,
                       Authentication authentication,
                       Model model) {

        Usuario usuario = buscarUsuario(authentication);

        AvaliacaoFinanceira avaliacao = new AvaliacaoFinanceira();
        avaliacao.setPedidoId(pedidoId);
        avaliacao.setAgenteId(usuario.getPessoaId()); // agente logado

        model.addAttribute("avaliacao", avaliacao);
        prepararFormulario(model, usuario);

        return "avaliacoes/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("avaliacao") AvaliacaoFinanceira avaliacao,
                         BindingResult resultado,
                         Authentication authentication,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        Usuario usuario = buscarUsuario(authentication);

        // Ignora o que veio do formulário: o agente é sempre quem está logado
        avaliacao.setAgenteId(usuario.getPessoaId());

        if (resultado.hasErrors()) {
            prepararFormulario(model, usuario);
            return "avaliacoes/formulario";
        }

        try {
            avaliacaoService.registrar(avaliacao);
            redirectAttributes.addFlashAttribute("mensagem", "Avaliação registrada com sucesso!");
            return "redirect:/avaliacoes/pendentes";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/avaliacoes/pendentes";
        }
    }

    // Busca o usuário logado pelo e-mail
    private Usuario buscarUsuario(Authentication authentication) {
        return usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException("Usuário não encontrado."));
    }

    // Manda o nome do agente logado para a tela mostrar
    private void prepararFormulario(Model model, Usuario usuario) {
        model.addAttribute("agenteNome",
                agenteService.buscarPorId(usuario.getPessoaId()).getNome());
    }
}