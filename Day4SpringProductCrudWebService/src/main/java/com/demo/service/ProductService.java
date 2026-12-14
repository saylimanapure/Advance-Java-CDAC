package com.demo.service;

import java.util.List;

import com.demo.model.Product;

public interface ProductService {

	List<Product> getallproduct();

	Product getById(int pid);

	boolean insertNewProduct(Product p);

	boolean updateProduct(Product p);

	boolean deleteProduct(int pid);

}
