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

    public EntregaPedido(UUID pedidoId, EnderecoEntrega endereco) {
        this.id = UUID.randomUUID();
        this.pedidoId = pedidoId;
        this.endereco = endereco;
        this.status = StatusEntrega.AGUARDANDO_COLETA;
    }

    public void iniciarTransporte() {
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
        this.status = StatusEntrega.EXTRAVIADO;
    }

    public void registrarDevolucao() {
        this.status = StatusEntrega.DEVOLVIDO;
        this.dataDevolucao = LocalDateTime.now();
    }
}

