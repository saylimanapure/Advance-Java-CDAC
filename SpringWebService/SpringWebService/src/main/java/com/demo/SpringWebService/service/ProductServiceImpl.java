package com.demo.SpringWebService.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.SpringWebService.dao.ProductDao;
import com.demo.SpringWebService.model.Product;

@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductDao pdao;

	@Override
	public List<Product> getallproduct() {
		// TODO Auto-generated method stub
		return pdao.findAll();
	}
	
	

}
