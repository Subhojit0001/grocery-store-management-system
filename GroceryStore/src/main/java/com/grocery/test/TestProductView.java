package com.grocery.test;

import java.util.List;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;

public class TestProductView {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        List<Product> products = dao.getAllProducts();

        for(Product product : products) {

            System.out.println(product.getProductId());
            System.out.println(product.getProductName());
            System.out.println(product.getPrice());
            System.out.println(product.getStock());
            System.out.println(product.getCategory());
            System.out.println(product.getDescription());

            System.out.println("-------------------");
        }
    }
}