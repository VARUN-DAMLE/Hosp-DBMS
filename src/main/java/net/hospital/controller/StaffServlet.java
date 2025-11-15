package net.hospital.controller;

import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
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

import net.hospital.dao.StaffDao;
import net.hospital.model.Billing;
import net.hospital.model.Staff;

@WebServlet("/StaffServlet/*")
public class StaffServlet extends HttpServlet{
    private static final long serialVersionUID = 1L;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    private StaffDao staffDao;
    
    public StaffServlet() {
    	this.staffDao = new StaffDao();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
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
                    insertStaff(request, response);
                    break;
                case "delete":
                    deleteStaff(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateStaff(request, response);
                    break;
                case "search":
                    searchStaff(request, response);
                    break;
                case "list":
                default:
                    listStaff(request, response);
                    break;
            }
        } catch (SQLException | IOException | ServletException e) {
            throw new ServletException(e);
        }
		
			
		
	}

	private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/staff/staff-form.jsp");
		dispatcher.forward(request, response);
	}
	
	private void insertStaff(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		String firstname = request.getParameter("firstname");
		String lastname = request.getParameter("lastname");
		String role = request.getParameter("role");
		String department = request.getParameter("department");
		String phone = request.getParameter("phone");
		String email = request.getParameter("email");
		String emp_date_str = request.getParameter("employment_date");
		LocalDate employment_date = LocalDate.parse(emp_date_str, formatter);
		int salary = Integer.parseInt(request.getParameter("salary"));
		String shift_timing = request.getParameter("shift_timing");
		
		Staff staff = new Staff(firstname, lastname, role, department, phone, email, employment_date, salary, shift_timing);
		staffDao.insertStaff(staff);
		response.sendRedirect("StaffServlet?action=list");
	}
	
	private void deleteStaff(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		staffDao.deleteStaff(id);
		response.sendRedirect("StaffServlet?action=list");
	}
	
	private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		Staff existingStaff = staffDao.selectStaffByID(id);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/staff/staff-form.jsp");
		request.setAttribute("staff", existingStaff);
		dispatcher.forward(request, response);
	}
	
	private void updateStaff(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		int staff_id = Integer.parseInt(request.getParameter("staff_id"));
		String firstname = request.getParameter("firstname");
		String lastname = request.getParameter("lastname");
		String role = request.getParameter("role");
		String department = request.getParameter("department");
		String phone = request.getParameter("phone");
		String email = request.getParameter("email");
		String emp_date_str = request.getParameter("employment_date");
		LocalDate employment_date = LocalDate.parse(emp_date_str, formatter);
		int salary = Integer.parseInt(request.getParameter("salary"));
		String shift_timing = request.getParameter("shift_timing");
		
		Staff staff = new Staff(staff_id, firstname, lastname, role, department, phone, email, employment_date, salary, shift_timing);
		staffDao.UpdateStaff(staff);
		response.sendRedirect("StaffServlet?action=list");
	}

	private void searchStaff(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		String idParam = request.getParameter("id");
		Integer id = null;
		
		if (idParam != null && !idParam.isEmpty()) {
            try {
                id = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid ID format");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/staff/staff-list.jsp");
                dispatcher.forward(request, response);
                return;
            }
        }
		
		List<Staff> listStaff;
        if (id != null) {
            listStaff = staffDao.searchStaffByID(id);
        } else {
            listStaff = staffDao.selectAllStaff();
        }

        request.setAttribute("listStaff", listStaff);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/staff/staff-list.jsp");
        dispatcher.forward(request, response);
	}
	
	private void listStaff(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Staff> listStaff = staffDao.selectAllStaff();
        request.setAttribute("listStaff", listStaff);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/staff/staff-list.jsp");
        dispatcher.forward(request, response);
	}
	
}
