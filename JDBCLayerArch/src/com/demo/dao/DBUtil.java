package com.demo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	static Connection con=null;
	public static Connection getMyConnection() {
		if(con==null) {
			try {
				DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
				 String url = "jdbc:mysql://192.168.10.115:3306/dac80?useSSL = false & allowPublickeyRetrieval = true";

					con = DriverManager.getConnection(url,"dac80","welcome");
					} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return con;
	}

}
