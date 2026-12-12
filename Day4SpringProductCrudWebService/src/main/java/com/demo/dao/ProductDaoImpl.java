package com.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.model.Product;

@Repository
public class ProductDaoImpl implements ProductDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@Override
	public List<Product> findallproduct() {
		 List<Product> plist=jdbcTemplate.query("select * from product",(rs,rownum)->{
     		Product p=new Product();
				p.setPid(rs.getInt(1));
				p.setPname(rs.getString(2));
				p.setQty(rs.getInt(3));
				p.setPrice(rs.getDouble(4));
				p.setMfgdate(rs.getDate(5).toLocalDate());
				p.setCid(rs.getInt(6));
				p.setImagefilename(rs.getString(7));
				return p;
	});
       return plist;
	}

	@Override
	public Product findbyid(int pid) {
		// TODO Auto-generated method stub
		return null;
	}

}
