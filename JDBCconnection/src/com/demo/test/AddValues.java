package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import java.sql.Statement;

public class AddValues {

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
    	    ResultSet rs=st.executeQuery("select * from connection");
    	   
    	    while(rs.next()) {
    	    	System.out.println(" Id - "+rs.getInt(1));
    	    	System.out.println(" Name - "+rs.getString(2));
    	    	System.out.println(" Qty - "+rs.getInt(3));
    	    	System.out.println(" price - "+rs.getDouble(4));
    	    	java.sql.Date dt=rs.getDate(5);
    	    	LocalDate ldt=dt.toLocalDate();
    	    	System.out.println(" MFGdate - "+ldt);
    	    	System.out.println(" -----------------------------");
    	    }
    	    
    	    
    	    int id=13;
    	    String nm="xyz";
    	    int qty=100;
    	    double price=5000;
    	    LocalDate ldt=LocalDate.now();
    	    String query="insert into connection values("+id+",'"+nm+"',"+qty+","+price+",'"+ldt.toString()+"')";
    	    System.out.println("Query : "+query);
    	    int num=st.executeUpdate(query);
    	    if(num>0) {
    	    	System.out.println("insertion done");
    	    }
    	    
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			
				try {
					if(con!=null) {
					con.close();
					}
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
		}
		
	}

}
