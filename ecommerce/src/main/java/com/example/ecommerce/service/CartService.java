package com.example.ecommerce.service;

import com.example.ecommerce.entity.Cart;

public interface CartService {
	Cart addToCart(Long productId, int quantity,String userEmail);
	
	Cart getCart(String userEmail);
}
