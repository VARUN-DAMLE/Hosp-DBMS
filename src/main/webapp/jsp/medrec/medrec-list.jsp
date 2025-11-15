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
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="#" class="navbar-brand">Hospital Management</a>
        </div>
        <ul class="navbar-nav">
            <li><a href="${pageContext.request.contextPath}/MedRecServlet?action=list" class="nav-link">Medical Records</a></li>
        </ul>
    </nav>
</header>
<br>

<div class="container">
    <h3 class="text-center">Medical Records</h3>
    <hr>
    <div class="text-left">
        <form action="${pageContext.request.contextPath}/MedRecServlet" method="get" class="form-inline">
            <div class="form-group mx-sm-3 mb-2">
                <input type="text" class="form-control" name="rec_id" placeholder="Search by ID">
            </div>
            <input type="hidden" name="action" value="search">
            <button type="submit" class="btn btn-primary mb-2">Search</button>
        </form>
        <a href="${pageContext.request.contextPath}/MedRecServlet?action=new" class="btn btn-success">Add Medical Records</a>
        <button onclick="location.href='<%=request.getContextPath()%>/index.jsp'" class="btn btn-primary">Back to Home</button>
    </div>
    <br>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>Record ID</th>
                <th>Patient ID</th>
                <th>Doctor ID</th>
                <th>Date Of Record</th>
                <th>Diagnosis</th>
                <th>Treatment Plan</th>
                <th>Prescription</th>
                <th>Lab Results</th>
                <th>Follow Up</th>
                <th>Notes</th>
                <th>Actions</th>
                
            </tr>
        </thead>
        <tbody>
            <c:forEach var="medrec" items="${listMedRec}">
                <tr>
                    <td><c:out value="${medrec.rec_id}" /></td>
                    <td><c:out value="${medrec.pat_id}" /></td>
                    <td><c:out value="${medrec.doctorID}" /></td>
                    <td><c:out value="${medrec.dateOfRec}" /></td>
                    <td><c:out value="${medrec.diag}" /></td>
                    <td><c:out value="${medrec.treatmentPlan}" /></td>
                    <td><c:out value="${medrec.prescribedMeds}" /></td>
                    <td><c:out value="${medrec.labTestResults}" /></td>
					<td><c:out value="${medrec.followUp}" /></td>
                    <td><c:out value="${medrec.notes}" /></td>

                    <td>
                        <a href="${pageContext.request.contextPath}/MedRecServlet?action=edit&id=${medrec.rec_id}">Edit</a>
                        &nbsp;&nbsp;&nbsp;&nbsp; 
                        <a href="${pageContext.request.contextPath}/MedRecServlet?action=delete&id=${medrec.rec_id}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
