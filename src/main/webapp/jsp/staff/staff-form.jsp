<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Staff Form</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="#" class="navbar-brand">Staff Management</a>
        </div>

        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/StaffServlet?action=list" class="nav-link">Staff Records</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <c:if test="${staff != null}">
                <form action="StaffServlet?action=update" method="post">
            </c:if>
            <c:if test="${staff == null}">
                <form action="StaffServlet?action=insert" method="post">
            </c:if>

            <caption>
                <h2>
                    <c:if test="${staff != null}">
                        Edit Staff Record
                    </c:if>
                    <c:if test="${staff == null}">
                        Add New Staff Record
                    </c:if>
                </h2>
            </caption>

            <c:if test="${staff != null}">
                <input type="hidden" name="staff_id" value="<c:out value='${staff.staff_id}' />" />
            </c:if>

            <fieldset class="form-group">
                <label>First Name</label>
                <input type="text" value="<c:out value='${staff.firstname}' />" class="form-control" name="firstname" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Last Name</label>
                <input type="text" value="<c:out value='${staff.lastname}' />" class="form-control" name="lastname" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Role</label>
                <input type="text" value="<c:out value='${staff.role}' />" class="form-control" name="role" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Department</label>
                <input type="text" value="<c:out value='${staff.department}' />" class="form-control" name="department" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Phone Number</label>
                <input type="text" pattern="\d{10}" value="<c:out value='${staff.phone}' />" class="form-control" name="phone" required="required" title="Phone number must be 10 digits">
            </fieldset>

            <fieldset class="form-group">
                <label>Email</label>
                <input type="email" value="<c:out value='${staff.email}' />" class="form-control" name="email" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Employment Date</label>
                <input type="date" value="<c:out value='${staff.employment_date}' />" class="form-control" name="employment_date" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Salary</label>
                <input type="number" value="<c:out value='${staff.salary}' />" class="form-control" name="salary" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>Shift Timing</label>
                <input type="text" value="<c:out value='${staff.shift_timing}' />" class="form-control" name="shift_timing" required="required">
            </fieldset>

            <button type="submit" class="btn btn-success">Submit</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
