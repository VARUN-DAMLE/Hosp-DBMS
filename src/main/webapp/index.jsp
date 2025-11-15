<!DOCTYPE html>
<html>
<head>
    <title>Hospital Management System</title>
    <link rel="stylesheet" type="text/css" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
            margin: 0;
            padding: 0;
        }

        .main-container {
            display: flex;
            justify-content: center;
            align-items: center;
            margin-top: 50px;
        }

        .container {
            margin: 20px;
            text-align: center;
        }

        .container img {
            width: 150px;
            height: auto;
            cursor: pointer;
            border: 2px solid #ddd;
            border-radius: 8px;
            transition: transform 0.3s, box-shadow 0.3s;
        }

        .container img:hover {
            transform: scale(1.1);
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }

        .header {
            background-color: tomato;
            padding: 20px;
            color: white;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="header">
        <h1>Hospital Management System</h1>
    </div>
    <div class="main-container">
        <div class="container">
            <a href="PatientServlet?action=list">
                <img src="images/patient.png" alt="Manage Patients">
            </a>
        </div>
        
        <div class="container">
            <a href="DoctorServlet?action=list">
                <img src="images/doctor.png" alt="Manage Doctors">
            </a>
        </div>
        
        <div class="container">
            <a href="AppointmentServlet?action=list">
                <img src="images/appoint.png" alt="Manage Appointments">
            </a>
        </div>
        
        <div class="container">
            <a href="MedRecServlet?action=list">
                <img src="images/medrec.png" alt="Manage Medical Records">
            </a>
        </div>
    </div>
    
    <div class="main-container">
        <div class="container">
            <a href="BillServlet?action=list">
                <img src="images/billing.png" alt="Manage Bills">
            </a>
        </div>
        
        <div class="container">
            <a href="StaffServlet?action=list">
                <img src="images/staff.png" alt="Manage Staff">
            </a>
        </div>
        
        <div class="container">
            <a href="RoomServlet?action=list">
                <img src="images/room.png" alt="Manage Rooms">
            </a>
        </div>
        
        <div class="container">
            <a href="LabTestServlet?action=list">
                <img src="images/labtest.png" alt="Manage Lab Tests">
            </a>
        </div>
    </div>
</body>
</html>
