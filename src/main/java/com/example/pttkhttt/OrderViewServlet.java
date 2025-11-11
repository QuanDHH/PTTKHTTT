package com.example.pttkhttt;

import DAO.OnlineOrderDAO;
import JavaBean.OnlineOrderDetail;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet("/OrderView")
public class OrderViewServlet extends HttpServlet {

    private OnlineOrderDAO onlineOrderDAO;

    @Override
    public void init() {
        onlineOrderDAO = new OnlineOrderDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int orderID = Integer.parseInt(request.getParameter("id"));
        String customer = request.getParameter("customer-name");
        String createdDate = request.getParameter("created-at");
        try {
            ArrayList<OnlineOrderDetail> onlineOrderDetails = onlineOrderDAO.getOrderDetail(orderID);
            request.setAttribute("onlineOrderDetails", onlineOrderDetails);
            request.setAttribute("id", orderID);
            request.setAttribute("customer", customer);
            request.setAttribute("createdDate", createdDate);
            request.getRequestDispatcher("OrderView.jsp").forward(request, response);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
