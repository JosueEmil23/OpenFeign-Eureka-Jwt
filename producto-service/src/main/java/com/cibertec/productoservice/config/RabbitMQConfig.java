package com.cibertec.productoservice.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
	
	public static final String COLA_PEDIDOS = "cola.pedidos";

    @Bean
    Queue colaPedidos() {
        return QueueBuilder.durable(COLA_PEDIDOS).build();
    }
}
