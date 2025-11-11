package com.example.pttkhttt;

import DAO.LoginDAO;
import JavaBean.Customer;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.Serial;
import java.sql.SQLException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Serial
    private static final long serialVersionUID = 1L;
    private LoginDAO loginDAO;

    public void init() {
        loginDAO = new LoginDAO();
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        processRequest(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        processRequest(request, response);
    }

    public void processRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String action = request.getParameter("action");
        switch (action) {
            case "checkLogin":
                checkLogin(request, response);
                break;
            case "movetoLogin":
                response.sendRedirect("LoginView.jsp");
                break;
        }
    }

    public void checkLogin(HttpServletRequest request, HttpServletResponse response) {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Customer customer = new Customer(username, password);

        try {
            String role = loginDAO.validate(customer);
            if (role.isEmpty()) {
                request.setAttribute("errorMessage", "Sai tài khoản hoặc mật khẩu");
                request.getRequestDispatcher("LoginView.jsp").forward(request, response);
            }
            else {
                HttpSession session = request.getSession();
                session.setAttribute("user", username);
                switch (role) {
                    case "customer":
                        response.sendRedirect("CustomerView.jsp");
                        break;
                    case "warehouse":
                        response.sendRedirect("WarehouseView.jsp");
                        break;
                }
            }

        } catch (SQLException | ClassNotFoundException | IOException | ServletException e) {
            throw new RuntimeException(e);
        }
    }
}
