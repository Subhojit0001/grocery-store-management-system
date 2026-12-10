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

<title>My Profile</title>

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

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<jsp:include page="navbar.jsp" />

<div class="container">

    <div class="card profile-card">

        <h2>My Profile</h2>

        <div class="profile-info">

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

            <p>
                <strong>Role:</strong>
                <%= user.getRole() %>
            </p>

        </div>

        <br>

        <a href="editProfile" class="profile-btn">
            Edit Profile
        </a>

        <a href="logout" class="profile-btn">
            Logout
        </a>

    </div>

</div>

<jsp:include page="footer.jsp" />

</body>
</html>