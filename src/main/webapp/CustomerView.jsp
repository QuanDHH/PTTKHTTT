<%@ page import="JavaBean.Product" %>
<%@ page import="java.util.ArrayList" %><%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/4/2025
  Time: 10:31 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>CustomerView</title>
    <link rel="stylesheet" href="Css/CustomerView.css">
</head>
<body>
<header>CustomerView<a href="logout" id="logout-button">Đăng xuất</a></header>

<div class="search-bar">
    <form action="searchProduct" method="get">
        <input type="text" id="search-input" name="search-input">
        <input type="submit" value="Tìm kiếm">
    </form>
</div>
<div class="product-grid">
    <%
        ArrayList<Product> products = (ArrayList<Product>) request.getAttribute("products");
        if (products != null) {
            for (var product : products) {
    %>

    <div class="product-card">
        <div>
            <img alt="product" src=<%=product.getImg_url()%>>
        </div>
        <div>
            <h3><%=product.getName()%></h3>
            <p><%=product.getPrice()%></p>
            <form action="ProductDetail" method="get">
                <input type="hidden" name="id" value="<%=product.getId()%>">
                <button type="submit">Xem chi tiết</button>
            </form>
        </div>
    </div>

    <%
            }
        }
    %>
</div>

</body>
</html>
