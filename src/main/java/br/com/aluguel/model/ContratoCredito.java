
package br.com.aluguel.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Document(collection = "contratos")
public class ContratoCredito {

    @Id
    private String id;

    @NotBlank(message = "O pedido é obrigatório")
    private String pedidoId;

    @NotBlank(message = "O banco responsável é obrigatório")
    private String bancoId;

    @NotNull(message = "O valor financiado é obrigatório")
    private BigDecimal valorFinanciado;

    @NotNull(message = "O prazo é obrigatório")
    private Integer prazo;

    private String situacao;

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

    public String getBancoId() {
        return bancoId;
    }

    public void setBancoId(String bancoId) {
        this.bancoId = bancoId;
    }

    public BigDecimal getValorFinanciado() {
        return valorFinanciado;
    }

    public void setValorFinanciado(BigDecimal valorFinanciado) {
        this.valorFinanciado = valorFinanciado;
    }

    public Integer getPrazo() {
        return prazo;
    }

    public void setPrazo(Integer prazo) {
        this.prazo = prazo;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }
}
