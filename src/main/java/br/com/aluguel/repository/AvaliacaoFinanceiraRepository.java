
package br.com.aluguel.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.com.aluguel.model.AvaliacaoFinanceira;

public interface AvaliacaoFinanceiraRepository extends MongoRepository<AvaliacaoFinanceira, String> {

    List<AvaliacaoFinanceira> findByPedidoId(String pedidoId);

    List<AvaliacaoFinanceira> findByAgenteId(String agenteId);

}
