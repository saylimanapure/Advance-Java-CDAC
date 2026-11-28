package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import java.sql.Statement;

public class SQLinjection {

	public static void main(String[] args) {

		Connection con = null;
		
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			
			String url = "jdbc:mysql://localhost:3306/dac80?useSSL=false&allowPublicKeyRetrieval=true";
			
			con = DriverManager.getConnection(url,"root","Workbench@1234");
			
			if(con!=null) {
				System.out.println("connection done");
			}
			else {
				System.out.println("not connected");
			}
			
			Statement st= con.createStatement();
			
			String name ="xxxx";
			String id ="ss";
			String query ="select* from connection where name='"+name+"' and id = '"+id+"'";
			System.out.println(query);
    	    ResultSet rs=st.executeQuery(query);
    	    
    	    while(rs.next()) {
    	    	System.out.println(rs.getString(1) +"," +rs.getString(2));
    	    }
    	   
    	  
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		finally {
			
				try {
					if (con!=null) {
					con.close();
					}} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		}
		
	}

}
