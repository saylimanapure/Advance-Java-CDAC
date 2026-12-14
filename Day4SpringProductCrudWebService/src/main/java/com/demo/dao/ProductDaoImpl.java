package com.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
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
	public boolean saveProduct(Product p) {
		
		int n = jdbcTemplate.update("insert into product values(?,?,?,?,?,?,?)", new Object[] { p.getPid(),p.getPname(), p.getQty() , p.getPrice() , 
				p.getMfgdate() , p.getCid() , p.getImagefilename() }); 
		
		return n>0;
	}
	
	
	
	@Override
	public Product findbyid(int pid) {
		
		try {
		Product p1 = jdbcTemplate.queryForObject("select * from product where pid=? ", new Object[] {pid}, new BeanPropertyRowMapper<>(Product.class));
		
		return p1; 
		} catch( EmptyResultDataAccessException e ) {
			System.out.println(e.getMessage());
			
			return null;
		}
		
	}


	@Override
	public boolean modifyProduct(Product p) {
		
		int n = jdbcTemplate.update("update product set qty=? ,price =? where pid=?",new Object[] {p.getQty(),p.getPrice(),p.getPid()});
		
		return n>0;
		
		
	}


	@Override
	public boolean deleteProduct(int pid) {
		
		int n = jdbcTemplate.update("delete from product where pid=?" , new Object[] {pid}); 
		
		return n>0;
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
