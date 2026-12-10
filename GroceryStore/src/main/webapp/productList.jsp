<%@ page import="java.util.List" %>
<%@ page import="com.grocery.model.Product" %>
<%@ page import="com.grocery.model.User" %>

<%
List<Product> products = (List<Product>) request.getAttribute("products");
%>

<%
User user = (User) session.getAttribute("user");
boolean isAdmin = user != null && "ADMIN".equals(user.getRole());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product List</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<%@ include file="navbar.jsp" %>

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

<div class="container">

    <div class="card">

        <h2>All Products</h2>
        
        <form action="searchProducts" method="get" class="search-form">

		    <input type="text"
		           name="keyword"
		           placeholder="Search products..."
		           required>
		
		    <input type="submit"
		           value="Search">
		
		</form>
		
		<a href="viewProducts" class="view-all-btn">
		    View All Products
		</a>
        <table>

            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Price</th>
                <th>Stock</th>
                <th>Category</th>
                <th>Cart</th>

                <% if(isAdmin){ %>
                    <th>Update</th>
                    <th>Delete</th>
                <% } %>

            </tr>

            <%
            for(Product product : products){
            %>

            <tr>

                <td><%= product.getProductId() %></td>
                <td><%= product.getProductName() %></td>
                <td><%= product.getPrice() %></td>
                <td><%= product.getStock() %></td>
                <td><%= product.getCategory() %></td>
                
                <td>

				    <%
				    if(user != null && "CUSTOMER".equals(user.getRole())){
				    %>
				
				        <a class="cart-btn"
				           href="addToCart?id=<%=product.getProductId()%>">
				            Add to Cart
				        </a>
				
				    <%
				    } else {
				    %>
				
				        -
				
				    <%
				    }
				    %>
				
				</td>

                <% if(isAdmin){ %>

                <td>
                    <a class="update-btn"
                       href="editProduct?id=<%=product.getProductId()%>">
                        Update
                    </a>
                </td>

                <td>
                    <a class="delete-btn"
                       href="deleteProduct?id=<%=product.getProductId()%>"
                       onclick="return confirm('Are you sure you want to delete this product?')">
                        Delete
                    </a>
                </td>

                <% } %>

            </tr>

            <%
            }
            %>

        </table>

    </div>

</div>

<jsp:include page="footer.jsp" />

</body>
</html>