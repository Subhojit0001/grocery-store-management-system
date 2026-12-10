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

@WebServlet("/updateCart")
public class UpdateCartServlet extends HttpServlet {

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

        if(!"CUSTOMER".equals(user.getRole())) {
            response.sendRedirect("viewProducts");
            return;
        }

        int productId =
                Integer.parseInt(request.getParameter("id"));

        String action = request.getParameter("action");

        List<CartItem> cart =
                (List<CartItem>) session.getAttribute("cart");

        if(cart != null) {

            for(CartItem item : cart) {

                if(item.getProduct().getProductId() == productId) {

                    if("increase".equals(action)) {

                        // Don't allow quantity above available stock
                        if(item.getQuantity() <
                           item.getProduct().getStock()) {

                            item.setQuantity(
                                item.getQuantity() + 1
                            );
                        }

                    } else if("decrease".equals(action)) {

                        if(item.getQuantity() > 1) {

                            item.setQuantity(
                                item.getQuantity() - 1
                            );

                        } else {

                            cart.remove(item);
                        }
                    }

                    break;
                }
            }

            session.setAttribute("cart", cart);
        }

        response.sendRedirect("cart");
    }
}