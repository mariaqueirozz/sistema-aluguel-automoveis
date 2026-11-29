
package br.com.aluguel.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.com.aluguel.model.Cliente;

public interface ClienteRepository extends MongoRepository<Cliente, String> {

    boolean existsByCpf(String cpf);

    Optional<Cliente> findByCpf(String cpf);
}
