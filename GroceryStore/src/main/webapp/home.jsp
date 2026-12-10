<%@ page import="com.grocery.model.User" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>

<link rel="stylesheet" href="css/style.css">
</head>
<body>

<%@ include file="navbar.jsp" %>

<div class="container">

<h2>Welcome, <%= user.getName() %></h2>

<p>Manage your grocery products using the dashboard below.</p>

<%
if(user != null && "ADMIN".equals(user.getRole())){
%>
<div class="card">

    <h2>Add New Product</h2>
	<p>Create and store a new grocery product in the inventory.</p>

    <br>

    <a href="addProduct.jsp">Open -></a>

</div>
<% } %>
<div class="card">

    <h2>View Products</h2>
	<p>View products available in the inventory.</p>

    <br>

    <a href="viewProducts">Open -></a>

</div>

</div>

<jsp:include page="footer.jsp" />

</body>
</html>