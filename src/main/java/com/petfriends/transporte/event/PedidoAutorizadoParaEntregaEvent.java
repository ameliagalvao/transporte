package com.petfriends.transporte.event;

import com.petfriends.transporte.domain.EnderecoEntrega;

import java.time.LocalDateTime;
import java.util.UUID;

public record PedidoAutorizadoParaEntregaEvent(
        UUID pedidoId,
        EnderecoEntrega endereco,
        String destinatario,
        LocalDateTime dataAutorizacao,
        String observacoes
) {}
