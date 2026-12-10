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

<title>Edit Profile</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<jsp:include page="navbar.jsp" />

<div class="container">

    <div class="card profile-card">

        <h2>Edit Profile</h2>

        <form action="updateProfile" method="post">

            <label>Name</label>

            <input type="text"
                   name="name"
                   value="<%= user.getName() %>"
                   required>

            <label>Email</label>

            <input type="email"
                   value="<%= user.getEmail() %>"
                   readonly>

            <label>Phone</label>

            <input type="text"
                   name="phone"
                   value="<%= user.getPhone() %>"
                   required>

            <label>Address</label>

            <input type="text"
                   name="address"
                   value="<%= user.getAddress() %>"
                   required>

            <label>New Password</label>

            <input type="password"
                   name="password"
                   placeholder="Enter new password">

            <br><br>

            <input type="submit"
                   value="Save Changes">

        </form>

    </div>

</div>

<jsp:include page="footer.jsp" />

</body>

</html>