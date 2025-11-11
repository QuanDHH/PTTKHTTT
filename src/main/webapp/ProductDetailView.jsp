<%@ page import="JavaBean.Product" %><%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/6/2025
  Time: 11:31 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ProductDetailView</title>
    <link rel="stylesheet" href="Css/ProductDetailView.css">
</head>
<body>
<header>BTL <a href="logout" id="logout-button">Đăng xuất</a></header>

<div class="product-grid">
    <%
        Product product = (Product) request.getAttribute("product");
        if (product != null) {
    %>
    <div class="product-img">
        <img src="<%= product.getImg_url()%>" alt="product">
    </div>
    <div>
        <h3>Tên: <%=product.getName()%></h3>
        <p>Giá: <%=product.getPrice()%> VNĐ</p>
        <p>Mô tả: <%=product.getDescription()%></p>
        <button>Thêm vào giỏ</button>
        <button>Mua hàng</button>
    </div>
    <% }%>
</div>

</body>
</html>