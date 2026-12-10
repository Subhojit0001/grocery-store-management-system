<%@ page import="java.util.List" %>
<%@ page import="com.grocery.model.CartItem" %>
<%@ page import="com.grocery.model.User" %>

<%
User user = (User) session.getAttribute("user");

List<CartItem> cart =
    (List<CartItem>) request.getAttribute("cart");

Double grandTotal =
    (Double) request.getAttribute("grandTotal");

if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Checkout</title>

<link rel="stylesheet"
      href="css/style.css">

</head>

<body>

<jsp:include page="navbar.jsp" />

<div class="container">

    <div class="card checkout-card">

        <h2>Checkout</h2>

        <h3>Customer Details</h3>

        <div class="checkout-details">

            <p>
                <strong>Name:</strong>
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

        <h3>Order Summary</h3>

        <table>

            <tr>
                <th>Product</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Total</th>
            </tr>

            <%
            for (CartItem item : cart) {
            %>

            <tr>

                <td>
                    <%= item.getProduct().getProductName() %>
                </td>

                <td>
                    &#8377;<%= item.getProduct().getPrice() %>
                </td>

                <td>
                    <%= item.getQuantity() %>
                </td>

                <td>
                    &#8377;<%= item.getTotal() %>
                </td>

            </tr>

            <%
            }
            %>

        </table>

        <div class="checkout-total">

            <h3>
                Grand Total:
                &#8377;<%= grandTotal %>
            </h3>

        </div>

        <form action="placeOrder" method="post">

            <input type="submit"
                   value="Place Order">

        </form>

    </div>

</div>

<jsp:include page="footer.jsp" />

</body>

</html>