<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Staff List</title>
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
            <li><a href="${pageContext.request.contextPath}/StaffServlet?action=list" class="nav-link">Staff</a></li>
        </ul>
    </nav>
</header>
<br>

<div class="container">
    <h3 class="text-center">Staff List</h3>
    <hr>
    <div class="text-left">
        <form action="${pageContext.request.contextPath}/StaffServlet" method="get" class="form-inline">
            <div class="form-group mx-sm-3 mb-2">
                <input type="text" class="form-control" name="id" placeholder="Search by ID">
            </div>
            <input type="hidden" name="action" value="search">
            <button type="submit" class="btn btn-primary mb-2">Search</button>
        </form>
        <a href="${pageContext.request.contextPath}/StaffServlet?action=new" class="btn btn-success">Add New Staff Member</a>
        <button onclick="location.href='<%=request.getContextPath()%>/index.jsp'" class="btn btn-primary">Back to Home</button>
    </div>
    <br>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>Staff ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Role</th>
                <th>Department</th>
                <th>Phone</th>
                <th>Email</th>
                <th>Employment Date</th>
                <th>Salary</th>
                <th>Shift Timing</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="staff" items="${listStaff}">
                <tr>
                    <td><c:out value="${staff.staff_id}" /></td>
                    <td><c:out value="${staff.firstname}" /></td>
                    <td><c:out value="${staff.lastname}" /></td>
                    <td><c:out value="${staff.role}" /></td>
                    <td><c:out value="${staff.department}" /></td>
                    <td><c:out value="${staff.phone}" /></td>
                    <td><c:out value="${staff.email}" /></td>
                    <td><c:out value="${staff.employment_date}" /></td>
                    <td><c:out value="${staff.salary}" /></td>
                    <td><c:out value="${staff.shift_timing}" /></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/StaffServlet?action=edit&id=${staff.staff_id}">Edit</a>
                        &nbsp;&nbsp;&nbsp;&nbsp; 
                        <a href="${pageContext.request.contextPath}/StaffServlet?action=delete&id=${staff.staff_id}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
