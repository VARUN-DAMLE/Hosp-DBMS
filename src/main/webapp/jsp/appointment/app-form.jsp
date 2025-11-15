<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Appointment Form</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="https://www.javaguides.net" class="navbar-brand">Hospital Management System</a>
        </div>

        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/AppointmentServlet?action=list" class="nav-link">Appointments</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <c:if test="${appointment != null}">
                <form action="AppointmentServlet?action=update" method="post">
            </c:if>
            <c:if test="${appointment == null}">
                <form action="AppointmentServlet?action=insert" method="post">
            </c:if>

            <caption>
                <h2>
                    <c:if test="${appointment != null}">
                        Edit Appointment
                    </c:if>
                    <c:if test="${appointment == null}">
                        Add New Appointment
                    </c:if>
                </h2>
            </caption>

            <c:if test="${appointment != null}">
                <input type="hidden" name="id" value="<c:out value='${appointment.app_id}' />" />
            </c:if>

            <fieldset class="form-group">
                <label>Patient</label>
                <select id="pat_id" name="pat_id" class="form-control" required>
                    <c:forEach var="patient" items="${patients}">
                        <option value="${patient.pat_id}" <c:if test="${appointment != null && patient.pat_id == appointment.pat_id}">selected</c:if>>
                            ${patient.firstname} ${patient.lastname}
                        </option>
                    </c:forEach>
                </select>
            </fieldset>

            <fieldset class="form-group">
                <label>Doctor</label>
                <select id="DoctorID" name="DoctorID" class="form-control" required>
                    <c:forEach var="doctor" items="${doctors}">
                        <option value="${doctor.doctorID}" <c:if test="${appointment != null && doctor.doctorID == appointment.doctorID}">selected</c:if>>
                            Dr. ${doctor.firstName} ${doctor.lastName}
                        </option>
                    </c:forEach>
                </select>
            </fieldset>

            <fieldset class="form-group">
                <label>Date of Appointment</label>
                <input type="date" value="<c:out value='${appointment.dateOfApp}' />" class="form-control" name="dateOfApp" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Time of Appointment</label>
                <input type="text" value="<c:out value='${appointment.timeOfApp}' />" class="form-control" name="timeOfApp" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Reason for Appointment</label>
                <input type="text" value="<c:out value='${appointment.reason}' />" class="form-control" name="reason" required="required">
            </fieldset>

            <fieldset class="form-group">
			    <label>Appointment Status</label>
			    <select id="status" name="status" class="form-control" required>
			        <option value="Scheduled" <c:if test="${appointment != null && appointment.status == 'Scheduled'}">selected</c:if>>Scheduled</option>
			        <option value="Completed" <c:if test="${appointment != null && appointment.status == 'Completed'}">selected</c:if>>Completed</option>
			        <option value="Cancelled" <c:if test="${appointment != null && appointment.status == 'Cancelled'}">selected</c:if>>Cancelled</option>
			        <option value="No Show" <c:if test="${appointment != null && appointment.status == 'No Show'}">selected</c:if>>No Show</option>
			        <option value="In Progress" <c:if test="${appointment != null && appointment.status == 'In Progress'}">selected</c:if>>In Progress</option>
			        <option value="Rescheduled" <c:if test="${appointment != null && appointment.status == 'Rescheduled'}">selected</c:if>>Rescheduled</option>
			    </select>
			</fieldset>


            <fieldset class="form-group">
                <label>Notes</label>
                <textarea class="form-control" name="notes" required="required"><c:out value='${appointment.notes}' /></textarea>
            </fieldset>

            <button type="submit" class="btn btn-success">Submit</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
