package com.grocery.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.dao.UserDAO;
import com.grocery.model.User;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null){
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        if(user == null){
            response.sendRedirect("login.jsp");
            return;
        }

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String password = request.getParameter("password");

        user.setName(name);
        user.setPhone(phone);
        user.setAddress(address);

        // Keep old password if user leaves the field empty
        if(password != null && !password.trim().isEmpty()) {
            user.setPassword(password);
        }

        UserDAO dao = new UserDAO();

        boolean status = dao.updateProfile(user);

        if(status){

            session.setAttribute("user", user);

            session.setAttribute(
                "message",
                "Profile updated successfully!"
            );

            response.sendRedirect("profile");

        } else {

            session.setAttribute(
                "error",
                "Failed to update profile."
            );

            response.sendRedirect("editProfile");
        }
    }
}