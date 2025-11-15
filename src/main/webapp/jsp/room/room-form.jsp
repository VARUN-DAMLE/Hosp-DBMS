<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Room Form</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="#" class="navbar-brand">Room Management</a>
        </div>

        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/RoomServlet?action=list" class="nav-link">Room Records</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <c:if test="${room != null}">
                <form action="RoomServlet?action=update" method="post">
            </c:if>
            <c:if test="${room == null}">
                <form action="RoomServlet?action=insert" method="post">
            </c:if>

            <caption>
                <h2>
                    <c:if test="${room != null}">
                        Edit Room Record
                    </c:if>
                    <c:if test="${room == null}">
                        Add New Room Record
                    </c:if>
                </h2>
            </caption>

            <c:if test="${room != null}">
                <input type="hidden" name="room_id" value="<c:out value='${room.room_id}' />" />
            </c:if>

            <fieldset class="form-group">
                <label>Room Type</label>
                <select name="type" class="form-control" required>
                    <option value="Single" <c:if test="${room != null && room.type == 'Single'}">selected</c:if>>Single</option>
                    <option value="Double" <c:if test="${room != null && room.type == 'Double'}">selected</c:if>>Double</option>
                    <option value="Suite" <c:if test="${room != null && room.type == 'Suite'}">selected</c:if>>Suite</option>
                </select>
            </fieldset>

            <fieldset class="form-group">
                <label>Department</label>
                <input type="text" value="<c:out value='${room.department}' />" class="form-control" name="department" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Status</label>
                <select name="status" class="form-control" required>
                    <option value="Available" <c:if test="${room != null && room.status == 'Available'}">selected</c:if>>Available</option>
                    <option value="Occupied" <c:if test="${room != null && room.status == 'Occupied'}">selected</c:if>>Occupied</option>
                    <option value="Under Maintenance" <c:if test="${room != null && room.status == 'Under Maintenance'}">selected</c:if>>Under Maintenance</option>
                </select>
            </fieldset>

            <fieldset class="form-group">
                <label>Assigned Patient</label>
                <select id="pat_id" name="pat_id" class="form-control">
                    <option value="">None</option>
                    <c:forEach var="patient" items="${patients}">
                        <option value="${patient.pat_id}" <c:if test="${room != null && patient.pat_id == room.pat_id}">selected</c:if>>
                            ${patient.firstname} ${patient.lastname}
                        </option>
                    </c:forEach>
                </select>
            </fieldset>

            <fieldset class="form-group">
                <label>Cleaning Status</label>
                <input type="text" value="<c:out value='${room.cleaning}' />" class="form-control" name="cleaning" required="required">
            </fieldset>

            <button type="submit" class="btn btn-success">Submit</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
