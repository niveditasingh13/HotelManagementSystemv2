<%@ page isELIgnored="false" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.entity.Room" %>

<html>

<head>
    <title>Admin Dashboard</title>


<style>

    body{
        font-family: Arial;
        margin:20px;
    }

    table{
        width:100%;
        border-collapse:collapse;
    }

    th,td{
        border:1px solid black;
        padding:10px;
        text-align:center;
    }

    th{
        background-color:#f2f2f2;
    }

    a{
        text-decoration:none;
        padding:5px 10px;
    }

</style>


</head>

<body>

<h1>Admin Dashboard</h1>

<hr>

<h2>Room Management</h2>




</a>
<a href="<%= request.getContextPath() %>/admin/add-room">
    Add New Room
</a>

<br><br>

<table>


<tr>

    <th>Room Id</th>
    <th>Room Number</th>
    <th>Room Type</th>
    <th>Price Per Night</th>
    <th>Status</th>
    <th>Actions</th>

</tr>


<%

List<Room> rooms =
(List<Room>)
request.getAttribute("rooms");

if(rooms != null){

for(Room room : rooms){

%>

<tr>


<td>
    <%= room.getRoomId() %>
</td>

<td>
    <%= room.getRoomNumber() %>
</td>

<td>
    <%= room.getRoomType() %>
</td>

<td>
    <%= room.getPricePerNight() %>
</td>

<td>
    <%= room.getStatus() %>
</td>

<td>

    <a href="<%= request.getContextPath() %>/admin/edit-room?id=<%= room.getRoomId() %>">
        Update
    </a>

    |

    <a href="<%= request.getContextPath() %>/admin/delete-room?id=<%= room.getRoomId() %>"
       onclick="return confirm('Delete this room?');">
        Delete
    </a>

</td>


</tr>

<%
}
}
%>

</table>

<br><br>

<a href="<%= request.getContextPath() %>/logout">
    Logout
</a>

</body>

</html>
