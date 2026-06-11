package com.cibertec.pedidoservice.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import com.cibertec.pedidoservice.config.RabbitMQConfig;

@Component
public class PedidoProducer {
	
	private final RabbitTemplate rabbitTemplate;

    public PedidoProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarMensaje(String mensaje) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.COLA_PEDIDOS, mensaje);
    }
}
