package com.demo.Springbootdemo1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Springbootdemo1.dao.ProductDao;
import com.demo.Springbootdemo1.model.Product;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	private ProductDao pdao;
	
	@Override
	public List<Product> getAllProducts() {
		return pdao.findAll();
	}

	@Override
	public void addnewProduct(Product p) {
		pdao.save(p);
		
	}

	@Override
	public Product getbyid(int pid) {
		Optional<Product> p = pdao.findById(pid);
		if(p.isPresent()) {
			return p.get();
		}
		return null;
	}

	
	@Override
	public void updateproduct(Product p) {
		Optional<Product> op = pdao.findById(p.getPid());
		
		if(op.isPresent()) {
			Product pr = op.get();
			pr.setPname(p.getPname());
			pr.setQty(p.getQty());
			pr.setPrice(p.getPrice());
			pr.setCid(p.getCid());
			pdao.save(p);
		}
		
	}

	@Override
	public void deleteProduct(int pid) {

		Optional<Product> op = pdao.findById(pid);
		if(op.isPresent()) {
			Product p = op.get();
			pdao.delete(p);
		}
	}
	
	
	
	

}
