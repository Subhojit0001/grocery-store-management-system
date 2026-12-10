package com.grocery.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.grocery.model.User;
import com.grocery.util.DBConnection;

public class UserDAO {
	
	public boolean registerUser(User user) {

	    boolean status = false;

	    try {

	        Connection con = DBConnection.getConnection();

	        String query = "INSERT INTO USERS VALUES(USER_SEQ.NEXTVAL,?,?,?,?,?,?)";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, user.getName());
	        ps.setString(2, user.getEmail());
	        ps.setString(3, user.getPassword());
	        ps.setString(4, user.getPhone());
	        ps.setString(5, user.getAddress());
	        ps.setString(6, user.getRole());

	        int row = ps.executeUpdate();

	        if(row > 0) {
	            status = true;
	        }  

	    } catch(Exception e) {
	    	System.out.println(e.getMessage());
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
	public User loginUser(String email, String password) {

	    User user = null;

	    try {

	        Connection con = DBConnection.getConnection();

	        String query =
	                "SELECT * FROM USERS WHERE EMAIL=? AND PASSWORD=?";
	        

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, email);
	        ps.setString(2, password);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {

	            user = new User();
 
	            user.setUserId(rs.getInt("USER_ID"));
	            user.setName(rs.getString("NAME"));
	            user.setEmail(rs.getString("EMAIL"));
	            user.setPassword(rs.getString("PASSWORD"));
	            user.setPhone(rs.getString("PHONE"));
	            user.setAddress(rs.getString("ADDRESS"));
	            user.setRole(rs.getString("ROLE"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return user;
	}

	public boolean updateProfile(User user) {

	    boolean status = false;

	    try {

	        Connection con = DBConnection.getConnection();

	        String query =
	            "UPDATE USERS SET NAME=?, PASSWORD=?, PHONE=?, ADDRESS=? WHERE USER_ID=?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, user.getName());
	        ps.setString(2, user.getPassword());
	        ps.setString(3, user.getPhone());
	        ps.setString(4, user.getAddress());
	        ps.setInt(5, user.getUserId());

	        int row = ps.executeUpdate();

	        if(row > 0) {
	            status = true;
	        }

	    } catch(Exception e) {

	        e.printStackTrace();

	    }

	    return status;
	}
}