<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/4/2025
  Time: 10:32 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>WarehouseView</title>
    <link rel="stylesheet" href="Css/WarehouseView.css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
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
    </section>
</div>
</body>
</html>
