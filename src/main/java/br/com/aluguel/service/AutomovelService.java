
package br.com.aluguel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.aluguel.model.Automovel;
import br.com.aluguel.repository.AutomovelRepository;

@Service
public class AutomovelService {

    private final AutomovelRepository automovelRepository;

    public AutomovelService(AutomovelRepository automovelRepository) {
        this.automovelRepository = automovelRepository;
    }

    public Automovel cadastrar(Automovel automovel) {
        if (automovelRepository.existsByPlaca(automovel.getPlaca())) {
            throw new IllegalArgumentException("Já existe um automóvel cadastrado com essa placa.");
        }

        return automovelRepository.save(automovel);
    }

    public List<Automovel> listarTodos() {
        return automovelRepository.findAll();
    }

    public Automovel buscarPorId(String id) {
        return automovelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Automóvel não encontrado."));
    }

    public Automovel atualizar(String id, Automovel automovelAtualizado) {
        Automovel automovel = buscarPorId(id);

        boolean placaEmUso = !automovel.getPlaca().equals(automovelAtualizado.getPlaca())
                && automovelRepository.existsByPlaca(automovelAtualizado.getPlaca());

        if (placaEmUso) {
            throw new IllegalArgumentException("Já existe outro automóvel cadastrado com essa placa.");
        }

        automovelAtualizado.setId(id);
        return automovelRepository.save(automovelAtualizado);
    }

    public void excluir(String id) {
        automovelRepository.deleteById(id);
    }
}
