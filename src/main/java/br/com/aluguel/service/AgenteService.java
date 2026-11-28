
package br.com.aluguel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.aluguel.model.Agente;
import br.com.aluguel.repository.AgenteRepository;

@Service
public class AgenteService {

    private final AgenteRepository agenteRepository;

    public AgenteService(AgenteRepository agenteRepository) {
        this.agenteRepository = agenteRepository;
    }

    public Agente cadastrar(Agente agente) {
        if (agenteRepository.existsByCnpj(agente.getCnpj())) {
            throw new IllegalArgumentException("Já existe um agente cadastrado com esse CNPJ.");
        }

        return agenteRepository.save(agente);
    }

    public List<Agente> listarTodos() {
        return agenteRepository.findAll();
    }

    public Agente buscarPorId(String id) {
        return agenteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agente não encontrado."));
    }

    public Agente atualizar(String id, Agente agenteAtualizado) {
        Agente agente = buscarPorId(id);

        boolean cnpjEmUso = !agente.getCnpj().equals(agenteAtualizado.getCnpj())
                && agenteRepository.existsByCnpj(agenteAtualizado.getCnpj());

        if (cnpjEmUso) {
            throw new IllegalArgumentException("Já existe outro agente cadastrado com esse CNPJ.");
        }

        agenteAtualizado.setId(id);
        return agenteRepository.save(agenteAtualizado);
    }

    public void excluir(String id) {
        agenteRepository.deleteById(id);
    }
}
