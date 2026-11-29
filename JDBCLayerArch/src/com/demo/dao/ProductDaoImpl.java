package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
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
			e.printStackTrace();
		}		
		return false;
		
	}


	@Override
	public List<Product> findAll() {
		
		List<Product>plist = new ArrayList<>();
		try {
			String q = "select * from Product";
			PreparedStatement pst = con.prepareStatement(q);
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				int pid = rs.getInt(1);
				String pname = rs.getString(2);
				int qty = rs.getInt(3);
				double price = rs.getDouble(4);
				LocalDate mfgdate = rs.getDate(5).toLocalDate();
				int cid = rs.getInt(6);
				String pimagefile = rs.getString(7);
				
				Product p = new Product(pid,pname,qty,price,mfgdate,cid,pimagefile);
				plist.add(p);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}

		return plist;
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


	@Override
	public boolean updatebyid(Product p) {
		try {
		String q = "Update Product set pname=?, qty=?, price=?, mfgdate=?, cid=? , pimagefile=? where pid=? ";
		
		PreparedStatement pst = con.prepareStatement(q);
		
		pst.setString(1, p.getPname());
		pst.setInt(2, p.getQty());
		pst.setDouble(3, p.getPrice());
		
		java.sql.Date sdt = java.sql.Date.valueOf(p.getMfgdate());
		pst.setDate(4, sdt);
		
		pst.setInt(5,p.getCid());
		pst.setString(6, p.getPimagefile());
		pst.setInt(7, p.getPid());
		
		int n = pst.executeUpdate();
		return n>0;
		
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}


	@Override
	public Product displaybyid(int id) {
			try {
				String q = "Select * from Product where pid=?";
				PreparedStatement pst = con.prepareStatement(q);
				
				pst.setInt(1, id);
				ResultSet rs = pst.executeQuery();
				if(rs.next()) {
					int pid = rs.getInt(1);
					String pname = rs.getString(2);
					int qty = rs.getInt(3);
					double price = rs.getDouble(4);
					LocalDate mfgdate = rs.getDate(5).toLocalDate();
					int cid = rs.getInt(6);
					String pimagefile = rs.getString(7);
					
					Product p = new Product(pid,pname,qty,price,mfgdate,cid,pimagefile);
				return p;
				}
			}catch(Exception e){
				e.printStackTrace();
			}
		return null;
	}


	@Override
	public List<Product> displaybyprice(double price) {
		// TODO Auto-generated method stub
		
		List<Product> plist = new ArrayList<>();
		try {
			String q = "Select * from Product where price =?";
			PreparedStatement pst = con.prepareStatement(q);
			
			pst.setDouble(1,price);
			ResultSet rs = pst.executeQuery();
			while(rs.next()) {
				int pid = rs.getInt(1);
				String pname = rs.getString(2);
				int qty = rs.getInt(3);
				double pprice = rs.getDouble(4);
				LocalDate mfgdate = rs.getDate(5).toLocalDate();
				int cid = rs.getInt(6);
				String pimagefile = rs.getString(7);
				
				Product p = new Product(pid,pname,qty,pprice,mfgdate,cid,pimagefile);
				
				plist.add(p);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return plist;
	}


	@Override
	public List<Product> displaybycid(int cid) {
		// TODO Auto-generated method stub
		
		 List<Product> plist = new ArrayList<>();
		 
		 try {
		        String q = "select * from Product where cid = ?";

		        PreparedStatement pst = con.prepareStatement(q);
		        pst.setInt(1, cid);

		        ResultSet rs = pst.executeQuery();

		        while (rs.next()) {

		            int pid = rs.getInt(1);
		            String pname = rs.getString(2);
		            int qty = rs.getInt(3);
		            double price = rs.getDouble(4);
		            LocalDate mfgdate = rs.getDate(5).toLocalDate();
		            int pcid = rs.getInt(6);
		            String pimagefile = rs.getString(7);

		            Product p = new Product(
		                pid, pname, qty, price,
		                mfgdate, pcid, pimagefile
		            );

		            plist.add(p);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		 
		return plist;
	}


	@Override
	public List<Product> displaysortedproduct() {
		 List<Product> plist = new ArrayList<>();

		    try {
		        String q = "SELECT * FROM Product ORDER BY price ASC";

		        PreparedStatement pst = con.prepareStatement(q);
		        ResultSet rs = pst.executeQuery();

		        while (rs.next()) {

		            int pid = rs.getInt(1);
		            String pname = rs.getString(2);
		            int qty = rs.getInt(3);
		            double price = rs.getDouble(4);
		            LocalDate mfgdate = rs.getDate(5).toLocalDate();
		            int cid = rs.getInt(6);
		            String pimagefile = rs.getString(7);

		            Product p = new Product(
		                pid, pname, qty, price,
		                mfgdate, cid, pimagefile
		            );

		            plist.add(p);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return plist;
	}
	
	
	
	
	

}














