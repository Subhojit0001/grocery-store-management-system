<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">

<div class="card login-card">

<h2 style="text-align:center;color:#2e7d32;">User Login</h2>

<%
String message = (String) session.getAttribute("message");

if(message != null){
%>

<div class="success-message">
    <%= message %>
</div>

<%
session.removeAttribute("message");
}
%>

<%
String error = (String) session.getAttribute("error");

if(error != null){
%>

<div class="error-message">
    <%= error %>
</div>

<%
session.removeAttribute("error");
}
%>

<form action="login" method="post">

    Email:
    <input type="email" name="email" required><br><br>

    Password:
    <input type="password" name="password" required><br><br>

    <input type="submit" value="Login">

</form>
<br><br>

<div class="auth-link">

    <p>
        Don't have an account?
        <a href="register.jsp">Register Here</a>
    </p>

</div>
</div>
</div>

</body>
</html>