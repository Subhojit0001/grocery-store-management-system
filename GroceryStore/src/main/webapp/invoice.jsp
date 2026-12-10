<%@ page import="com.grocery.model.User" %>

<%
User user = (User) request.getAttribute("user");

Integer orderId =
    (Integer) request.getAttribute("orderId");

Double orderTotal =
    (Double) request.getAttribute("orderTotal");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Invoice</title>

<link rel="stylesheet"
      href="css/style.css">

</head>

<body>

<jsp:include page="navbar.jsp" />

<div class="container">

    <div class="card invoice-card">

        <div class="invoice-header">

            <h2>Grocery Store</h2>

            <h3>INVOICE</h3>

        </div>

        <hr>

        <div class="invoice-details">

            <p>
                <strong>Order ID:</strong>
                #<%= orderId %>
            </p>

            <p>
                <strong>Customer:</strong>
                <%= user.getName() %>
            </p>

            <p>
                <strong>Email:</strong>
                <%= user.getEmail() %>
            </p>

            <p>
                <strong>Phone:</strong>
                <%= user.getPhone() %>
            </p>

            <p>
                <strong>Address:</strong>
                <%= user.getAddress() %>
            </p>

        </div>

        <hr>

        <div class="invoice-total">

            <h2>
                Total Amount:
                &#8377;<%= orderTotal %>
            </h2>

        </div>

        <div class="invoice-actions">

            <button onclick="window.print()">
                Print Invoice
            </button>

            <a href="viewProducts">
                Continue Shopping
            </a>

        </div>

        <p class="thank-you">
            Thank you for shopping with us!
        </p>

    </div>

</div>

<jsp:include page="footer.jsp" />

</body>

</html>