<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>Customer Dashboard</title>
</head>

<body>

<h1>Customer Dashboard</h1>

<h3>
    Welcome
    ${sessionScope.loggedInUser.name}
</h3>

<hr>

<a href="<%= request.getContextPath() %>/customer/view-rooms">
    View Available Rooms
</a>

<br><br>

<a href="<%= request.getContextPath() %>/customer/my-bookings">
    My Bookings
</a>

<br><br>

<a href="<%= request.getContextPath() %>/logout">
    Logout
</a>

</body>
</html>