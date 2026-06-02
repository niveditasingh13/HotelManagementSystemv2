<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<html>

<head>
    <title>Register</title>
</head>

<body>

<h1>User Registration</h1>

<form action="register" method="post">

    Name:
    <input type="text" name="name">

    <br><br>

    Email:
    <input type="email" name="email">

    <br><br>

    Password:
    <input type="password" name="password">

    <br><br>

    Role:

    <select name="role">

        <option value="CUSTOMER">
            Customer
        </option>

        <option value="ADMIN">
            Admin
        </option>
        <option value="RECEPTIONIST">  Receptionist</option>

    </select>

    <br><br>

    <button type="submit">
        Register
    </button>

</form>

</body>
</html>