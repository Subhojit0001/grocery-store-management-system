package com.grocery.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;

import com.grocery.model.Product;
import com.grocery.util.DBConnection;

public class ProductDAO {
	
	public boolean addProduct(Product product) {

	    boolean status = false;

	    try {

	        Connection con = DBConnection.getConnection();

	        String query = "INSERT INTO PRODUCTS VALUES(?,?,?,?,?,?)";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, product.getProductId());
	        ps.setString(2, product.getProductName());
	        ps.setDouble(3, product.getPrice());
	        ps.setInt(4, product.getStock());
	        ps.setString(5, product.getCategory());
	        ps.setString(6, product.getDescription());

	        int row = ps.executeUpdate();

	        if(row > 0) {
	            status = true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;

	}
	public List<Product> getAllProducts() {

	    List<Product> products = new ArrayList<>();

	    try {

	        Connection con = DBConnection.getConnection();

	        String query = "SELECT * FROM PRODUCTS";

	        PreparedStatement ps = con.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        while(rs.next()) {

	            Product product = new Product();

	            product.setProductId(rs.getInt("PRODUCT_ID"));
	            product.setProductName(rs.getString("PRODUCT_NAME"));
	            product.setPrice(rs.getDouble("PRICE"));
	            product.setStock(rs.getInt("STOCK"));
	            product.setCategory(rs.getString("CATEGORY"));
	            product.setDescription(rs.getString("DESCRIPTION"));

	            products.add(product);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return products;
	}
	
	public Product getProductById(int id) {

	    Product product = null;

	    try {

	        Connection con = DBConnection.getConnection();

	        String query = "SELECT * FROM PRODUCTS WHERE PRODUCT_ID=?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {

	            product = new Product();

	            product.setProductId(rs.getInt("PRODUCT_ID"));
	            product.setProductName(rs.getString("PRODUCT_NAME"));
	            product.setPrice(rs.getDouble("PRICE"));
	            product.setStock(rs.getInt("STOCK"));
	            product.setCategory(rs.getString("CATEGORY"));
	            product.setDescription(rs.getString("DESCRIPTION"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return product;
	}
	
	public boolean updateProduct(Product product) {

	    boolean status = false;

	    try {

	        Connection con = DBConnection.getConnection();

	        String query = "UPDATE PRODUCTS SET PRODUCT_NAME=?, PRICE=?, STOCK=?, CATEGORY=?, DESCRIPTION=? WHERE PRODUCT_ID=?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, product.getProductName());
	        ps.setDouble(2, product.getPrice());
	        ps.setInt(3, product.getStock());
	        ps.setString(4, product.getCategory());
	        ps.setString(5, product.getDescription());
	        ps.setInt(6, product.getProductId());

	        int row = ps.executeUpdate();

	        if(row > 0) {
	            status = true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	public boolean deleteProduct(int id) {

	    boolean status = false;

	    try {

	        Connection con = DBConnection.getConnection();

	        String query =
	                "DELETE FROM PRODUCTS WHERE PRODUCT_ID=?";

	        PreparedStatement ps =
	                con.prepareStatement(query);

	        ps.setInt(1, id);

	        int row = ps.executeUpdate();

	        if(row > 0) {
	            status = true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	public List<Product> searchProducts(String keyword) {

	    List<Product> products = new ArrayList<>();

	    try {

	        Connection con = DBConnection.getConnection();

	        String query =
	                "SELECT * FROM PRODUCTS WHERE PRODUCT_NAME LIKE ?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, "%" + keyword + "%");

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            Product product = new Product();

	            product.setProductId(rs.getInt("PRODUCT_ID"));
	            product.setProductName(rs.getString("PRODUCT_NAME"));
	            product.setPrice(rs.getDouble("PRICE"));
	            product.setStock(rs.getInt("STOCK"));
	            product.setCategory(rs.getString("CATEGORY"));
	            product.setDescription(rs.getString("DESCRIPTION"));

	            products.add(product);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return products;
	}
}
