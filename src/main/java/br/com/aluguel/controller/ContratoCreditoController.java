
package br.com.aluguel.controller;

import br.com.aluguel.model.ContratoCredito;
import br.com.aluguel.service.ContratoCreditoService;
import br.com.aluguel.service.AgenteService;
import br.com.aluguel.service.PedidoAluguelService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/contratos")
public class ContratoCreditoController {

    private final ContratoCreditoService contratoService;
    private final AgenteService agenteService;
    private final PedidoAluguelService pedidoService;

    public ContratoCreditoController(
            ContratoCreditoService contratoService,
            AgenteService agenteService,
            PedidoAluguelService pedidoService) {
        this.contratoService = contratoService;
        this.agenteService = agenteService;
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("contratos", contratoService.listarTodos());
        return "contratos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("contrato", new ContratoCredito());
        prepararFormulario(model);
        return "contratos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(
            @ModelAttribute("contrato") ContratoCredito contrato,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            System.out.println("INICIANDO CADASTRO DO CONTRATO");
            System.out.println("Pedido: " + contrato.getPedidoId());
            System.out.println("Banco: " + contrato.getBancoId());
            System.out.println("Valor: " + contrato.getValorFinanciado());
            System.out.println("Prazo: " + contrato.getPrazo());

            contratoService.cadastrar(contrato);

            System.out.println("CONTRATO CADASTRADO COM SUCESSO");

            redirectAttributes.addFlashAttribute(
                    "mensagem",
                    "Contrato de crédito cadastrado com sucesso!"
            );

            return "redirect:/contratos";

        } catch (Exception e) {
            System.out.println("ERRO AO CADASTRAR CONTRATO:");
            e.printStackTrace();

            model.addAttribute(
                    "erro",
                    "Erro ao cadastrar contrato: " + e.getMessage()
            );

            prepararFormulario(model);
            return "contratos/formulario";
        }
    }

    private void prepararFormulario(Model model) {
        model.addAttribute("agentes", agenteService.listarTodos()
                .stream()
                .filter(agente -> "Banco".equalsIgnoreCase(agente.getTipo()))
                .toList());

        model.addAttribute("pedidos", pedidoService.listarTodos()
                .stream()
                .filter(pedido -> "Aprovado".equals(pedido.getStatus()))
                .toList());
    }
}
