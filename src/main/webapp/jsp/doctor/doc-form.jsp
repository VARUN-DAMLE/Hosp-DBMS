<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Doctor Form</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="https://www.javaguides.net" class="navbar-brand">Doctor Management App</a>
        </div>

        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/DoctorServlet?action=list" class="nav-link">Doctors</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <c:if test="${doctor != null}">
                <form action="DoctorServlet?action=update" method="post">
            </c:if>
            <c:if test="${doctor == null}">
                <form action="DoctorServlet?action=insert" method="post">
            </c:if>

            <caption>
                <h2>
                    <c:if test="${doctor != null}">
                        Edit Doctor
                    </c:if>
                    <c:if test="${doctor == null}">
                        Add New Doctor
                    </c:if>
                </h2>
            </caption>

            <c:if test="${doctor != null}">
                <input type="hidden" name="id" value="<c:out value='${doctor.doctorID}' />" />
            </c:if>

            <fieldset class="form-group">
                <label>First Name</label>
                <input type="text" value="<c:out value='${doctor.firstName}' />" class="form-control" name="FirstName" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Last Name</label>
                <input type="text" value="<c:out value='${doctor.lastName}' />" class="form-control" name="LastName" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Specialty</label>
                <input type="text" value="<c:out value='${doctor.specialty}' />" class="form-control" name="Specialty" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Department</label>
                <input type="text" value="<c:out value='${doctor.department}' />" class="form-control" name="Department" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Phone Number</label>
                <input type="text" value="<c:out value='${doctor.phoneNumber}' />" class="form-control" name="PhoneNumber" required="required" pattern="\d{10}" title="Phone number must be 10 digits">
            </fieldset>

            <fieldset class="form-group">
                <label>Email</label>
                <input type="email" value="<c:out value='${doctor.email}' />" class="form-control" name="Email" required="required" pattern="[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}" title="Please enter a valid email address">
            </fieldset>

            <fieldset class="form-group">
                <label>Office Address</label>
                <input type="text" value="<c:out value='${doctor.officeAddress}' />" class="form-control" name="OfficeAddress" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>License Number</label>
                <input type="text" value="<c:out value='${doctor.licenseNumber}' />" class="form-control" name="LicenseNumber" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Years of Experience</label>
                <input type="number" value="<c:out value='${doctor.yearsOfExperience}' />" class="form-control" name="YearsOfExperience" required="required" min="0">
            </fieldset>

            <fieldset class="form-group">
                <label>Education</label>
                <input type="text" value="<c:out value='${doctor.education}' />" class="form-control" name="Education" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Certifications</label>
                <input type="text" value="<c:out value='${doctor.certifications}' />" class="form-control" name="Certifications" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Working Hours</label>
                <input type="text" value="<c:out value='${doctor.workingHours}' />" class="form-control" name="WorkingHours" required="required">
            </fieldset>

            <button type="submit" class="btn btn-success">Submit</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
