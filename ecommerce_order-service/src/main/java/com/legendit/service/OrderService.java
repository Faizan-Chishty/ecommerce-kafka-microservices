package com.legendit.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.legendit.dto.OrderRequest;
import com.legendit.orderservice.dto.OrderEvent;
import com.legendit.producer.OrderProducer;

@Service
public class OrderService {
	
	
	private final OrderProducer orderProducer;

	public OrderService(OrderProducer orderProducer) {
		this.orderProducer = orderProducer;
	}
	
	
	 public void placeOrder(OrderRequest orderRequest) {

	        OrderEvent orderEvent = new OrderEvent();

	        orderEvent.setOrderId(UUID.randomUUID().toString());
	        orderEvent.setCustomerName(orderRequest.getCustomerName());
	        orderEvent.setProductName(orderRequest.getProductName());
	        orderEvent.setQuantity(orderRequest.getQuantity());
	        orderEvent.setPrice(orderRequest.getPrice());

	        orderProducer.sendOrderEvent(orderEvent);
	    }

}
