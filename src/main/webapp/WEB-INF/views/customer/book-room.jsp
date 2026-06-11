<%@ page contentType="text/html;charset=UTF-8" %>

<html>

<head>
    <title>Book Room</title>
</head>

<body>

<h1>Book Room</h1>

<form action="<%= request.getContextPath() %>/customer/book-room"
      method="post">

    <input type="hidden"
           name="roomId"
           value="<%= request.getAttribute("roomId") %>">

    Check In Date:

    <input type="date"
           name="checkIn"
           required>

    <br><br>

    Check Out Date:

    <input type="date"
           name="checkOut"
           required>

    <br><br>

    <button type="submit">
        Confirm Booking
    </button>

</form>

</body>

</html>