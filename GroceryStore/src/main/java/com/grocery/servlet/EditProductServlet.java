package com.grocery.servlet;

import java.io.IOException;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;
import com.grocery.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/editProduct")
public class EditProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {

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
			response.getWriter().println("<h2>Access Denied!</h2>");
			return;
		}
		
		int id = Integer.parseInt(request.getParameter("id"));
		
		ProductDAO dao = new ProductDAO();
		
		Product product = dao.getProductById(id);
		
		request.setAttribute("product", product);
		
		request.getRequestDispatcher("editProduct.jsp")
		  .forward(request, response);
    }
}