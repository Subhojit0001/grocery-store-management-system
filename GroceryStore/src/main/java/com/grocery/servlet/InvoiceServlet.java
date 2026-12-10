package com.grocery.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.model.User;

@WebServlet("/invoice")
public class InvoiceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Integer orderId =
                (Integer) session.getAttribute("orderId");

        Double orderTotal =
                (Double) session.getAttribute("orderTotal");

        if (orderId == null || orderTotal == null) {
            response.sendRedirect("viewProducts");
            return;
        }

        request.setAttribute("orderId", orderId);
        request.setAttribute("orderTotal", orderTotal);
        request.setAttribute("user", user);

        request.getRequestDispatcher("invoice.jsp")
               .forward(request, response);
    }
}