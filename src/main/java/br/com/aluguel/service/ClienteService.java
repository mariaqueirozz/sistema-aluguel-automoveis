
package br.com.aluguel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.aluguel.model.Cliente;
import br.com.aluguel.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrar(Cliente cliente) {
        if (clienteRepository.existsByCpf(cliente.getCpf())) {
            throw new IllegalArgumentException("Já existe um cliente cadastrado com esse CPF.");
        }

        if (cliente.getVinculosEmpregaticios() != null &&
                cliente.getVinculosEmpregaticios().size() > 3) {
            throw new IllegalArgumentException("O cliente pode ter no máximo 3 vínculos empregatícios.");
        }

        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(String id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));
    }

    public Cliente atualizar(String id, Cliente clienteAtualizado) {
        Cliente cliente = buscarPorId(id);

        boolean cpfEmUso = !cliente.getCpf().equals(clienteAtualizado.getCpf())
                && clienteRepository.existsByCpf(clienteAtualizado.getCpf());

        if (cpfEmUso) {
            throw new IllegalArgumentException("Já existe outro cliente cadastrado com esse CPF.");
        }

        if (clienteAtualizado.getVinculosEmpregaticios() != null &&
                clienteAtualizado.getVinculosEmpregaticios().size() > 3) {
            throw new IllegalArgumentException("O cliente pode ter no máximo 3 vínculos empregatícios.");
        }

        clienteAtualizado.setId(id);
        return clienteRepository.save(clienteAtualizado);
    }

    public void excluir(String id) {
        clienteRepository.deleteById(id);
    }
}
