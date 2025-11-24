package com.example.pttkhttt;

import DAO.DeliveryStaffDAO;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/approveOrder")
public class SelectDeliveryStaffServlet extends HttpServlet {

    private DeliveryStaffDAO deliveryStaffDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        deliveryStaffDAO = new DeliveryStaffDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String deliveryStaffName = request.getParameter("DeliveryStaff");
        int orderID = Integer.parseInt(request.getParameter("orderId"));

        try {
            // Nếu người dùng chưa chọn giao hàng
            if (deliveryStaffName != null && !deliveryStaffName.isEmpty()) {
                deliveryStaffDAO.setDeliveryStaffOnOrder(orderID, deliveryStaffName);
            }

            deliveryStaffDAO.setOrderStatus(orderID, "completed");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        response.sendRedirect("ApproveOrderView.jsp");
    }
}