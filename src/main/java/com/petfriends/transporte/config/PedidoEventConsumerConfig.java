package com.petfriends.transporte.config;

import com.petfriends.transporte.service.TransporteService;
import com.petfriends.transporte.event.PedidoAutorizadoParaEntregaEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
public class PedidoEventConsumerConfig {

    private final TransporteService transporteService;

    @Bean
    public Consumer<PedidoAutorizadoParaEntregaEvent> pedidoAutorizadoParaEntregaListener() {
        return evento -> transporteService.processarEnvio(evento);
    }

}