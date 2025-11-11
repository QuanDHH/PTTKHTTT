package com.example.pttkhttt;

import DAO.OnlineOrderDAO;
import JavaBean.OnlineOrder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/pending-order")

public class ApproveOrderServlet  extends HttpServlet {
    private OnlineOrderDAO onlineOrderDAO;

    public void init() throws ServletException {
        onlineOrderDAO = new OnlineOrderDAO();
    }

    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            ArrayList<OnlineOrder> orderList = onlineOrderDAO.getUnapprovedOrderList();
            req.setAttribute("orderList",orderList);
            req.getRequestDispatcher("ApproveOrderView.jsp").forward(req,resp);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
