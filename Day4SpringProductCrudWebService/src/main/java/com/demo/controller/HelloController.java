package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	
	public HelloController() {
		System.out.println("HelloController");
	}
	
		
	@GetMapping("/hello")
	public String sayHello() {
		return "hello from hello Controller";
	}
	
	
	

	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
