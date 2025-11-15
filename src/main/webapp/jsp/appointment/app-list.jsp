<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Appointments List</title>
    <link rel="stylesheet"
        href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
        integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
        crossorigin="anonymous">
    <style>
    nostyling{
    	text-decoration: none;
    }
    nostyling:hover {
	  color: white;
	  text-decoration: none;
	  cursor: pointer;
	}
	.table.table-bordered {
        border: none;
    }
    .table.table-bordered td {
        border: none;
    }
    </style>
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="#" class="navbar-brand">Hospital Management</a>
        </div>
        <ul class="navbar-nav">
            <li><a href="${pageContext.request.contextPath}/AppointmentServlet?action=list" class="nav-link">Appointments</a></li>
        </ul>
    </nav>
</header>
<br>

<div class="container">
    <h3 class="text-center">Appointment List</h3>
    <hr>
    <div class="text-left">
        <form action="${pageContext.request.contextPath}/AppointmentServlet" method="get" class="form-inline">
            <div class="form-group mx-sm-3 mb-2">
                <input type="text" class="form-control" name="app_id" placeholder="Search by ID">
            </div>
            <input type="hidden" name="action" value="search">
            <button type="submit" class="btn btn-primary mb-2">Search</button>
        </form>
        <a href="${pageContext.request.contextPath}/AppointmentServlet?action=new" class="btn btn-success">Add New Appointment</a>
        <button onclick="location.href='<%=request.getContextPath()%>/index.jsp'" class="btn btn-primary">Back to Home</button>
    </div>
    <br>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>App ID</th>
                <th>Patient</th>
                <th>Doctor</th>
                <th>Date</th>
                <th>Time</th>
                <th>Reason</th>
                <th>Status</th>
                <th>Notes</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="appointment" items="${listAppointments}">
                <tr>
                    <td><a href="${pageContext.request.contextPath}/AppointmentServlet?action=display&id=${appointment.app_id}" style="text-decoration: none; color: inherit;" ><c:out value="${appointment.app_id}" /></a></td>
                    <td><c:out value="${appointment.pat_id}" /></td>
                    <td><c:out value="${appointment.doctorID}" /></td>
                    <td><c:out value="${appointment.dateOfApp}" /></td>
                    <td><c:out value="${appointment.timeOfApp}" /></td>
                    <td><c:out value="${appointment.reason}" /></td>
                    <td><c:out value="${appointment.status}" /></td>
                    <td><c:out value="${appointment.notes}" /></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/AppointmentServlet?action=edit&id=${appointment.app_id}" >Edit</a>
                        &nbsp;&nbsp;&nbsp;&nbsp; 
                        <a href="${pageContext.request.contextPath}/AppointmentServlet?action=delete&id=${appointment.app_id}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
