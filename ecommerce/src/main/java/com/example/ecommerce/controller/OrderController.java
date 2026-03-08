package com.example.ecommerce.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.entity.Order;
import com.example.ecommerce.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
	
	private final OrderService service;
	
	@PostMapping("/checkout")
	public Order checkout(Authentication auth) {
		String email = auth.getName();
		
		return service.placeOrder(email);
	}
	
	@GetMapping
	public List<Order> getMyOrders(Authentication auth){
		String email = auth.getName();
		
		return service.getOrders(email);
	}
	
}	
