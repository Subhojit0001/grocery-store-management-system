package com.grocery.test;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;

public class TestProductInsert {

    public static void main(String[] args) {

        Product product = new Product();

        product.setProductId(1);
        product.setProductName("Rice");
        product.setPrice(50.00);
        product.setStock(100);
        product.setCategory("Grains");
        product.setDescription("Premium Basmati Rice");

        ProductDAO dao = new ProductDAO();

        boolean status = dao.addProduct(product);

        if(status) {
            System.out.println("Product Added Successfully");
        } else {
            System.out.println("Product Addition Failed");
        }
    }
}