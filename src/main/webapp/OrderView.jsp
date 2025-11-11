<%@ page import="JavaBean.OnlineOrderDetail" %>
<%@ page import="java.util.ArrayList" %><%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/11/2025
  Time: 9:55 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>OrderView</title>
    <link rel="stylesheet" href="Css/Warehouse.css">
</head>
<body>
<header>
    WarehouseStaff <a href="logout" id="logout-button">Đăng xuất</a>
</header>
<div class="main">
    <div class="sidebar">
        <div class="item">
            <a href="ApproveOrderView.jsp">Duyệt đơn</a>
        </div>
    </div>
    <div class="content">
        <%
            int orderId = (Integer) request.getAttribute("id");
            String customerName = request.getAttribute("customer").toString();
            String createdDate = request.getAttribute("createdDate").toString();
        %>
        <div class="orderInfo">
            <h4>Mã đơn: <%=orderId%></h4>
            <p>Tên khách hàng: <%=customerName%></p>
            <p>Ngày tạo: <%=createdDate%></p>
        </div>
        <%
            ArrayList<OnlineOrderDetail> orderList = (ArrayList<OnlineOrderDetail>) request.getAttribute("onlineOrderDetails");
            if (orderList != null) {
                int orderCost = 0;
                for (var order: orderList)  {
                    int totalCost = order.getCost() * order.getQuantity();
                    orderCost += totalCost;
        %>
        <div class="orderDetail">
            <h4><%=order.getProductName()%></h4>
            <p>Giá: <%=order.getCost()%> VNĐ</p>
            <p>Số lượng: <%=order.getQuantity()%></p>
            <p>Tổng giá:  <%=totalCost%> VNĐ</p>
        </div>

        <%
                }
                %>
        <h4>Tổng giá trị đơn hàng: <%=orderCost%> VNĐ</h4>
        <%
            }
        %>

        <div>
            <p>Nhân viên giao hàng:<%=session.getAttribute("user")%> </p>
        </div>
        <div>
            <button>Chọn người giao hàng</button>
            <button>In hoá đơn</button>
            <button>Duyệt đơn</button>
        </div>
    </div>
</div>
</body>
</html>
