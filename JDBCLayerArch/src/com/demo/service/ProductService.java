package com.demo.service;
import java.util.List;

import com.demo.model.Product;

public interface ProductService {

	boolean addnewProduct();

	List<Product> displayall();

	boolean deleteProductById(int id);

}
