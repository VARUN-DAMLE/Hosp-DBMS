<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Billing List</title>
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
            <li><a href="${pageContext.request.contextPath}/BillServlet?action=list" class="nav-link">Billing Records</a></li>
        </ul>
    </nav>
</header>
<br>

<div class="container">
    <h3 class="text-center">Billing Records</h3>
    <hr>
    <div class="text-left">
        <form action="${pageContext.request.contextPath}/BillServlet" method="get" class="form-inline">
            <div class="form-group mx-sm-3 mb-2">
                <input type="text" class="form-control" name="id" placeholder="Search by ID">
            </div>
            <input type="hidden" name="action" value="search">
            <button type="submit" class="btn btn-primary mb-2">Search</button>
        </form>
        <a href="${pageContext.request.contextPath}/BillServlet?action=new" class="btn btn-success">Add Billing Record</a>
        <button onclick="location.href='<%=request.getContextPath()%>/index.jsp'" class="btn btn-primary">Back to Home</button>
    </div>
    <br>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>Bill ID</th>
                <th>Patient ID</th>
                <th>Date Of Bill</th>
                <th>List Of Services</th>
                <th>Total Amount</th>
                <th>Amount Paid</th>
                <th>Insurance Coverage</th>
                <th>Outstanding Balance</th>
                <th>Payment Due Date</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="bill" items="${listBills}">
                <tr>
                    <td><c:out value="${bill.bill_id}" /></td>
                    <td><c:out value="${bill.pat_id}" /></td>
                    <td><c:out value="${bill.date_of_bill}" /></td>
                    <td><c:out value="${bill.list_of_services}" /></td>
                    <td><c:out value="${bill.total_amount}" /></td>
                    <td><c:out value="${bill.amount_paid}" /></td>
                    <td><c:out value="${bill.insurance_coverage_amount}" /></td>
                    <td><c:out value="${bill.outstanding_balance}" /></td>
                    <td><c:out value="${bill.payment_due_date}" /></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/BillServlet?action=edit&id=${bill.bill_id}">Edit</a>
                        &nbsp;&nbsp;&nbsp;&nbsp;
                        <a href="${pageContext.request.contextPath}/BillServlet?action=delete&id=${bill.bill_id}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
