package net.hospital.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.hospital.dao.DoctorDao;
import net.hospital.model.Doctor;

@WebServlet("/DoctorServlet/*")
public class DoctorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private DoctorDao docDao;

    public DoctorServlet() {
        this.docDao = new DoctorDao();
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
                    insertDoctor(request, response);
                    break;
                case "delete":
                    deleteDoctor(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateDoctor(request, response);
                    break;
                case "search":
                    searchDoctor(request, response);
                    break;
                case "list":
                default:
                    listDoctors(request, response);
                    break;
            }
        } catch (SQLException | IOException | ServletException e) {
            throw new ServletException(e);
        }
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/doctor/doc-form.jsp");
        dispatcher.forward(request, response);
    }

    private void insertDoctor(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        String firstName = request.getParameter("FirstName");
        String lastName = request.getParameter("LastName");
        String specialty = request.getParameter("Specialty");
        String department = request.getParameter("Department");
        String phoneNumber = request.getParameter("PhoneNumber");
        String email = request.getParameter("Email");
        String officeAddress = request.getParameter("OfficeAddress");
        String licenseNumber = request.getParameter("LicenseNumber");
        int yearsOfExperience = Integer.parseInt(request.getParameter("YearsOfExperience"));
        String education = request.getParameter("Education");
        String certifications = request.getParameter("Certifications");
        String workingHours = request.getParameter("WorkingHours");

        Doctor newDoc = new Doctor(0, firstName, lastName, specialty, department, phoneNumber, email, officeAddress, licenseNumber, yearsOfExperience, education, certifications, workingHours);
        docDao.insertDoctor(newDoc);
        response.sendRedirect("DoctorServlet?action=list");
    }

    private void deleteDoctor(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        docDao.deleteDoctor(id);
        response.sendRedirect("DoctorServlet?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        int doctorID = Integer.parseInt(request.getParameter("id"));
        Doctor existingDoctor = docDao.selectDoctor(doctorID);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/doctor/doc-form.jsp");
        request.setAttribute("doctor", existingDoctor);
        dispatcher.forward(request, response);
    }

    private void updateDoctor(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int doctorID = Integer.parseInt(request.getParameter("id"));
        String firstName = request.getParameter("FirstName");
        String lastName = request.getParameter("LastName");
        String specialty = request.getParameter("Specialty");
        String department = request.getParameter("Department");
        String phoneNumber = request.getParameter("PhoneNumber");
        String email = request.getParameter("Email");
        String officeAddress = request.getParameter("OfficeAddress");
        String licenseNumber = request.getParameter("LicenseNumber");
        int yearsOfExperience = Integer.parseInt(request.getParameter("YearsOfExperience"));
        String education = request.getParameter("Education");
        String certifications = request.getParameter("Certifications");
        String workingHours = request.getParameter("WorkingHours");

        Doctor updatedDoc = new Doctor(doctorID, firstName, lastName, specialty, department, phoneNumber, email, officeAddress, licenseNumber, yearsOfExperience, education, certifications, workingHours);
        docDao.updateDoctor(updatedDoc);
        response.sendRedirect("DoctorServlet?action=list");
    }

    private void listDoctors(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        List<Doctor> listDoctors = docDao.selectAllDoctors();
        request.setAttribute("listDoctors", listDoctors);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/doctor/doc-list.jsp");
        dispatcher.forward(request, response);
    }

    private void searchDoctor(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        String idParam = request.getParameter("doctorID");
        Integer id = null;

        if (idParam != null && !idParam.isEmpty()) {
            try {
                id = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid ID format");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/doctor/doc-list.jsp");
                dispatcher.forward(request, response);
                return;
            }
        }

        List<Doctor> listDoctors;
        if (id != null) {
            listDoctors = docDao.searchDoctorById(id);
        } else {
            listDoctors = docDao.selectAllDoctors();
        }

        request.setAttribute("listDoctors", listDoctors);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/doctor/doc-list.jsp");
        dispatcher.forward(request, response);
    }
}
