<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Room List</title>
    <link rel="stylesheet"
        href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
        integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
        crossorigin="anonymous">
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="#" class="navbar-brand">Hospital Management</a>
        </div>
        <ul class="navbar-nav">
            <li><a href="${pageContext.request.contextPath}/RoomServlet?action=list" class="nav-link">Rooms</a></li>
        </ul>
    </nav>
</header>
<br>

<div class="container">
    <h3 class="text-center">Room List</h3>
    <hr>
    <div class="text-left">
        <form action="${pageContext.request.contextPath}/RoomServlet" method="get" class="form-inline">
            <div class="form-group mx-sm-3 mb-2">
                <input type="text" class="form-control" name="id" placeholder="Search by Room ID">
            </div>
            <input type="hidden" name="action" value="search">
            <button type="submit" class="btn btn-primary mb-2">Search</button>
        </form>
        <a href="${pageContext.request.contextPath}/RoomServlet?action=new" class="btn btn-success">Add New Room</a>
        <button onclick="location.href='<%=request.getContextPath()%>/index.jsp'" class="btn btn-primary">Back to Home</button>
    </div>
    <br>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>Room ID</th>
                <th>Type of Room</th>
                <th>Department</th>
                <th>Availability</th>
                <th>Alloted Patient</th>
                <th>Cleaning Routine</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="room" items="${listRoom}">
                <tr>
                    <td><c:out value="${room.room_id}" /></td>
                    <td><c:out value="${room.type}" /></td>
                    <td><c:out value="${room.department}" /></td>
                    <td><c:out value="${room.status}" /></td>
                    <td><c:out value="${room.pat_id}" /></td>
                    <td><c:out value="${room.cleaning}" /></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/RoomServlet?action=edit&id=${room.room_id}">Edit</a>
                        &nbsp;&nbsp;&nbsp;&nbsp;
                        <a href="${pageContext.request.contextPath}/RoomServlet?action=delete&id=${room.room_id}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
