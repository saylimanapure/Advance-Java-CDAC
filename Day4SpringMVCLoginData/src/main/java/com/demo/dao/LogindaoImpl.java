package com.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.model.MyUser;

@Repository
public class LogindaoImpl implements Logindao{
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public MyUser authenticateUser(String uname, String pwd) {
	
		try {
			
		
		MyUser u = jdbcTemplate.queryForObject("select uname,role from myuser where uname=? and pwd=?" ,
				new Object[] {uname,pwd}, new BeanPropertyRowMapper<>(MyUser.class)
				);
		
		return u;
		}
		catch(EmptyResultDataAccessException e) {
			 System.out.println(e.getMessage());
			 return null;
		}
		
	}
	
	
	
}
