
package br.com.aluguel.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;

@Document(collection = "avaliacoes")
public class AvaliacaoFinanceira {

    @Id
    private String id;

    @NotBlank(message = "O pedido é obrigatório")
    private String pedidoId;

    @NotBlank(message = "O agente é obrigatório")
    private String agenteId;

    private LocalDate dataAnalise = LocalDate.now();

    @NotBlank(message = "O parecer é obrigatório")
    private String parecer;

    @NotBlank(message = "A justificativa é obrigatória")
    private String justificativa;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(String pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getAgenteId() {
        return agenteId;
    }

    public void setAgenteId(String agenteId) {
        this.agenteId = agenteId;
    }

    public LocalDate getDataAnalise() {
        return dataAnalise;
    }

    public void setDataAnalise(LocalDate dataAnalise) {
        this.dataAnalise = dataAnalise;
    }

    public String getParecer() {
        return parecer;
    }

    public void setParecer(String parecer) {
        this.parecer = parecer;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }
}