package com.demo.SpringWebService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	
	@GetMapping("/hello")
	public String sayHello() {
		
		return " Hello from RestController spring boot " ;		
	}
	
	
	@GetMapping("/hi")
	public ResponseEntity<String> sayhello(){
		return ResponseEntity.ok("hii");		
	
	}
	
	

}
