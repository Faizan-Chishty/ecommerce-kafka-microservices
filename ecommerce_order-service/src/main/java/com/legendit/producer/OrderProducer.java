package com.legendit.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.legendit.orderservice.dto.OrderEvent;

@Service
public class OrderProducer {

	private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

	public OrderProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void sendOrderEvent(OrderEvent orderEvent) {
		kafkaTemplate.send("order-created", orderEvent);

	}

}
