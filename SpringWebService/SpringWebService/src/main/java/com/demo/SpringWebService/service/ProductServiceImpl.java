package com.demo.SpringWebService.service;

import java.util.List;
import java.util.Optional;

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
		return pdao.findAll();
	}

	@Override
	public Product getById(int pid) {
		Optional<Product> p = pdao.findById(pid);
		if(p.isPresent()) {
			return p.get();
		}
		return null;
	}

	@Override
	public List<Product> getByPrice(double lprice, double hprice) {
		List<Product> plist = pdao.getByPriceRange(lprice,hprice);
		return plist;
	}

	@Override
	public boolean addnewProduct(Product p) {
		Product pr = pdao.save(p);
		return pr!=null?true:false;
		
	}

	@Override
	public boolean updateProduct(Product p) {
		Optional<Product> op = pdao.findById(p.getPid());
		if(op.isPresent()) {
			Product pr = op.get();
			pr.setPname(p.getPname());
			pr.setQty(p.getQty());
			pr.setPrice(p.getPrice());
			pr.setCid(p.getCid());
			Product p1 = pdao.save(p);
			return true;
		}
		return false;
	}

	@Override
	public boolean deleteProduct(int pid) {
		Optional<Product> op = pdao.findById(pid);
		if(op.isPresent()) {
			Product p = op.get();
			pdao.delete(p);
			return true;
		}
		return false;
	}
	
	

}
