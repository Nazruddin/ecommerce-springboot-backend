package com.example.ecommerce.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.entity.CartItem;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.OrderItem;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.service.OrderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
	
	private final CartRepository cartRepo;
	private final OrderRepository orderRepo;
	private final UserRepository userRepo;
	
	@Override
	public Order placeOrder(String userEmail) {
		
		User user = userRepo.findByEmail(userEmail).orElseThrow(()-> new RuntimeException("User Not Found"));
		
		Cart cart = cartRepo.findByUser(user).orElseThrow(()-> new RuntimeException("vcart Empty"));
		
		Order order = new Order();
		order.setUser(user);
		
		List<OrderItem> orderItems = new ArrayList<>();
		
		double total = 0;
		
		for(CartItem cartItem: cart.getItems()) {
			OrderItem item = new OrderItem();
			
			item.setOrder(order);
			item.setProduct(cartItem.getProduct());
			item.setQuantity(cartItem.getQuantity());
			item.setPrice(cartItem.getProduct().getPrice());
			
			total += cartItem.getQuantity() * cartItem.getProduct().getPrice();
			
			orderItems.add(item);
		}
		
		order.setItems(orderItems);
		order.setTotalAmount(total);
		
		cart.getItems().clear();
		
		return orderRepo.save(order);
	}

	@Override
	public List<Order> getOrders(String userEmail) {
		
		User user = userRepo.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User Not Found"));
		
		
		return orderRepo.findByUser(user);
	}
	
	
	
}
