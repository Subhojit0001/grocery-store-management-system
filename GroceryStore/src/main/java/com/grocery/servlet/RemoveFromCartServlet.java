package com.grocery.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.model.CartItem;
import com.grocery.model.User;

@WebServlet("/removeFromCart")
public class RemoveFromCartServlet extends HttpServlet {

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

        if (!"CUSTOMER".equals(user.getRole())) {
            response.sendRedirect("viewProducts");
            return;
        }

        int productId =
                Integer.parseInt(request.getParameter("id"));

        List<CartItem> cart =
                (List<CartItem>) session.getAttribute("cart");

        if (cart != null) {

            cart.removeIf(item ->
                item.getProduct().getProductId() == productId
            );

            session.setAttribute("cart", cart);
        }

        session.setAttribute(
                "message",
                "Product removed from cart."
        );

        response.sendRedirect("cart");
    }
}