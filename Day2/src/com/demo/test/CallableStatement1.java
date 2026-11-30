

package com.demo.test;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class CallableStatement1 {

	public static void main(String[] args) {
		  Connection con=null;
    	  try {
    		
			   DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			
		   	   String url="jdbc:mysql://localhost:3306/test?useSSL=false&allowPublicKeyRetrieval=true";
	    	   con = DriverManager.getConnection(url,"root","root1234");
	    	    if(con != null) {
	    		  System.out.println("connection done");
	    		  
	    	  }else {
	    		  System.out.println("connection not done");
	    	  }
	    	    
	    	  CallableStatement cst = con.prepareCall("{call getcnt(?,?)}") ;
	    	  cst.setInt(1, 50);
	    	  cst.registerOutParameter(2, Types.INTEGER);
	    	  cst.execute();
	    	  int num=cst.getInt(2);
	    	  System.out.println("Num : "+num);
	    	    
	    	    
		  } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		  }finally {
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
