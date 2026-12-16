package com.demo.Springbootdemo1.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.Springbootdemo1.model.Product;

@Repository
public interface ProductDao extends JpaRepository<Product,Integer> {
	
	

}
