<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
    <title>Billing Form</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: tomato">
        <div>
            <a href="#" class="navbar-brand">Billing Management App</a>
        </div>

        <ul class="navbar-nav">
            <li><a href="<%=request.getContextPath()%>/BillServlet?action=list" class="nav-link">Billing Records</a></li>
        </ul>
    </nav>
</header>
<br>
<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <c:if test="${bill != null}">
                <form action="BillServlet?action=update" method="post">
            </c:if>
            <c:if test="${bill == null}">
                <form action="BillServlet?action=insert" method="post">
            </c:if>

            <caption>
                <h2>
                    <c:if test="${bill != null}">
                        Edit Billing Record
                    </c:if>
                    <c:if test="${bill == null}">
                        Add New Billing Record
                    </c:if>
                </h2>
            </caption>

            <c:if test="${bill != null}">
                <input type="hidden" name="bill_id" value="<c:out value='${bill.bill_id}' />" />
            </c:if>

            <fieldset class="form-group">
                <label>Patient</label>
                <select id="pat_id" name="pat_id" class="form-control" required>
                    <c:forEach var="patient" items="${patients}">
                        <option value="${patient.pat_id}" <c:if test="${bill != null && patient.pat_id == bill.pat_id}">selected</c:if>>
                            ${patient.firstname} ${patient.lastname}
                        </option>
                    </c:forEach>
                </select>
            </fieldset>

            <fieldset class="form-group">
                <label>Date of Bill</label>
                <input type="date" value="<c:out value='${bill.date_of_bill}' />" class="form-control" name="date_of_bill" required="required">
            </fieldset>

            <fieldset class="form-group">
                <label>List of Services</label>
                <input type="text" value="<c:out value='${bill.list_of_services}' />" class="form-control" name="list_of_services" required="required">
            </fieldset>

            <fieldset class="form-group">
			    <label>Total Amount</label>
			    <input type="number" value="<c:out value='${bill.total_amount}' />" class="form-control" name="total_amount" required="required">
			</fieldset>
			
			<fieldset class="form-group">
			    <label>Amount Paid</label>
			    <input type="number" value="<c:out value='${bill.amount_paid}' />" class="form-control" name="amount_paid" required="required">
			</fieldset>
			
			<fieldset class="form-group">
			    <label>Insurance Coverage Amount</label>
			    <input type="number" value="<c:out value='${bill.insurance_coverage_amount}' />" class="form-control" name="insurance_coverage_amount">
			</fieldset>
			
			<fieldset class="form-group">
			    <label>Outstanding Balance</label>
			    <input type="number" value="<c:out value='${bill.outstanding_balance}' />" class="form-control" name="outstanding_balance">
			</fieldset>


            <fieldset class="form-group">
                <label>Payment Due Date</label>
                <input type="date" value="<c:out value='${bill.payment_due_date}' />" class="form-control" name="payment_due_date">
            </fieldset>

            <button type="submit" class="btn btn-success">Submit</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
