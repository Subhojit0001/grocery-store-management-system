<%@ page import="com.grocery.model.User" %>
<%@ page session="true" %>

<%
User currentUser = (User) session.getAttribute("user");
%>

<link rel="stylesheet"
      href="/css/style.css">

<div class="header">

    <h1>Grocery Store Management System</h1>

    <a href="profile" class="user-profile">
        <%= currentUser != null
            ? currentUser.getName().substring(0,1).toUpperCase()
            : "U" %>
    </a>

</div>

<div class="navbar">

    <a href="home.jsp">Home</a>

    <%
    if(currentUser != null &&
       "ADMIN".equals(currentUser.getRole())){
    %>

        <a href="addProduct.jsp">Add Product</a>

    <%
    }
    %>

    <a href="viewProducts">View Products</a>
    
	    <%
	if(currentUser != null &&
	   "CUSTOMER".equals(currentUser.getRole())){
	%>
	
	    <a href="cart">Cart</a>
	
	<%
	}
	%>

</div>