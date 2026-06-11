<%@ page isELIgnored="false" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<html>

<head>


<title>Add Room</title>


</head>

<body>

<p style="color:red;">
    ${errorMessage}
</p>
<h1>Add New Room</h1>


<form action="<%= request.getContextPath() %>/admin/add-room"
      method="post">


<label>
    Room Number:
</label>

<input type="text"
       name="roomNumber"
       required>

<br><br>

<label>
    Room Type:
</label>

<select name="roomType">

    <option value="STANDARD">
        STANDARD
    </option>

    <option value="DELUXE">
        DELUXE
    </option>

    <option value="SUITE">
        SUITE
    </option>

</select>

<br><br>

<label>
    Price Per Night:
</label>

<input type="number"
       step="0.01"
       name="pricePerNight"
       required>

<br><br>

<label>
    Status:
</label>

<select name="status">

    <option value="AVAILABLE">
        AVAILABLE
    </option>

    <option value="OCCUPIED">
        OCCUPIED
    </option>

    <option value="MAINTENANCE">
        MAINTENANCE
    </option>

</select>

<br><br>

<input type="submit"
       value="Add Room">


</form>

<br>

<a href="<%= request.getContextPath() %>/admin/dashboard">
    Back To Dashboard
</a>

</body>

</html>
