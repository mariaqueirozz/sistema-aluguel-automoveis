
package br.com.aluguel.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.com.aluguel.model.PedidoAluguel;

public interface PedidoAluguelRepository extends MongoRepository<PedidoAluguel, String> {

    List<PedidoAluguel> findByClienteId(String clienteId);

    List<PedidoAluguel> findByStatus(String status);

}
