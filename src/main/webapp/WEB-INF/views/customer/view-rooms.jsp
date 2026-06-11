<%@ page import="java.util.List" %>
<%@ page import="model.entity.Room" %>

<%
List<Room> rooms =
        (List<Room>) request.getAttribute("rooms");
%>

<html>
<head>
    <title>Available Rooms</title>
</head>

<body>

<h1>Available Rooms</h1>

<table border="1">

<tr>
    <th>Room No</th>
    <th>Type</th>
    <th>Price</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<%
for(Room room : rooms){
%>

<tr>

<td><%= room.getRoomNumber() %></td>
<td><%= room.getRoomType() %></td>
<td><%= room.getPricePerNight() %></td>
<td><%= room.getStatus() %></td>

<td>

<a href="<%= request.getContextPath() %>/customer/book-room?id=<%= room.getRoomId() %>">
    Book Room
</a>

</td>

</tr>

<%
}
%>

</table>

</body>
</html>