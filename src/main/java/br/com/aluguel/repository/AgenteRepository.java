

package br.com.aluguel.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.com.aluguel.model.Agente;

public interface AgenteRepository extends MongoRepository<Agente, String> {

    boolean existsByCnpj(String cnpj);

    Optional<Agente> findByCnpj(String cnpj);
}
