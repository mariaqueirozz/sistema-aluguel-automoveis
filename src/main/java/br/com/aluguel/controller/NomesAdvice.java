package br.com.aluguel.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import br.com.aluguel.service.AgenteService;
import br.com.aluguel.service.AutomovelService;
import br.com.aluguel.service.ClienteService;

// Deixa disponível nas telas de pedidos e avaliações um mapa "id -> nome",
// para mostrar o nome do cliente, do carro e do agente em vez do ID.
@ControllerAdvice(assignableTypes = {
        PedidoAluguelController.class,
        AvaliacaoFinanceiraController.class
})
public class NomesAdvice {

    private final ClienteService clienteService;
    private final AutomovelService automovelService;
    private final AgenteService agenteService;

    public NomesAdvice(ClienteService clienteService,
                       AutomovelService automovelService,
                       AgenteService agenteService) {
        this.clienteService = clienteService;
        this.automovelService = automovelService;
        this.agenteService = agenteService;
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

        return nomes;
    }
}