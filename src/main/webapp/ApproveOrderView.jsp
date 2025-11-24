<%@ page import="JavaBean.OnlineOrder" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.Array" %><%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/6/2025
  Time: 11:31 PM
  To change this template use File | Settings | File Templates.
--%><%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/11/2025
  Time: 8:55 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ApproveOrderView</title>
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
        <%
            ArrayList<OnlineOrder> orderList = (ArrayList<OnlineOrder>) request.getAttribute("orderList");
            if (orderList != null) {
                for (var order: orderList)  {
        %>
        <div class="order">
            <h4>Mã đơn: <%=order.getOrderId()%></h4>
            <p>Tên khách hàng: <%=order.getCustomerName()%></p>
            <p>Ngày tạo: <%=order.getOrderDate()%></p>
            <form action="OrderView" method="get">
                <input type="hidden" name="id" value="<%=order.getOrderId()%>">
                <input type="hidden" name="customer-name" value="<%=order.getCustomerName()%>">
                <input type="hidden" name="created-at" value="<%=order.getOrderDate()%>">
                <input type="submit" value="Xem chi tiết">
            </form>
        </div>

        <%
            }
        }
        %>
    </section>
</div>
</body>
</html>
