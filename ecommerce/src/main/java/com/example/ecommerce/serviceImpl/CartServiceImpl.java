package com.example.ecommerce.serviceImpl;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.entity.CartItem;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.service.CartService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService{
	
	private final CartRepository cartRepo;
	private final ProductRepository productRepo;
	private final UserRepository userRepo;
	
	
	
	@Override
	public Cart addToCart(Long productId, int quantity, String userEmail) {
		
		User user = userRepo.findByEmail(userEmail).orElseThrow();
		
		Cart cart = cartRepo.findByUser(user).orElseGet(()-> {
			
			Cart newCart = new Cart();
			newCart.setUser(user);
			newCart.setItems(new ArrayList<>());
			return cartRepo.save(newCart);
		});
		
		Product product = productRepo.findById(productId).orElseThrow();
		
		CartItem item = new CartItem();
		item.setCart(cart);
		item.setProduct(product);
		item.setQuantity(quantity);
		
		cart.getItems().add(item);
		
		
		
		return cartRepo.save(cart);
	}

	@Override
	public Cart getCart(String userEmail) {
		
		User user = userRepo.findByEmail(userEmail).orElseThrow();
		
		
		return cartRepo.findByUser(user).orElseThrow();
	}
	
	
}
