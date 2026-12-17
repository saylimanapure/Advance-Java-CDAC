package com.demo.SpringWebService.controller;
import com.demo.SpringWebService.service.*;
import com.demo.SpringWebService.model.*;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService ps;
	
	@GetMapping("/getproducts")
	public ResponseEntity<List<Product>> getallproduct(){
		
		List<Product> plist = ps.getallproduct();
		
		return ResponseEntity.ok(plist);
		
	}
	
	@GetMapping("/products/{pid}")
	public ResponseEntity<Product> getById(@PathVariable int pid){
		
		Product p = ps.getById(pid);
		if(p!=null) {
			return ResponseEntity.ok(p);
		}else {
			return (ResponseEntity<Product>) ResponseEntity.notFound();
		}
		
	}
	
	@GetMapping("/products/{lprice}/{hprice}")
	public ResponseEntity<List<Product>> getByPrice(@PathVariable double lprice, @PathVariable double hprice){
		
		List<Product> p = ps.getByPrice(lprice,hprice);
		if(p!=null) {
			return ResponseEntity.ok(p);
		}else {
			return (ResponseEntity<List<Product>>) ResponseEntity.notFound();
		}
	}
	
	@PostMapping("/products/{pid}")
	public ResponseEntity<String> addProduct(@RequestBody Product p){
		boolean status = ps.addnewProduct(p);
		if(status) {
			return ResponseEntity.ok("data added Successfully");
		}
		else {
			return ResponseEntity.ok("Error occured");
		}
	}
	
	@PutMapping("/products/{pid}")
	public ResponseEntity<String> updateProduct(@RequestBody Product p){
		boolean status = ps.updateProduct(p);
		if(status) {
			return ResponseEntity.ok("data updated successfully");
		}
		else {
			return ResponseEntity.ok("Error occurred");
		}
	}
	
	@DeleteMapping("/products/{pid}")
	public ResponseEntity<String> deleteProduct(@PathVariable int pid){
		boolean status = ps.deleteProduct(pid);
		if(status) {
			return ResponseEntity.ok("data deleted successfully");
		}
		else {
			return ResponseEntity.ok("error occurred");
		}
	}
	
	
	
	
	
	

}
