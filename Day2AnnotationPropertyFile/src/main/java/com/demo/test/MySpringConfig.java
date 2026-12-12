package com.demo.test;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.demo.model.Product;

@Configuration
public class MySpringConfig {
	
	@Bean
	public Product getProduct() {
		return new Product(11, "chair");
		
	}
	
	
}
