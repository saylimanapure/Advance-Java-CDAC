package com.demo.service;
import java.util.List;

import com.demo.model.Product;

public interface ProductService {

	boolean addnewProduct();

	List<Product> displayall();

	boolean deleteProductById(int id);

	boolean updateProduct(Product p);

	Product displaybyid(int id);

	List<Product> displaybyprice(double price);

	List<Product> displaybycid(int cid);

	List<Product> displaySortedByPrice();

	

	

}
