package br.com.aluguel.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import br.com.aluguel.service.AgenteService;
import br.com.aluguel.service.AutomovelService;
import br.com.aluguel.service.ClienteService;
import br.com.aluguel.service.PedidoAluguelService;

// Deixa disponível nas telas um mapa "id -> nome",
// para mostrar nomes em vez de IDs.
@ControllerAdvice(assignableTypes = {
        PedidoAluguelController.class,
        AvaliacaoFinanceiraController.class,
        ContratoCreditoController.class,
        AutomovelController.class
})
public class NomesAdvice {

    private final ClienteService clienteService;
    private final AutomovelService automovelService;
    private final AgenteService agenteService;
    private final PedidoAluguelService pedidoService;

    public NomesAdvice(ClienteService clienteService,
                       AutomovelService automovelService,
                       AgenteService agenteService,
                       PedidoAluguelService pedidoService) {
        this.clienteService = clienteService;
        this.automovelService = automovelService;
        this.agenteService = agenteService;
        this.pedidoService = pedidoService;
    }

    @ModelAttribute("nomes")
    public Map<String, String> nomes() {
        Map<String, String> nomes = new HashMap<>();

        clienteService.listarTodos()
                .forEach(c -> nomes.put(c.getId(), c.getNome()));

        automovelService.listarTodos()
                .forEach(a -> nomes.put(a.getId(),
                        a.getMarca() + " " + a.getModelo() + " (" + a.getPlaca() + ")"));

        agenteService.listarTodos()
                .forEach(a -> nomes.put(a.getId(), a.getNome()));

        // Pedido: "Nome do cliente • Carro"
        pedidoService.listarTodos().forEach(p -> nomes.put(p.getId(),
                nomes.getOrDefault(p.getClienteId(), "Cliente")
                        + " • "
                        + nomes.getOrDefault(p.getAutomovelId(), "Automóvel")));

        return nomes;
    }
}