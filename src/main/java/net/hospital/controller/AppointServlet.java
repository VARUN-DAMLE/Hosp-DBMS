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

import net.hospital.dao.AppointDao;
import net.hospital.dao.DoctorDao;
import net.hospital.dao.PatientDao;
import net.hospital.model.Appoint;
import net.hospital.model.Doctor;
import net.hospital.model.Patient;

@WebServlet("/AppointmentServlet/*")
public class AppointServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private AppointDao appDao;
    private DoctorDao docDao;
    private PatientDao patDao;
    

    public AppointServlet() {
        this.docDao = new DoctorDao();
        this.appDao = new AppointDao();
        this.patDao = new PatientDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action"); // Get the action parameter

        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertAppointment(request, response);
                    break;
                case "delete":
                    deleteAppointment(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateAppointment(request, response);
                    break;
                case "search":
                    searchAppointment(request, response);
                    break;
                    
                case "display":
                    displayEntry(request, response);
                    break;
                    
                case "list":
                default:
                    listAppointment(request, response);
                    break;
            }
        } catch (SQLException | IOException | ServletException e) {
            throw new ServletException(e);
        }
    }

    private void displayEntry(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
    	List<Patient> patients = patDao.selectAllPatients();
        List<Doctor> doctors = docDao.selectAllDoctors();

        request.setAttribute("patients", patients);
        request.setAttribute("doctors", doctors);
        
        int app_id = Integer.parseInt(request.getParameter("id"));
        Appoint existingAppointment = appDao.selectAppointment(app_id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/appointment/display-app-entry.jsp");
        request.setAttribute("appointment", existingAppointment);
        dispatcher.forward(request, response);
		
		
	}

	private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
    	List<Patient> patients = patDao.selectAllPatients();
        List<Doctor> doctors = docDao.selectAllDoctors();

        request.setAttribute("patients", patients);
        request.setAttribute("doctors", doctors);

        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/appointment/app-form.jsp");
        dispatcher.forward(request, response);
    }

    private void insertAppointment(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int pat_id = Integer.parseInt(request.getParameter("pat_id"));
        int DoctorID = Integer.parseInt(request.getParameter("DoctorID"));
        String dateOfAppString = request.getParameter("dateOfApp");
        LocalDate dateOfApp = LocalDate.parse(dateOfAppString, formatter);
        String timeOfApp = request.getParameter("timeOfApp");
        String reason = request.getParameter("reason");
        String status = request.getParameter("status");
        String notes = request.getParameter("notes");

        Appoint newApp = new Appoint (pat_id, DoctorID, dateOfApp, timeOfApp, reason, status, notes);
        appDao.insertAppointment(newApp);
        response.sendRedirect("AppointmentServlet?action=list");
    }
    
    private void deleteAppointment(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        appDao.deleteAppointment(id);
        response.sendRedirect("AppointmentServlet?action=list");
    }
    

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
    	List<Patient> patients = patDao.selectAllPatients();
        List<Doctor> doctors = docDao.selectAllDoctors();

        request.setAttribute("patients", patients);
        request.setAttribute("doctors", doctors);
        
        int app_id = Integer.parseInt(request.getParameter("id"));
        Appoint existingAppointment = appDao.selectAppointment(app_id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/appointment/app-form.jsp");
        request.setAttribute("appointment", existingAppointment);
        dispatcher.forward(request, response);
    }
    
    //ithparenta zalay edit


    private void updateAppointment(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
    	int app_id = Integer.parseInt(request.getParameter("id"));
    	int pat_id = Integer.parseInt(request.getParameter("pat_id"));
        int DoctorID = Integer.parseInt(request.getParameter("DoctorID"));
        String dateOfAppString = request.getParameter("dateOfApp");
        LocalDate dateOfApp = LocalDate.parse(dateOfAppString, formatter);
        String timeOfApp = request.getParameter("timeOfApp");
        String reason = request.getParameter("reason");
        String status = request.getParameter("status");
        String notes = request.getParameter("notes");

        Appoint newApp = new Appoint (app_id, pat_id, DoctorID, dateOfApp, timeOfApp, reason, status, notes);
        appDao.updateAppointment(newApp);
        response.sendRedirect("AppointmentServlet?action=list");
    }

    private void listAppointment(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        List<Appoint> listAppointments = appDao.selectAllAppointments();
        request.setAttribute("listAppointments", listAppointments);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/appointment/app-list.jsp");
        dispatcher.forward(request, response);
    }

    private void searchAppointment(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        String idParam = request.getParameter("app_id");
        Integer id = null;

        if (idParam != null && !idParam.isEmpty()) {
            try {
                id = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid ID format");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/appointment/app-list.jsp");
                dispatcher.forward(request, response);
                return;
            }
        }

        List<Appoint> listAppointments;
        if (id != null) {
            listAppointments = appDao.searchAppointmentById(id);
        } else {
            listAppointments = appDao.selectAllAppointments();
        }

        request.setAttribute("listAppointments", listAppointments);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/appointment/app-list.jsp");
        dispatcher.forward(request, response);
    }
}
