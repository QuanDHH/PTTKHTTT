package com.example.pttkhttt;

import java.util.ArrayList;

import DAO.ProductDAO;
import JavaBean.Product;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/searchProduct")
public class SearchProductServlet extends HttpServlet {

    private ProductDAO productDAO;

    public void init() {
        productDAO = new ProductDAO();
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) {
        String keyword = request.getParameter("search-input");
        try {
            ArrayList<Product> products = productDAO.getProductByName(keyword);
            request.setAttribute("products", products);
            request.getRequestDispatcher("CustomerView.jsp").forward(request, response);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
