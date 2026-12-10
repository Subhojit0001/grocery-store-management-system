<%@ page import="com.grocery.model.Product" %>

<%
Product product = (Product) request.getAttribute("product");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Product</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<%@ include file="navbar.jsp" %>

<h2>Edit Product</h2>

<form action="updateProduct" method="post">

    Product ID:
    <input type="number"
           name="productId"
           value="<%= product.getProductId() %>"
           readonly>
    <br><br>

    Product Name:
    <input type="text"
           name="productName"
           value="<%= product.getProductName() %>">
    <br><br>

    Price:
    <input type="number"
           step="0.01"
           name="price"
           value="<%= product.getPrice() %>">
    <br><br>

    Stock:
    <input type="number"
           name="stock"
           value="<%= product.getStock() %>">
    <br><br>

    Category:
    <input type="text"
           name="category"
           value="<%= product.getCategory() %>">
    <br><br>

    Description:
    <input type="text"
           name="description"
           value="<%= product.getDescription() %>">
    <br><br>

    <input type="submit"
           value="Update Product">

</form>

</body>
</html>