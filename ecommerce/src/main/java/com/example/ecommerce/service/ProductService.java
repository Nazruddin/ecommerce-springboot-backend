package com.example.ecommerce.service;

import java.util.List;

import com.example.ecommerce.entity.Product;

public interface ProductService {

	Product save(Product product);
	List<Product> getAll();
	Product getById( Long id);
	void delete(Long id);
}
