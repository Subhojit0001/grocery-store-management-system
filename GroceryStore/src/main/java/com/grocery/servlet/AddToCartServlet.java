package com.grocery.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.dao.ProductDAO;
import com.grocery.model.CartItem;
import com.grocery.model.Product;
import com.grocery.model.User;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        if(user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Only CUSTOMER can add products to cart
        if(!"CUSTOMER".equals(user.getRole())) {
            response.sendRedirect("viewProducts");
            return;
        }

        int productId =
                Integer.parseInt(request.getParameter("id"));

        ProductDAO dao = new ProductDAO();

        Product product = dao.getProductById(productId);

        if(product == null) {
            response.sendRedirect("viewProducts");
            return;
        }

        // Get existing cart from session
        List<CartItem> cart =
                (List<CartItem>) session.getAttribute("cart");

        if(cart == null) {
            cart = new ArrayList<CartItem>();
        }

        boolean found = false;

        // Check if product already exists in cart
        for(CartItem item : cart) {

            if(item.getProduct().getProductId() == productId) {

                item.setQuantity(item.getQuantity() + 1);

                found = true;

                break;
            }
        }

        // Product not already in cart
        if(!found) {

            CartItem item = new CartItem(product, 1);

            cart.add(item);
        }

        // Save cart back into session
        session.setAttribute("cart", cart);

        session.setAttribute(
                "message",
                "Product added to cart!"
        );

        response.sendRedirect("viewProducts");
    }
}