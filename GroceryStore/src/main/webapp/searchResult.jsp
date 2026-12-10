<%@ page import="java.util.List" %>
<%@ page import="com.grocery.model.Product" %>

<%
List<Product> products =
        (List<Product>) request.getAttribute("products");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Results</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h2>Search Results</h2>

<table border="1">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Price</th>
    <th>Stock</th>
    <th>Category</th>
    <th>Description</th>
</tr>

<%
if(products != null && !products.isEmpty()){

    for(Product product : products){
%>

<tr>
    <td><%= product.getProductId() %></td>
    <td><%= product.getProductName() %></td>
    <td><%= product.getPrice() %></td>
    <td><%= product.getStock() %></td>
    <td><%= product.getCategory() %></td>
    <td><%= product.getDescription() %></td>
</tr>

<%
    }
}else{
%>

<tr>
    <td colspan="6">No products found.</td>
</tr>

<%
}
%>

</table>

<br>

<a href="home.jsp">Back to Home</a>

</body>
</html>