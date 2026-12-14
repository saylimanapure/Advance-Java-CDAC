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
	
		return pdao.findallproduct();
	}

	
	@Override
	public boolean insertNewProduct(Product p) {

		return pdao.saveProduct(p);
	}
	
	@Override
	public Product getById(int pid) {
		
		return pdao.findbyid(pid);
	}
	

	@Override
	public boolean updateProduct(Product p) {

		return pdao.modifyProduct(p);
	}

	@Override
	public boolean deleteProduct(int pid) {

		return pdao.deleteProduct(pid);
	}

}
