package com.example.ecommerce.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Map<String,String>> handleRuntime(RuntimeException ex){
		
		Map<String, String> error = new HashMap<>();
		
		error.put("error", ex.getMessage());
		
		return ResponseEntity.badRequest().body(error);
		
	}
}
