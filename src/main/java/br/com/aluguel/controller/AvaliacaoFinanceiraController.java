
package br.com.aluguel.controller;

import br.com.aluguel.model.AvaliacaoFinanceira;
import br.com.aluguel.service.AvaliacaoFinanceiraService;
import br.com.aluguel.service.PedidoAluguelService;
import br.com.aluguel.service.AgenteService;

import jakarta.validation.Valid;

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

    public AvaliacaoFinanceiraController(
            AvaliacaoFinanceiraService avaliacaoService,
            PedidoAluguelService pedidoService,
            AgenteService agenteService) {
        this.avaliacaoService = avaliacaoService;
        this.pedidoService = pedidoService;
        this.agenteService = agenteService;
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
    public String nova(@PathVariable String pedidoId, Model model) {
        AvaliacaoFinanceira avaliacao = new AvaliacaoFinanceira();
        avaliacao.setPedidoId(pedidoId);

        model.addAttribute("avaliacao", avaliacao);
        model.addAttribute("agentes", agenteService.listarTodos());

        return "avaliacoes/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("avaliacao") AvaliacaoFinanceira avaliacao,
                         BindingResult resultado,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            model.addAttribute("agentes", agenteService.listarTodos());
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
}
