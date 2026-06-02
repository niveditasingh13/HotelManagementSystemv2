<%@ page isELIgnored="false" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<body>

<h1>Welcome To Hotel Management System</h1>
<h1>Dashboard</h1>

Welcome ${sessionScope.loggedInUser.name}

<br>

Role : ${sessionScope.role}
<a href="logout">Logout</a>
</body>
</html>