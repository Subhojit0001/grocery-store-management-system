<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Registration</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">

<div class="card login-card">

<h2 style="text-align:center;color:#2e7d32;">User Registration</h2>

<form action="register" method="post">

    <label>Name:</label>
    <input type="text" name="name"><br><br>

    <label>Email:</label>
    <input type="email" name="email" required><br><br>

    <label>Password:</label>
    <input type="password" name="password"><br><br>

    <label>Phone:</label>
    <input type="text" name="phone"><br><br>

    <label>Address:</label>
    <input type="text" name="address"><br><br>

    <input type="submit" value="Register">

</form>
<div class="auth-link">

    <p>
        Already have an account?
        <a href="login.jsp">Login Here</a>
    </p>

</div>
</div>
</div>

</body>
</html>