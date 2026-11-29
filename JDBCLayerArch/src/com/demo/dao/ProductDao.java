package com.demo.dao;

import java.util.List;

import com.demo.model.Product;

public interface ProductDao {

	boolean saveProduct(Product p);

	List<Product> findAll();

	boolean deleteById(int id);

	boolean updatebyid(Product p);

	Product displaybyid(int id);

	List<Product> displaybyprice(double price);

	List<Product> displaybycid(int cid);

	List<Product> displaysortedproduct();

}
