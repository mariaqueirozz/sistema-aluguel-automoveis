
package br.com.aluguel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.aluguel.model.ContratoCredito;
import br.com.aluguel.repository.ContratoCreditoRepository;

@Service
public class ContratoCreditoService {

    private final ContratoCreditoRepository contratoRepository;
    private final AgenteService agenteService;
    private final PedidoAluguelService pedidoService;

    public ContratoCreditoService(
            ContratoCreditoRepository contratoRepository,
            AgenteService agenteService,
            PedidoAluguelService pedidoService) {
        this.contratoRepository = contratoRepository;
        this.agenteService = agenteService;
        this.pedidoService = pedidoService;
    }

    public ContratoCredito cadastrar(ContratoCredito contrato) {
        var banco = agenteService.buscarPorId(contrato.getBancoId());

        if (!"Banco".equalsIgnoreCase(banco.getTipo())) {
            throw new IllegalArgumentException("O contrato deve ser vinculado a um agente do tipo Banco.");
        }

        var pedido = pedidoService.buscarPorId(contrato.getPedidoId());

        if (!"Aprovado".equals(pedido.getStatus())) {
            throw new IllegalArgumentException("Somente pedidos aprovados podem gerar contratos de crédito.");
        }

        contrato.setSituacao("Em execução");

        contrato = contratoRepository.save(contrato);

        pedidoService.atualizarStatus(contrato.getPedidoId(), "Contrato em execução");

        return contrato;
    }

    public List<ContratoCredito> listarTodos() {
        return contratoRepository.findAll();
    }

    public List<ContratoCredito> listarPorPedido(String pedidoId) {
        return contratoRepository.findByPedidoId(pedidoId);
    }

    public List<ContratoCredito> listarPorBanco(String bancoId) {
        return contratoRepository.findByBancoId(bancoId);
    }

    public ContratoCredito buscarPorId(String id) {
        return contratoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contrato não encontrado."));
    }
}
