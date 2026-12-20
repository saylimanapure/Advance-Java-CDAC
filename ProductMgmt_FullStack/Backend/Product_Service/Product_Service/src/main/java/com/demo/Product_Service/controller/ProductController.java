package com.demo.Product_Service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.Product_Service.model.Product;
import com.demo.Product_Service.service.ProductService;

@CrossOrigin(origins= "http://localhost:5173")
@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	private ProductService ps;
	
	@GetMapping("/getproducts")
	public ResponseEntity<List<Product>> getallproduct(){
		
		List<Product> plist = ps.getAllProducts();
		return ResponseEntity.ok(plist);		
	}
	
	@GetMapping("/getproduct/{pid}")
	public ResponseEntity<Product> getProductById(@PathVariable int pid){
		Product p =ps.getProductById(pid);
		
		if(p!=null) {
			return ResponseEntity.ok(p);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	public ResponseEntity<String> addProduct(@RequestBody Product p){
		
		ps.addProduct(p);
		return ResponseEntity.ok("Product added Succesfully");
	}
	
	
	
	@PutMapping("/updateproducts/{pid}")
	public ResponseEntity<String> updateProduct(@RequestBody Product p){
		boolean status = ps.updateProduct(p);
		if(status) {
			return ResponseEntity.ok("data updated Succesfully");
		} else {
			return ResponseEntity.ok("Error Occurred");
		}
	}
	
	@DeleteMapping("/delete/{pid}")
	public ResponseEntity<Void> deleteProduct(@PathVariable int pid){
		ps.deleteProduct(pid);
		
		return ResponseEntity.noContent().build();
	}
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
