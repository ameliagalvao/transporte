package com.petfriends.transporte.config;

import com.petfriends.transporte.service.EntregaPedidoService;
import com.petfriends.transporte.event.PedidoAutorizadoParaEntregaEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
public class PedidoEventConsumerConfig {

    @Bean
    public Consumer<PedidoAutorizadoParaEntregaEvent> consumer(EntregaPedidoService service) {
        return service::processar;
    }

}