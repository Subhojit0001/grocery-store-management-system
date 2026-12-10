package com.grocery.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.dao.OrderDAO;
import com.grocery.model.CartItem;
import com.grocery.model.User;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user =
                (User) session.getAttribute("user");

        if(user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        if(!"CUSTOMER".equals(user.getRole())) {
            response.sendRedirect("viewProducts");
            return;
        }

        List<CartItem> cart =
                (List<CartItem>) session.getAttribute("cart");

        if(cart == null || cart.isEmpty()) {
            response.sendRedirect("cart");
            return;
        }

        double totalAmount = 0;

        for(CartItem item : cart) {
            totalAmount += item.getTotal();
        }

        OrderDAO dao = new OrderDAO();

        int orderId =
                dao.placeOrder(
                    user.getUserId(),
                    cart,
                    totalAmount
                );

        if(orderId > 0) {

            // Save order information for invoice
            session.setAttribute(
                "orderId",
                orderId
            );

            session.setAttribute(
                "orderTotal",
                totalAmount
            );

            // Clear cart after successful order
            session.removeAttribute("cart");

            response.sendRedirect("invoice");

        } else {

            session.setAttribute(
                "error",
                "Failed to place order."
            );

            response.sendRedirect("checkout");
        }
    }
}