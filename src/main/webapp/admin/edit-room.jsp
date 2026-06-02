<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.entity.Room" %>

<%
    Room room = (Room) request.getAttribute("room");
%>

<html>
<head>
    <title>Edit Room</title>
</head>

<body>

<h1>Edit Room</h1>

<form action="<%= request.getContextPath() %>/admin/edit-room"
      method="post">

    <input type="hidden" name="roomId" value="<%= room.getRoomId() %>">

    Room Number:
    <input type="text" name="roomNumber" value="<%= room.getRoomNumber() %>">
    <br><br>

    Room Type:
    <input type="text" name="roomType" value="<%= room.getRoomType() %>">
    <br><br>

    Price:
    <input type="number" name="pricePerNight" value="<%= room.getPricePerNight() %>">
    <br><br>

    Status:
    <input type="text" name="status" value="<%= room.getStatus() %>">
    <br><br>

    <button type="submit">Update Room</button>

</form>

</body>
</html>