<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Index</title>
    <link rel="stylesheet" href="Css/CustomerView.css">
</head>
<body>
<header>BTL <a href="LoginServlet?action=movetoLogin" id="login-button">Đăng nhập</a>
</header>

<div class="search-bar">
    <form action="searchProduct" method="get">
        <input type="text" id="search-input" name="search-input">
        <input type="submit" value="Tìm kiếm">
    </form>

</div>
</body>
</html>
