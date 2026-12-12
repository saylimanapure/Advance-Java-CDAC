package com.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.model.Product;

import jakarta.validation.Valid;

@Repository
public class ProductDaoImpl implements ProductDao{

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<Product> findAllProduct() {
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
	public boolean saveproduct(@Valid Product p) {
		
		int n=jdbcTemplate.update("insert into product values(?,?,?,?,?,?,?)",
				new Object[]{p.getPid(),p.getPname(),p.getQty(),
						p.getPrice(),p.getMfgdate(),p.getCid(),p.getImagefilename()});
		return n>0;
		
		
	}

	
		
		
	

}
