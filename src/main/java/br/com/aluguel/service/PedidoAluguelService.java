
package br.com.aluguel.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.aluguel.model.PedidoAluguel;
import br.com.aluguel.repository.PedidoAluguelRepository;

@Service
public class PedidoAluguelService {

    private final PedidoAluguelRepository pedidoRepository;

    public PedidoAluguelService(PedidoAluguelRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public PedidoAluguel cadastrar(PedidoAluguel pedido) {
        validarPeriodo(pedido);
        pedido.setDataCriacao(LocalDate.now());
        pedido.setStatus("Em análise");
        return pedidoRepository.save(pedido);
    }

    public List<PedidoAluguel> listarTodos() {
        return pedidoRepository.findAll();
    }

    public List<PedidoAluguel> listarPorCliente(String clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }

    public List<PedidoAluguel> listarPendentes() {
        return pedidoRepository.findByStatus("Em análise");
    }

    public PedidoAluguel buscarPorId(String id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado."));
    }

    public PedidoAluguel buscarPorIdDoCliente(String id, String clienteId) {
        return pedidoRepository.findByIdAndClienteId(id, clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado."));
    }

    public PedidoAluguel atualizar(String id, PedidoAluguel pedidoAtualizado) {
        PedidoAluguel pedido = buscarPorId(id);

        if ("Cancelado".equals(pedido.getStatus())) {
            throw new IllegalArgumentException("Não é possível editar um pedido cancelado.");
        }

        validarPeriodo(pedidoAtualizado);
        pedidoAtualizado.setId(id);
        pedidoAtualizado.setClienteId(pedido.getClienteId());
        pedidoAtualizado.setDataCriacao(pedido.getDataCriacao());
        pedidoAtualizado.setStatus(pedido.getStatus());
        pedidoAtualizado.setAgenteId(pedido.getAgenteId());

        return pedidoRepository.save(pedidoAtualizado);
    }

    public void cancelar(String id) {
        PedidoAluguel pedido = buscarPorId(id);

        if ("Contrato em execução".equals(pedido.getStatus())) {
            throw new IllegalArgumentException("Não é possível cancelar um contrato em execução.");
        }

        pedido.setStatus("Cancelado");
        pedidoRepository.save(pedido);
    }

    public void atualizarStatus(String id, String status) {
        PedidoAluguel pedido = buscarPorId(id);

        if ("Cancelado".equals(pedido.getStatus())) {
            throw new IllegalArgumentException("Não é possível alterar o status de um pedido cancelado.");
        }

        pedido.setStatus(status);
        pedidoRepository.save(pedido);
    }

     public void atualizarStatusComAgente(String id, String status, String agenteId) {
        PedidoAluguel pedido = buscarPorId(id);

        if ("Cancelado".equals(pedido.getStatus())) {
            throw new IllegalArgumentException("Não é possível alterar o status de um pedido cancelado.");
        }

        pedido.setStatus(status);
        pedido.setAgenteId(agenteId); // agente responsável pela análise
        pedidoRepository.save(pedido);
    }

    private void validarPeriodo(PedidoAluguel pedido) {
        if (pedido.getDataInicio() == null || pedido.getDataFim() == null) {
            throw new IllegalArgumentException("As datas do aluguel são obrigatórias.");
        }

        if (pedido.getDataInicio().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data de início não pode ser anterior à data atual.");
        }

        if (pedido.getDataFim().isBefore(pedido.getDataInicio())) {
            throw new IllegalArgumentException("A data de término deve ser igual ou posterior à data de início.");
        }
    }
}
