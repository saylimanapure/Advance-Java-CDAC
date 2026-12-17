package com.demo.SpringWebService.controller;
import com.demo.SpringWebService.service.*;
import com.demo.SpringWebService.model.*;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
			return 
		}
		
		return null;
		
	}
	
	
	
	

}
