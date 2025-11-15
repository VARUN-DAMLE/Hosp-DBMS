package net.hospital.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.hospital.dao.BillingDao;
import net.hospital.dao.PatientDao;
import net.hospital.model.Billing;
import net.hospital.model.Patient;

@WebServlet("/BillServlet/*")
public class BillingServlet extends HttpServlet{
    private static final long serialVersionUID = 1L;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    private BillingDao billDao;
    private PatientDao patDao;
    
    public BillingServlet(){
    	this.billDao = new BillingDao();
    	this.patDao = new PatientDao();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	this.doGet(request, response);
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException {
    	String action = request.getParameter("action");
    	
    	if(action == null) {
    		action = "list";
    	}
    	try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertBill(request, response);
                    break;
                case "delete":
                    deleteBill(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateBill(request, response);
                    break;
                case "search":
                    searchBill(request, response);
                    break;
                case "list":
                default:
                    listBill(request, response);
                    break;
            }
        } catch (SQLException | IOException | ServletException e) {
            throw new ServletException(e);
        }
    	
    	
    }

	private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		List<Patient> patients = patDao.selectAllPatients();
		request.setAttribute("patients", patients);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/billing/bill-form.jsp");
		dispatcher.forward(request, response);

	}
	
	private void insertBill(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		int pat_id = Integer.parseInt(request.getParameter("pat_id"));
		
		String date_of_bill_string = request.getParameter("date_of_bill");
		LocalDate date_of_bill = LocalDate.parse(date_of_bill_string, formatter);
		
		String list_of_services = request.getParameter("list_of_services");
		int total_amount = Integer.parseInt(request.getParameter("total_amount"));
		int amount_paid = Integer.parseInt(request.getParameter("amount_paid"));
		int insurance_coverage_amount = Integer.parseInt(request.getParameter("insurance_coverage_amount"));
		int outstanding_balance = Integer.parseInt(request.getParameter("outstanding_balance"));

		String payment_due_date_string = request.getParameter("payment_due_date");
		LocalDate payment_due_date = LocalDate.parse(payment_due_date_string, formatter);

		Billing bill = new Billing(pat_id, date_of_bill, list_of_services, total_amount, amount_paid, insurance_coverage_amount, outstanding_balance, payment_due_date);
		billDao.insertBill(bill);
		response.sendRedirect("BillServlet?action=list");
	}
	
	private void deleteBill(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		int bill_id = Integer.parseInt(request.getParameter("id"));
		billDao.deleteBill(bill_id);
		response.sendRedirect("BillServlet?action=list");
	}
	
	private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		List<Patient> patients = patDao.selectAllPatients();
		request.setAttribute("patients", patients);
		
		int bill_id = Integer.parseInt(request.getParameter("id"));
		Billing existingBill = billDao.selectBillbyId(bill_id);
		RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/billing/bill-form.jsp");
		request.setAttribute("bill", existingBill);
		dispatcher.forward(request, response);
	}
	
	private void updateBill(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		int bill_id = Integer.parseInt(request.getParameter("bill_id"));
		int pat_id = Integer.parseInt(request.getParameter("pat_id"));
		String date_of_bill_string = request.getParameter("date_of_bill");
		LocalDate date_of_bill = LocalDate.parse(date_of_bill_string, formatter);
		String list_of_services = request.getParameter("list_of_services");
		int total_amount = Integer.parseInt(request.getParameter("total_amount"));
		int amount_paid = Integer.parseInt(request.getParameter("amount_paid"));
		int insurance_coverage_amount = Integer.parseInt(request.getParameter("insurance_coverage_amount"));
		int outstanding_balance = Integer.parseInt(request.getParameter("outstanding_balance"));

		String payment_due_date_string = request.getParameter("payment_due_date");
		LocalDate payment_due_date = LocalDate.parse(payment_due_date_string, formatter);
		
		Billing bill = new Billing(bill_id, pat_id, date_of_bill, list_of_services, total_amount, amount_paid, insurance_coverage_amount, outstanding_balance, payment_due_date);
		billDao.updateBill(bill);
		response.sendRedirect("BillServlet?action=list");
	}
	
	private void searchBill(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		String idParam = request.getParameter("id");
		Integer id = null;
		
		if (idParam != null && !idParam.isEmpty()) {
            try {
                id = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid ID format");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/billing/bill-list.jsp");
                dispatcher.forward(request, response);
                return;
            }
        }
		
		List<Billing> listBills;
        if (id != null) {
            listBills = billDao.searchBillbyId(id);
        } else {
            listBills = billDao.selectAllBills();
        }

        request.setAttribute("listBills", listBills);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/billing/bill-list.jsp");
        dispatcher.forward(request, response);
	}
	
	private void listBill(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		List<Billing> listBills = billDao.selectAllBills();
        request.setAttribute("listBills", listBills);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/billing/bill-list.jsp");
        dispatcher.forward(request, response);
	}
}
