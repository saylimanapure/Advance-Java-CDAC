package com.demo.Product_Service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.demo.Product_Service.dao.ProductDao;
import com.demo.Product_Service.model.Product;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	private ProductDao pdao;
	
	@Override
	public List<Product> getAllProducts() {
		return pdao.findAll();
	}
	
	@Override
	public Product addProduct(Product p) {
		
		return pdao.save(p);
		
	}

	@Override
	public Product getProductById(int pid) {
		Optional<Product> p = pdao.findById(pid);

		if (p.isPresent()) {
			return p.get();
		}

		return null;
	}

	@Override
	public boolean updateProduct(Product p) {
		Optional<Product> op = pdao.findById(p.getPid());
		
		if (op.isEmpty()) {
			return false;
		}

		Product prod = op.get();
		prod.setPname(p.getPname());
		prod.setQty(p.getQty());
		prod.setPrice(p.getPrice());
		prod.setMfgdate(p.getMfgdate());
		prod.setCid(p.getCid());

		pdao.save(prod);
		return true;
	}

	@Override
	public void deleteProduct(int pid) {
		if (!pdao.existsById(pid)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
		}

		pdao.deleteById(pid);
	}
	

	

}
