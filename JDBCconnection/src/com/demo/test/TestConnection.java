
package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class TestConnection {

    public static void main(String args[]) {

        Connection con = null;

        try {

            // Register Driver
            DriverManager.registerDriver(
                new com.mysql.cj.jdbc.Driver()
            );

            // Get Connection
            String url = "jdbc:mysql://localhost:3306/dac80?useSSL=false&allowPublicKeyRetrieval=true";

            con = DriverManager.getConnection( url, "root", "Workbench@1234");

            if (con != null) {
                System.out.println("connection done");
            } else {
                System.out.println("connection not done");
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {

            try {
                if (con != null) {
                    con.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
