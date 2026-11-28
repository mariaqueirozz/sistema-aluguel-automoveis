
package br.com.aluguel.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import br.com.aluguel.model.Agente;

public interface AgenteRepository extends MongoRepository<Agente, String> {

    boolean existsByCnpj(String cnpj);

}
