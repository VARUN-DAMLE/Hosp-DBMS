<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>View Appointment</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
    <style>
	    .custom-width {
	        max-width: 700px; /* Adjust width here */
	        margin: 0 auto;   /* Center the div horizontally */
	    }
        .form-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: space-between;
        }
        .form-group {
            width: 48%;
            margin-bottom: 1rem;
        }
        .full-width {
            width: 100%;
        }
        .form-label {
            font-weight: bold;
        }
        .form-value {
            padding: 0.375rem 0.75rem;
            background-color: #f8f9fa;
            border-radius: 5px;
            border: 1px solid #ced4da;
            margin-bottom: 1rem;
        }
    </style>
</head>
<body>
<script src="https://cdnjs.cloudflare.com/ajax/libs/html2pdf.js/0.9.2/html2pdf.bundle.min.js"></script>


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
<div class="container custom-width">
    
    <div class="card">
        <div class="card-body">
        <div class="text-center mb-4">
	        <h1>City General Hospital</h1>
	        <p>Providing Quality Care Since 1990</p>
	    </div>
            <h2>Appointment Details</h2>
            <div class="form-container">
                <div class="form-group">
                    <label class="form-label">Patient</label>
                    <div class="form-value">${appointment.pat_id}</div>
                </div>

                <div class="form-group">
                    <label class="form-label">Doctor</label>
                    <div class="form-value">Dr. ${appointment.doctorID}</div>
                </div>

                <div class="form-group">
                    <label class="form-label">Date of Appointment</label>
                    <div class="form-value"><c:out value='${appointment.dateOfApp}' /></div>
                </div>

                <div class="form-group">
                    <label class="form-label">Time of Appointment</label>
                    <div class="form-value"><c:out value='${appointment.timeOfApp}' /></div>
                </div>

                <div class="form-group">
                    <label class="form-label">Status</label>
                    <div class="form-value">${appointment.status}</div>
                </div>

                <div class="form-group full-width">
                    <label class="form-label">Reason for Appointment</label>
                    <div class="form-value"><c:out value='${appointment.reason}' /></div>
                </div>

                <div class="form-group full-width">
                    <label class="form-label">Notes</label>
                    <div class="form-value"><c:out value='${appointment.notes}' /></div>
                </div>
            </div>
        </div>
    </div>
    <br>
    <div class="d-flex justify-content-between mb-3">
    <div align="left">
        <!-- This space can be used for any text or elements aligned to the left -->
    </div>
    <button id="download-pdf" class="btn btn-primary">Download as PDF</button>
</div>
</div>
<script>
    document.getElementById("download-pdf").addEventListener("click", function () {
        var element = document.querySelector(".card-body"); // Select the element you want to convert to PDF
        html2pdf()
            .from(element)
            .set({
                margin: 1,
                filename: 'appointment-details.pdf',
                html2canvas: { scale: 2 }, // Higher scale for better quality
                jsPDF: { orientation: 'portrait' }
            })
            .save();
    });
</script>

</body>
</html>
