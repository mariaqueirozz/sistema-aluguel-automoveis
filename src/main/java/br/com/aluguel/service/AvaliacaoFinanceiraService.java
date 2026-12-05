
package br.com.aluguel.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.aluguel.model.AvaliacaoFinanceira;
import br.com.aluguel.model.PedidoAluguel;
import br.com.aluguel.repository.AvaliacaoFinanceiraRepository;

@Service
public class AvaliacaoFinanceiraService {

    private final AvaliacaoFinanceiraRepository avaliacaoRepository;
    private final PedidoAluguelService pedidoService;

    public AvaliacaoFinanceiraService(
            AvaliacaoFinanceiraRepository avaliacaoRepository,
            PedidoAluguelService pedidoService) {
        this.avaliacaoRepository = avaliacaoRepository;
        this.pedidoService = pedidoService;
    }

    public AvaliacaoFinanceira registrar(AvaliacaoFinanceira avaliacao) {
        PedidoAluguel pedido = pedidoService.buscarPorId(avaliacao.getPedidoId());

        if (!"Em análise".equals(pedido.getStatus())) {
            throw new IllegalArgumentException("Este pedido não está disponível para avaliação.");
        }

        if (!"Aprovado".equals(avaliacao.getParecer())
                && !"Reprovado".equals(avaliacao.getParecer())) {
            throw new IllegalArgumentException("O parecer deve ser Aprovado ou Reprovado.");
        }

        avaliacao.setDataAnalise(LocalDate.now());

        AvaliacaoFinanceira salva = avaliacaoRepository.save(avaliacao);

        pedidoService.atualizarStatusComAgente(pedido.getId(), avaliacao.getParecer(), avaliacao.getAgenteId());

        return salva;
    }

    public List<AvaliacaoFinanceira> listarTodas() {
        return avaliacaoRepository.findAll();
    }

    public List<AvaliacaoFinanceira> listarPorPedido(String pedidoId) {
        return avaliacaoRepository.findByPedidoId(pedidoId);
    }

    public List<AvaliacaoFinanceira> listarPorAgente(String agenteId) {
        return avaliacaoRepository.findByAgenteId(agenteId);
    }
}
