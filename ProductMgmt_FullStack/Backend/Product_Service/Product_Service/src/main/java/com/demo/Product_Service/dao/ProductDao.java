package com.demo.Product_Service.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.Product_Service.model.Product;

@Repository
public interface ProductDao extends JpaRepository<Product, Integer> {

}
