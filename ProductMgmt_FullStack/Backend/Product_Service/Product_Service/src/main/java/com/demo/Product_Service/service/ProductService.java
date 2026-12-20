package com.demo.Product_Service.service;

import java.util.List;

import com.demo.Product_Service.model.Product;

public interface ProductService {

	

	List<Product> getAllProducts();

	Product getProductById(int pid);

	boolean updateProduct(Product p);

	void deleteProduct(int pid);

	Product addProduct(Product p);

}
