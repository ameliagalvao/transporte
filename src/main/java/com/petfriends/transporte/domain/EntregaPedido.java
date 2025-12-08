package com.petfriends.transporte.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Atua após a preparação concluída no Almoxarifado
 * A sua responsabilidade começa quando há a necessidade de transporte
 * O agregado Pedido orquestra a saga e envia um evento para iniciar o
 * transporte, após a preparação.
 */

@Entity
@Table(name = "entregas_pedidos")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EntregaPedido {

    @Id
    private UUID id;

    private UUID pedidoId;

    @Enumerated(EnumType.STRING)
    private StatusEntrega status;

    @Embedded
    private EnderecoEntrega endereco;

    private LocalDateTime dataSaida;
    private LocalDateTime dataEntrega;
    private LocalDateTime dataDevolucao;
    private String destinatario;
    private LocalDateTime dataAutorizacao;
    private String observacoes;

    public EntregaPedido(UUID pedidoId, EnderecoEntrega endereco, String destinatario, LocalDateTime dataAutorizacao, String observacoes) {
        this.destinatario = destinatario;
        this.id = UUID.randomUUID();
        this.pedidoId = pedidoId;
        this.dataAutorizacao = dataAutorizacao;
        this.observacoes = observacoes;
        this.endereco = endereco;
        this.status = StatusEntrega.AGUARDANDO_COLETA;
    }

    public void iniciarEntrega() {
        if (status != StatusEntrega.AGUARDANDO_COLETA) {
            throw new IllegalStateException("Transporte só pode iniciar a partir de 'AGUARDANDO_COLETA'.");
        }
        this.status = StatusEntrega.EM_TRANSITO;
        this.dataSaida = LocalDateTime.now();
    }

    public void registrarEntrega() {
        if (status != StatusEntrega.EM_TRANSITO) {
            throw new IllegalStateException("Só é possível concluir entrega se estiver em trânsito.");
        }
        this.status = StatusEntrega.ENTREGUE;
        this.dataEntrega = LocalDateTime.now();
    }

    public void registrarExtravio() {
        if (status != StatusEntrega.EM_TRANSITO) {
            throw new IllegalStateException("Extravio só pode ser registrado durante o transporte.");
        }
        this.status = StatusEntrega.EXTRAVIADO;
    }

    public void registrarDevolucao() {
        if (status != StatusEntrega.ENTREGUE) {
            throw new IllegalStateException("Devolução só pode ocorrer após entrega.");
        }
        this.status = StatusEntrega.DEVOLVIDO;
        this.dataDevolucao = LocalDateTime.now();
    }
}

