package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import com.demo.model.Product;

public class ProductDaoImpl implements ProductDao {
	
	static Connection con;
	static {
		con = DBUtil.getMyConnection();
	}
	
	
	@Override
	public boolean saveProduct(Product p) {
		
		String query = "insert into Product values(?,?,?,?,?,?,?)";
		PreparedStatement pst;
		try {
			 pst = con.prepareStatement(query);
			 pst.setInt(1, p.getPid());
			 pst.setString(2, p.getPname());
			 pst.setInt(3, p.getQty());
			 pst.setDouble(4, p.getPrice());
			 java.sql.Date sdt = java.sql.Date.valueOf(p.getMfgdate());
			 pst.setDate(5, sdt);
			 pst.setInt(6, p.getCid());
			 pst.setString(7,p.getPimagefile());
			 int n = pst.executeUpdate();
			 return n>0;
			 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		return false;
		
	}


	@Override
	public List<Product> findAll() {

		return null;
	}


	@Override
	public boolean deleteById(int id) {
		
		try {
			
			String q = "Delete from Product where pid = ?";
			PreparedStatement pst = con.prepareStatement(q);
			pst.setInt(1, id);
			
			int i = pst.executeUpdate();
			
			return i >0;
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}
	
	

}
