
package br.com.aluguel.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import br.com.aluguel.model.Cliente;

public interface ClienteRepository extends MongoRepository<Cliente, String> {

    boolean existsByCpf(String cpf);

}
