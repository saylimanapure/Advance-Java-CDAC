package com.demo.SpringWebService.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.demo.SpringWebService.model.Product;


public interface ProductDao extends JpaRepository<Product, Integer>{

	
	@Query(value="select * from product where price between :lprice and :hprice" , nativeQuery = true)
	List<Product> getByPriceRange(double lprice, double hprice);
	
	

}
