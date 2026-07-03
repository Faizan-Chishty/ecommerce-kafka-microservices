package com.legendit.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.legendit.dto.OrderRequest;
import com.legendit.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {

		this.orderService = orderService;
	}
	
	@PostMapping
	public ResponseEntity<String>placeOrder(@RequestBody OrderRequest orderRequest){
		orderService.placeOrder(orderRequest);
		return ResponseEntity.ok("Order Placed Successfully...");
	}

}
