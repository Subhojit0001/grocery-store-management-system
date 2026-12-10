package com.grocery.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;

@WebServlet("/searchProducts")
public class SearchProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        ProductDAO dao = new ProductDAO();

        List<Product> products = dao.searchProducts(keyword);

        request.setAttribute("products", products);

        request.getRequestDispatcher("productList.jsp")
               .forward(request, response);
    }
}