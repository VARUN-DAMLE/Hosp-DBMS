<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Patient Form</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="https://www.javaguides.net" class="navbar-brand">Patient Management App</a>
        </div>

        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/PatientServlet?action=list" class="nav-link">Patients</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <c:if test="${patient != null}">
                <form action="PatientServlet?action=update" method="post">
            </c:if>
            <c:if test="${patient == null}">
                <form action="PatientServlet?action=insert" method="post">
            </c:if>

            <caption>
                <h2>
                    <c:if test="${patient != null}">
                        Edit Patient
                    </c:if>
                    <c:if test="${patient == null}">
                        Add New Patient
                    </c:if>
                </h2>
            </caption>

            <c:if test="${patient != null}">
                <input type="hidden" name="id" value="<c:out value='${patient.pat_id}' />" />
            </c:if>

            <fieldset class="form-group">
                <label>First Name</label>
                <input type="text" value="<c:out value='${patient.firstname}' />" class="form-control" name="firstname" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Last Name</label>
                <input type="text" value="<c:out value='${patient.lastname}' />" class="form-control" name="lastname" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Date of Birth</label>
                <input type="date" value="<c:out value='${patient.dob}' />" class="form-control" name="dob" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Gender</label><br>
                <input type="radio" id="Male" name="gender" value="M" <c:if test="${patient.gender == 'M'}">checked</c:if> required>
                <label for="Male">Male</label><br>
                <input type="radio" id="Female" name="gender" value="F" <c:if test="${patient.gender == 'F'}">checked</c:if> required>
                <label for="Female">Female</label><br>            
            </fieldset>

            <fieldset class="form-group">
                <label>Address</label>
                <input type="text" value="<c:out value='${patient.address}' />" class="form-control" name="address" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Phone Number</label>
                <input type="text" value="<c:out value='${patient.phone}' />" class="form-control" name="phone" required="required" pattern="\d{10}" title="Phone number must be 10 digits">
            </fieldset>

            <fieldset class="form-group">
                <label>Email</label>
                <input type="email" value="<c:out value='${patient.email}' />" class="form-control" name="email" required="required" pattern="[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}" title="Please enter a valid email address">
            </fieldset>

            <fieldset class="form-group">
                <label>Emergency Contact Name</label>
                <input type="text" value="<c:out value='${patient.emer_cont_name}' />" class="form-control" name="emer_cont_name" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Emergency Contact Phone</label>
                <input type="text" value="<c:out value='${patient.emer_cont_phone}' />" class="form-control" name="emer_cont_phone" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Insurance Provider</label>
                <input type="text" value="<c:out value='${patient.ins_provider}' />" class="form-control" name="ins_provider" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Insurance Policy Number</label>
                <input type="text" value="<c:out value='${patient.ins_policy_number}' />" class="form-control" name="ins_policy_number" required="required" pattern="\d{5}" title="must be 5 digits">
            </fieldset>

            <fieldset class="form-group">
                <label>Medical History</label>
                <input type="text" value="<c:out value='${patient.med_history}' />" class="form-control" name="med_history" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Current Medications</label>
                <input type="text" value="<c:out value='${patient.curr_medications}' />" class="form-control" name="curr_medications" required="required">
            </fieldset>

            <button type="submit" class="btn btn-success">Submit</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
