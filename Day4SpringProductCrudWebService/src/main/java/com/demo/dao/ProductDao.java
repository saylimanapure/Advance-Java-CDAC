package com.demo.dao;

import java.util.List;

import com.demo.model.Product;

public interface ProductDao {

	List<Product> findallproduct();

	Product findbyid(int pid);

	boolean saveProduct(Product p);

	boolean modifyProduct(Product p);

	boolean deleteProduct(int pid);

}
