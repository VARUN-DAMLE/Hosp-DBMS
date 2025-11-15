<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Doctors List</title>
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
            <li><a href="${pageContext.request.contextPath}/DoctorServlet?action=list" class="nav-link">Doctors</a></li>
        </ul>
    </nav>
</header>
<br>

<div class="container">
    <h3 class="text-center">Doctor List</h3>
    <hr>
    <div class="text-left">
        <form action="${pageContext.request.contextPath}/DoctorServlet" method="get" class="form-inline">
            <div class="form-group mx-sm-3 mb-2">
                <input type="text" class="form-control" name="doctorID" placeholder="Search by ID">
            </div>
            <input type="hidden" name="action" value="search">
            <button type="submit" class="btn btn-primary mb-2">Search</button>
        </form>
        <a href="${pageContext.request.contextPath}/DoctorServlet?action=new" class="btn btn-success">Add New Doctor</a>
        <button onclick="location.href='<%=request.getContextPath()%>/index.jsp'" class="btn btn-primary">Back to Home</button>
    </div>
    <br>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>Doc ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Specialty</th>
                <th>Department</th>
                <th>Phone Number</th>
                <th>Email</th>
                <th>Office Address</th>
                <th>License Number</th>
                <th>Years of Experience</th>
                <th>Education</th>
                <th>Certifications</th>
                <th>Working Hours</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="doc" items="${listDoctors}">
                <tr>
                    <td><c:out value="${doc.doctorID}" /></td>
                    <td><c:out value="${doc.firstName}" /></td>
                    <td><c:out value="${doc.lastName}" /></td>
                    <td><c:out value="${doc.specialty}" /></td>
                    <td><c:out value="${doc.department}" /></td>
                    <td><c:out value="${doc.phoneNumber}" /></td>
                    <td><c:out value="${doc.email}" /></td>
                    <td><c:out value="${doc.officeAddress}" /></td>
                    <td><c:out value="${doc.licenseNumber}" /></td>
                    <td><c:out value="${doc.yearsOfExperience}" /></td>
                    <td><c:out value="${doc.education}" /></td>
                    <td><c:out value="${doc.certifications}" /></td>
                    <td><c:out value="${doc.workingHours}" /></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/DoctorServlet?action=edit&id=${doc.doctorID}">Edit</a>
                        &nbsp;&nbsp;&nbsp;&nbsp; 
                        <a href="${pageContext.request.contextPath}/DoctorServlet?action=delete&id=${doc.doctorID}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
