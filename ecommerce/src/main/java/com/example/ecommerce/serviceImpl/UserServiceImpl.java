package com.example.ecommerce.serviceImpl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.ecommerce.dto.LoginRequest;
import com.example.ecommerce.dto.RegisterRequest;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.service.UserService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor 
public class UserServiceImpl implements UserService{

	private final UserRepository repo;
	
	private final PasswordEncoder passwordEncoder;
	
	@Override
	public User register(RegisterRequest request) {
		
		if(repo.findByEmail(request.getEmail()).isPresent()) {
			throw new RuntimeException("Email Already Exists");
		}
		
		User user = new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail()); 
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole("USER");
		
		return repo.save(user);
	}

	@Override
	public User login(LoginRequest request) {
		// TODO Auto-generated method stub
		User user = repo.findByEmail(request.getEmail()).orElseThrow( ()-> new RuntimeException("User Not Found"));
		
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid password");
		}
		return user;
	}

	
}
