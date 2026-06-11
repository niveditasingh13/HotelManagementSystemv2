<%@ page import="java.util.List" %>
<%@ page import="model.entity.Booking" %>

<%
List<Booking> bookings =
        (List<Booking>)
                request.getAttribute("bookings");
%>

<html>

<head>
    <title>My Bookings</title>
</head>

<body>

<h1>My Bookings</h1>

<table border="1">

<tr>
    <th>Booking Id</th>
    <th>Room Id</th>
    <th>Check In</th>
    <th>Check Out</th>
    <th>Status</th>
</tr>

<%
for(Booking booking : bookings){
%>

<tr>

<td><%= booking.getBookingId() %></td>

<td><%= booking.getRoom().getRoomId() %></td>

<td><%= booking.getCheckInDate() %></td>

<td><%= booking.getCheckOutDate() %></td>

<td><%= booking.getBookingStatus() %></td>

</tr>

<%
}
%>

</table>

</body>

</html>