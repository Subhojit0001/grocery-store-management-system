package com.grocery.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.grocery.dao.ProductDAO;
import com.grocery.model.User;

@WebServlet("/deleteProduct")
public class DeleteProductServlet extends HttpServlet {
	
	
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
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
    	
        int id = Integer.parseInt(
                request.getParameter("id"));

        ProductDAO dao = new ProductDAO();

        boolean status = dao.deleteProduct(id);

        if(status){

            request.getSession().setAttribute(
                "message",
                "Product deleted successfully!"
            );

            response.sendRedirect("viewProducts");

        }else{

            request.getSession().setAttribute(
                "error",
                "Failed to delete product."
            );

            response.sendRedirect("viewProducts");
        }
    }
}