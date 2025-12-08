package com.petfriends.transporte.service;

import com.petfriends.transporte.domain.EntregaPedido;
import com.petfriends.transporte.event.PedidoAutorizadoParaEntregaEvent;
import com.petfriends.transporte.repository.EntregaPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EntregaPedidoService {

    private final EntregaPedidoRepository repository;

    @Transactional
    public void processar(PedidoAutorizadoParaEntregaEvent event) {
        EntregaPedido entrega = new EntregaPedido(
                event.pedidoId(),
                event.endereco(),
                event.destinatario(),
                event.dataAutorizacao(),
                event.observacoes()
        );

        repository.save(entrega);
    }
}
