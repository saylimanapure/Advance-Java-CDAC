package com.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.dto.ProductDto;
import com.demo.mapper.ProductMapper;
import com.demo.model.Product;
import com.demo.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService ps;
	
	@GetMapping("/products")
	public ResponseEntity<List<ProductDto>> getallProduct(){
		List<Product> plist = ps.getallproduct();
		
		List<ProductDto> list = new ArrayList<>();
				for(Product prod:plist) {
					ProductDto pdto = ProductMapper.toDto(prod);
					list.add(pdto);
				}
				return ResponseEntity.ok(list);
	}
	
	public ResponseEntity<ProductDto> getById(@PathVariable("pid") int pid){
		Product p = ps.getById(pid);
		ProductDto pdto = ProductMapper.toDto(p);
		return ResponseEntity.ok(pdto);
	}

}
