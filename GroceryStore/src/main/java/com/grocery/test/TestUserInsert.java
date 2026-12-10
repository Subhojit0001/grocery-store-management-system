package com.grocery.test;

import com.grocery.dao.UserDAO;
import com.grocery.model.User;

public class TestUserInsert {

    public static void main(String[] args) {

        User user = new User();

        user.setUserId(1);
        user.setName("Subh");
        user.setEmail("subh@gmail.com");
        user.setPassword("123456");
        user.setPhone("9876543210");
        user.setAddress("Asansol");
        user.setRole("CUSTOMER");

        UserDAO dao = new UserDAO();

        boolean status = dao.registerUser(user);

        if(status) {
            System.out.println("User Inserted Successfully");
        } else {
            System.out.println("Insertion Failed");
        }
    }
}