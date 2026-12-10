package com.grocery.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.grocery.model.User;
import com.grocery.dao.UserDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);
        user.setAddress(address);
        user.setRole("CUSTOMER");
        
        UserDAO dao = new UserDAO();

        boolean status = dao.registerUser(user);

        if(status) {

            request.getSession().setAttribute(
                "message",
                "Registration successful! Please login."
            );

            response.sendRedirect("login.jsp");

        } else {

            request.getSession().setAttribute(
                "error",
                "Registration failed."
            );

            response.sendRedirect("register.jsp");
        }
    }
}