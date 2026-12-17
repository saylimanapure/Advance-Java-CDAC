package com.demo.SpringWebService.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.SpringWebService.model.Product;


public interface ProductDao extends JpaRepository<Product, Integer>{
	
	

}
