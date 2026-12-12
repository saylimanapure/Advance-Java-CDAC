package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.ProductDao;
import com.demo.model.Product;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	ProductDao pdao;
	
	@Override
	public List<Product> getallproduct() {
		// TODO Auto-generated method stub
		return pdao.findallproduct();
	}

	@Override
	public Product getById(int pid) {
		// TODO Auto-generated method stub
		return pdao.findbyid(pid);
	}

}
