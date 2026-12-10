package com.grocery.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;
import com.grocery.model.User;

@WebServlet("/updateProduct")
public class UpdateProductServlet extends HttpServlet {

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

    	if(!user.getRole().equals("ADMIN")){
    	    response.getWriter().println("<h2>Access Denied! Only ADMIN can add products.</h2>");
    	    return;
    	}
    	

        Product product = new Product();

        product.setProductId(
                Integer.parseInt(request.getParameter("productId")));

        product.setProductName(
                request.getParameter("productName"));

        product.setPrice(
                Double.parseDouble(request.getParameter("price")));

        product.setStock(
                Integer.parseInt(request.getParameter("stock")));

        product.setCategory(
                request.getParameter("category"));

        product.setDescription(
                request.getParameter("description"));

        ProductDAO dao = new ProductDAO();

        boolean status = dao.updateProduct(product);

        if(status){

            request.getSession().setAttribute(
                "message",
                "Product updated successfully!"
            );

            response.sendRedirect("viewProducts");

        }else{

            request.getSession().setAttribute(
                "error",
                "Failed to update product."
            );

            response.sendRedirect("viewProducts");
        }
    }
}