package com.example.ecommerce.service;

import com.example.ecommerce.dto.LoginRequest;
import com.example.ecommerce.dto.RegisterRequest;
import com.example.ecommerce.entity.User;

public interface UserService {
	
	User register(RegisterRequest request);
	User login(LoginRequest request);
}
