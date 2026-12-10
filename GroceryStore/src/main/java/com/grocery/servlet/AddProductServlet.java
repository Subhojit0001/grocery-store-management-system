package com.grocery.servlet;

import javax.servlet.http.HttpSession;

import com.grocery.model.User;
import java.io.IOException;
import com.grocery.model.Product;
import com.grocery.dao.ProductDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addProduct")
public class AddProductServlet extends HttpServlet {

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
    	
    	String productId = request.getParameter("productId");
    	String productName = request.getParameter("productName");
    	String price = request.getParameter("price");
    	String stock = request.getParameter("stock");
    	String category = request.getParameter("category");
    	String description = request.getParameter("description");
    	
    	Product product = new Product();

    	product.setProductId(Integer.parseInt(productId));
    	product.setProductName(productName);
    	product.setPrice(Double.parseDouble(price));
    	product.setStock(Integer.parseInt(stock));
    	product.setCategory(category);
    	product.setDescription(description);
    	
    	ProductDAO dao = new ProductDAO();

    	boolean status = dao.addProduct(product);

    	if(status) {
    		request.getSession().setAttribute(
    	        "message",
    	        "Product added successfully!"
    	    );

    	    response.sendRedirect("viewProducts");

    	} else {
    		request.getSession().setAttribute(
    	        "error",
    	        "Failed to add product."
    	    );

    	    response.sendRedirect("addProduct.jsp");
    	}
    }
}