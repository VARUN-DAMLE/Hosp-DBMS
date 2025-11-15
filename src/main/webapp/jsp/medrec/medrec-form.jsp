<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Medical Record Form</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="https://www.javaguides.net" class="navbar-brand">Medical Record Management App</a>
        </div>

        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/MedRecServlet?action=list" class="nav-link">Medical Records</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <c:if test="${medrec != null}">
                <form action="MedRecServlet?action=update" method="post">
            </c:if>
            <c:if test="${medrec == null}">
                <form action="MedRecServlet?action=insert" method="post">
            </c:if>

            <caption>
                <h2>
                    <c:if test="${medrec != null}">
                        Edit Medical Record
                    </c:if>
                    <c:if test="${medrec == null}">
                        Add New Medical Record
                    </c:if>
                </h2>
            </caption>

            <c:if test="${medrec != null}">
                <input type="hidden" name="rec_id" value="<c:out value='${medrec.rec_id}' />" />
            </c:if>

            <fieldset class="form-group">
                <label>Patient</label>
                <select id="pat_id" name="pat_id" class="form-control" required>
                    <c:forEach var="patient" items="${patients}">
                        <option value="${patient.pat_id}" <c:if test="${medrec != null && patient.pat_id == medrec.pat_id}">selected</c:if>>
                            ${patient.firstname} ${patient.lastname}
                        </option>
                    </c:forEach>
                </select>
            </fieldset>

            <fieldset class="form-group">
                <label>Doctor</label>
                <select id="DoctorID" name="DoctorID" class="form-control" required>
                    <c:forEach var="doctor" items="${doctors}">
                        <option value="${doctor.doctorID}" <c:if test="${medrec != null && doctor.doctorID == medrec.doctorID}">selected</c:if>>
                            Dr. ${doctor.firstName} ${doctor.lastName}
                        </option>
                    </c:forEach>
                </select>
            </fieldset>

            <fieldset class="form-group">
                <label>Date of Record</label>
                <input type="date" value="<c:out value='${medrec.dateOfRec}' />" class="form-control" name="dateOfRec" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Diagnosis</label>
                <input type="text" value="<c:out value='${medrec.diag}' />" class="form-control" name="diag" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Treatment Plan</label>
                <input type="text" value="<c:out value='${medrec.treatmentPlan}' />" class="form-control" name="treatmentPlan" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Prescribed Medications</label>
                <input type="text" value="<c:out value='${medrec.prescribedMeds}' />" class="form-control" name="prescribedMeds" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Lab Test Results</label>
                <input type="text" value="<c:out value='${medrec.labTestResults}' />" class="form-control" name="labTestResults">
            </fieldset>

            <fieldset class="form-group">
                <label>Follow-Up Date</label>
                <input type="date" value="<c:out value='${medrec.followUp}' />" class="form-control" name="followUp">
            </fieldset>

            <fieldset class="form-group">
                <label>Additional Notes</label>
                <textarea class="form-control" name="notes"><c:out value='${medrec.notes}' /></textarea>
            </fieldset>

            <button type="submit" class="btn btn-success">Submit</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
