package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementtest {
	
	public static void main(String[] args) {
		
		Connection con = null;
		
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			
			String url = "jdbc:mysql://192.168.10.115:3306/dac80?useSSL = false & allowPublickeyRetrieval = true";
			con = DriverManager.getConnection(url,"dac80","welcome");
			
			if(con!=null)
			{
				System.out.println("connection done");
			}
			else {
				System.out.println("not connected");
			}
			//select data
			PreparedStatement pst = con.prepareStatement("Select * from myuser where uname=? and password=?");			
			String uname = "user1";
			String password = "user1";
			pst.setString(1,uname);
			pst.setString (2,password);
			
			ResultSet rs =pst.executeQuery();			
			if(rs.next()){
				System.out.println("user found");
			}
			else {
				System.out.println("user not found");
			}
			
			//insert data
			
			String uname1="user4";
			String passwd1="user4";
		    String role="user";
		    
		    PreparedStatement pst1=con.prepareStatement("insert into myuser values(?,?,?)") ;
		    	  pst1.setString(1, uname1);
		    	  pst1.setString(2,passwd1);
		    	  pst1.setString(3,role);
		    int n= pst1.executeUpdate();
		    	  if(n>0) {
		    		  System.out.println("insertion done");
		    	  }else {
		    		  System.out.println("insertion not done");
		    	  }    
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		finally {
				try {
					if (con!=null) {

					con.close();
				}
				}catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		
		
	}

}
