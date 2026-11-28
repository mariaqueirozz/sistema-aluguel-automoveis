
package br.com.aluguel.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.com.aluguel.model.ContratoCredito;

public interface ContratoCreditoRepository extends MongoRepository<ContratoCredito, String> {

    List<ContratoCredito> findByPedidoId(String pedidoId);

    List<ContratoCredito> findByBancoId(String bancoId);

}
