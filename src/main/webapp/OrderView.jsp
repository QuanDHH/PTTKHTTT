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
    <link rel="stylesheet" href="Css/WarehouseView.css">
</head>
<body>
<header>
    WarehouseStaff <a href="logout" id="logout-button">Đăng xuất</a>
</header>
<div class="main">
    <aside class="sidebar">
        <ul>
            <li><a href="pending-order">Duyệt đơn</a></li>
            <li><a href="approve-order">Xem đơn đã duyệt</a></li>
        </ul>
    </aside>
    <section class="content">
        <form action="approveOrder" method="post">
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
            <div class="order">
                <h4><%=order.getProductName()%></h4>
                <p>Giá: <%=order.getCost()%> VNĐ</p>
                <p>Số lượng: <%=order.getQuantity()%></p>
                <p>Tổng giá:  <%=totalCost%> VNĐ</p>
            </div>
            <%}%>
            <div>
                <h4>Tổng giá trị đơn hàng: <%=orderCost%> VNĐ</h4>
            </div>
            <%}%>

            <div>
                <label for="selectDeliveryStaff">Chọn nhân viên giao hàng: </label>
                <select id="selectDeliveryStaff" name="DeliveryStaff">
                    <option value="" selected>Chưa chọn</option>
                    <% ArrayList<String> deliveryStaffList = (ArrayList<String>) request.getAttribute("deliveryStaffList");
                        for (var deliveryStaff: deliveryStaffList) { %>
                    <option value="<%=deliveryStaff%>"> <%=deliveryStaff%> </option>
                    <%}%>
                </select>
            </div>
            <div>
                <input type="hidden" name="orderId" value="<%=orderId%>">
                <input type="submit" value="Duyệt đơn">
            </div>
        </form>
    </section>
</div>
</body>
</html>
