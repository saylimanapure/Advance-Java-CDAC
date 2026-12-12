package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.ProductDao;
import com.demo.model.Product;

import jakarta.validation.Valid;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	ProductDao pdao;

	@Override
	public List<Product> getAllProduct() {
		
		return pdao.findAllProduct();
	}

	@Override
	public boolean insertNewProduct(@Valid Product p) {
		// TODO Auto-generated method stub
		return pdao.saveproduct(p);
	}

	


	
	
	

}
