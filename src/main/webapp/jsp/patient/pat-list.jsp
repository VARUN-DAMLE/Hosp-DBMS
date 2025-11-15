<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Patients List</title>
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
            <li><a href="${pageContext.request.contextPath}/PatientServlet?action=list" class="nav-link">Patients</a></li>
        </ul>
    </nav>
</header>
<br>

<div class="container">
    <h3 class="text-center">Patient List</h3>
    <hr>
    <div class="text-left">
        <form action="${pageContext.request.contextPath}/PatientServlet" method="get" class="form-inline">
            <div class="form-group mx-sm-3 mb-2">
                <input type="text" class="form-control" name="pat_id" placeholder="Search by ID">
            </div>
            <input type="hidden" name="action" value="search">
            <button type="submit" class="btn btn-primary mb-2">Search</button>
        </form>
        <a href="${pageContext.request.contextPath}/PatientServlet?action=new" class="btn btn-success">Add New Patient</a>
        <button onclick="location.href='<%=request.getContextPath()%>/index.jsp'" class="btn btn-primary">Back to Home</button>
        
    </div>
    <br>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>Pat ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>DOB</th>
                <th>Gender</th>
                <th>Address</th>
                <th>Phone</th>
                <th>Email</th>
                <th>Emer Contact Name</th>
                <th>Emer Contact Phone</th>
                <th>Insurance Provider</th>
                <th>Insurance Policy Number</th>
                <th>Medical History</th>
                <th>Current Medications</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="pat" items="${listPatient}">
                <tr>
                    <td><c:out value="${pat.pat_id}" /></td>
                    <td><c:out value="${pat.firstname}" /></td>
                    <td><c:out value="${pat.lastname}" /></td>
                    <td><c:out value="${pat.dob}" /></td>
                    <td><c:out value="${pat.gender}" /></td>
                    <td><c:out value="${pat.address}" /></td>
                    <td><c:out value="${pat.phone}" /></td>
                    <td><c:out value="${pat.email}" /></td>
                    <td><c:out value="${pat.emer_cont_name}" /></td>
                    <td><c:out value="${pat.emer_cont_phone}" /></td>
                    <td><c:out value="${pat.ins_provider}" /></td>
                    <td><c:out value="${pat.ins_policy_number}" /></td>
                    <td><c:out value="${pat.med_history}" /></td>
                    <td><c:out value="${pat.curr_medications}" /></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/PatientServlet?action=edit&id=${pat.pat_id}">Edit</a>
                        &nbsp;&nbsp;&nbsp;&nbsp; 
                        <a href="${pageContext.request.contextPath}/PatientServlet?action=delete&id=${pat.pat_id}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
</div>

</body>
</html>
