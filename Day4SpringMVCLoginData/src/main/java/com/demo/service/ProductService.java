package com.demo.service;

import java.util.List;

import com.demo.model.Product;

import jakarta.validation.Valid;

public interface ProductService {

	List<Product> getAllProduct();

	boolean insertNewProduct(@Valid Product p);

	

	
	

}
