<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/4/2025
  Time: 8:39 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Log In</title>
    <link rel="stylesheet" href="Css/LoginView.css">
    <meta name="viewport" content="width=device-width, initial-scale=1">
</head>
<body>
<div id="login-form">
    <form action="LoginServlet" method="post">
        <input type="hidden" name="action" value="checkLogin">

        <div id="login">
            <h5>LOG IN</h5>
        </div>

        <div id="username-div">
            <label for="username">Username: </label> <br>
            <input type="text" id="username" name="username" placeholder="Enter your username" required> <br>
        </div>

        <div id="password-div">
            <label for="password">Password: </label> <br>
            <input type="password" id="password" name="password" placeholder="Enter your password" required> <br>
        </div>

        <div id="error">
            <p>${errorMessage}</p>
        </div>

        <div id="submit">
            <input type="submit" value="Log In">
        </div>
    </form>
    <div>
        <p>Don't have a account? <a href="RegisterView.jsp">Register</a> here</p>
    </div>
</div>
</body>
</html>
