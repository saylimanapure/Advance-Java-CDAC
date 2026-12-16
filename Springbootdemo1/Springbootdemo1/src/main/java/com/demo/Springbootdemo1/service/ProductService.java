package com.demo.Springbootdemo1.service;

import java.util.List;

import com.demo.Springbootdemo1.model.Product;

public interface ProductService {

	List<Product> getAllProducts();

	void addnewProduct(Product p);

	Product getbyid(int pid);

	void updateproduct(Product p);

	void deleteProduct(int pid);

}
