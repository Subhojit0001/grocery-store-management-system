<%@ page import="java.util.List" %>
<%@ page import="com.grocery.model.CartItem" %>

<%
List<CartItem> cart =
    (List<CartItem>) request.getAttribute("cart");

double grandTotal = 0;

if(cart != null) {
    for(CartItem item : cart) {
        grandTotal += item.getTotal();
    }
}
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>My Cart</title>

<link rel="stylesheet"
      href="css/style.css">

</head>

<body>

<jsp:include page="navbar.jsp" />

<div class="container">

    <div class="card">

        <h2>My Cart</h2>

        <%
        if(cart == null || cart.isEmpty()) {
        %>

            <p class="empty-cart">
                Your cart is empty.
            </p>

            <a href="viewProducts" class="profile-btn">
                Continue Shopping
            </a>

        <%
        } else {
        %>

        <table>

            <tr>
                <th>Product</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Total</th>
                <th>Action</th>
            </tr>

            <%
            for(CartItem item : cart) {
            %>

            <tr>

                <td>
                    <%= item.getProduct().getProductName() %>
                </td>

                <td>
                    Rs. <%= item.getProduct().getPrice() %>
                </td>

                <td>

				    <div class="quantity-control">
				
				        <a href="updateCart?id=<%=item.getProduct().getProductId()%>&action=decrease"
				           class="quantity-btn">-</a>
				
				        <span class="quantity">
				            <%= item.getQuantity() %>
				        </span>
				
				        <a href="updateCart?id=<%=item.getProduct().getProductId()%>&action=increase"
				           class="quantity-btn">+</a>
				
				    </div>
				
				</td>

                <td>
                    Rs. <%= item.getTotal() %>
                </td>

                <td>
                    <a class="delete-btn"
                       href="removeFromCart?id=<%=item.getProduct().getProductId()%>">
                        Remove
                    </a>
                </td>

            </tr>

            <%
            }
            %>

        </table>

        <div class="cart-total">

            <h3>
                Grand Total: Rs. <%= grandTotal %>
            </h3>

            <a href="viewProducts" class="profile-btn">
                Continue Shopping
            </a>

            <a href="checkout" class="cart-btn">
                Proceed to Checkout
            </a>

        </div>

        <%
        }
        %>

    </div>

</div>

<jsp:include page="footer.jsp" />

</body>

</html>