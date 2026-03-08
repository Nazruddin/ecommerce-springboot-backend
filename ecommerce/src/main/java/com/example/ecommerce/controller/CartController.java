package com.example.ecommerce.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.service.CartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
	
	private final CartService service;
	
	@PostMapping("/add")
	public Cart addTocart( @RequestParam Long productId, @RequestParam int quantity, Authentication auth) {
		
		String email = auth.getName();
		
		
		return service.addToCart(productId, quantity, email);
		
	}
	
	@GetMapping
	public Cart viewcart(Authentication auth) {
		String email = auth.getName();
		
		return service.getCart(email);
	}
	
}
