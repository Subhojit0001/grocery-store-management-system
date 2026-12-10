<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Add Product</title>

<link rel="stylesheet"
      href="css/style.css">

</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="container">

    <div class="card">

        <h2>Add Product</h2>

        <form action="addProduct" method="post">

            <label>Product ID</label><br>
            <input type="number" name="productId" required>

            <br><br>

            <label>Product Name</label><br>
            <input type="text" name="productName" required>

            <br><br>

            <label>Price</label><br>
            <input type="number" step="0.01" name="price" required>

            <br><br>

            <label>Stock</label><br>
            <input type="number" name="stock" required>

            <br><br>

            <label>Category</label><br>
            <input type="text" name="category" required>

            <br><br>

            <label>Description</label><br>
            <textarea name="description" rows="4"></textarea>

            <br><br>

            <input type="submit" value="Add Product">

        </form>

    </div>

</div>
</body>
</html>