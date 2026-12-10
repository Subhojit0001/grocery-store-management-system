package com.grocery.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	private static Connection con;

    public static Connection getConnection() {

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE",
                    "system",
                    "manager");


        } catch (Exception e) {
        	System.out.println("DB Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        return con;
    }
}