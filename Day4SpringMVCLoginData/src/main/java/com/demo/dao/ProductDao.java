package com.demo.dao;

import java.util.List;

import com.demo.model.Product;

import jakarta.validation.Valid;

public interface ProductDao {

	List<Product> findAllProduct();

	boolean saveproduct(@Valid Product p);

	

}
