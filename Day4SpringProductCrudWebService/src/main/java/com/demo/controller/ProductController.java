package com.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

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
	
	
	//Adding new PRODUCT
	@PostMapping("/products/{pid}")
	public ResponseEntity<String>insertProduct(@ModelAttribute ProductDto dto,
			@RequestParam("image") MultipartFile image){
			
		dto.setImage(image);
		Product p = ProductMapper.toEntity(dto);
		
		boolean status = ps.insertNewProduct(p);
		
		if(status) {
			return ResponseEntity.ok("Product Saved");
		}
		else {
			return ResponseEntity.status(500).body("Product not added");
		}		
	}
	 
	
	
	//UPDATE PRODUCT
	
	@PutMapping("/products/{pid}")
	public ResponseEntity<String> updateproduct(@ModelAttribute ProductDto dto,
			@RequestParam("image") MultipartFile image ){
		
		dto.setImage(image);
		Product p = ProductMapper.toEntity(dto);
		
		boolean status = ps.updateProduct(p);
		if(status) {
			return ResponseEntity.ok("Product updated");
		}
		else {
			return ResponseEntity.status(500).body("Product not found");
		}	
	}
	
	
	@DeleteMapping("/products/{pid}")
	public ResponseEntity<String> deleteproduct(@PathVariable ("pid") int pid ){
		
		boolean status = ps.deleteProduct(pid);
		if(status) {
			return ResponseEntity.ok("Product deleted");
		}
		else {
			return ResponseEntity.status(500).body("Product not found");
		}	
		
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
