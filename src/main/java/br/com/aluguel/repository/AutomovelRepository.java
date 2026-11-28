
package br.com.aluguel.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.com.aluguel.model.Automovel;

public interface AutomovelRepository extends MongoRepository<Automovel, String> {

    boolean existsByPlaca(String placa);

}
