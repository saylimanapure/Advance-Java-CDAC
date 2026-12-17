package com.demo.SpringWebService.service;

import java.util.List;

import com.demo.SpringWebService.model.Product;

public interface ProductService {

	List<Product> getallproduct();

	Product getById(int pid);

	List<Product> getByPrice(double lprice, double hprice);

	boolean addnewProduct(Product p);

	boolean updateProduct(Product p);

	boolean deleteProduct(int pid);


}
