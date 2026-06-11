<%@ page isELIgnored="false" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Login</title>
</head>
<body>

<h1>Login Page</h1>

<h3>${message}</h3>

<form action="login" method="post">

    Email:
    <input type="email" name="email"  required>

    <br><br>

    Password:
    <input type="password" name="password"  required>

    <br><br>

    <button type="submit">
        Login
    </button>

</form>

</body>
</html>