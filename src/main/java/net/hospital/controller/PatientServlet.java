package net.hospital.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.hospital.dao.PatientDao;
import net.hospital.model.Patient;

@WebServlet("/PatientServlet/*")
public class PatientServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private PatientDao patDao;

    public PatientServlet() {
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
                    insertPat(request, response);
                    break;
                case "delete":
                    deletePat(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updatePat(request, response);
                    break;
                case "search":
                    searchPat(request, response);
                    break;
                case "list":
                default:
                    listPat(request, response);
                    break;
            }
        } catch (SQLException | IOException | ServletException e) {
            throw new ServletException(e);
        }
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/patient/pat-form.jsp");
        dispatcher.forward(request, response);
    }

    private void insertPat(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String dobString = request.getParameter("dob");
        LocalDate dob = LocalDate.parse(dobString, formatter);
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String emer_cont_name = request.getParameter("emer_cont_name");
        String emer_cont_phone = request.getParameter("emer_cont_phone");
        String ins_provider = request.getParameter("ins_provider");
        String ins_policy_number = request.getParameter("ins_policy_number");
        String med_history = request.getParameter("med_history");
        String curr_medications = request.getParameter("curr_medications");

        Patient newPat = new Patient(firstname, lastname, dob, gender, address, phone, email, emer_cont_name, emer_cont_phone, ins_provider, ins_policy_number, med_history, curr_medications);
        patDao.insertPatient(newPat);
        response.sendRedirect("PatientServlet?action=list");
    }

    private void deletePat(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        patDao.deletePatient(id);
        response.sendRedirect("PatientServlet?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        int pat_id = Integer.parseInt(request.getParameter("id"));
        Patient existingPatient = patDao.selectPatient(pat_id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/patient/pat-form.jsp");
        request.setAttribute("patient", existingPatient);
        dispatcher.forward(request, response);
    }

    private void updatePat(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int pat_id = Integer.parseInt(request.getParameter("id"));
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String dobString = request.getParameter("dob");
        LocalDate dob = LocalDate.parse(dobString, formatter);
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String emer_cont_name = request.getParameter("emer_cont_name");
        String emer_cont_phone = request.getParameter("emer_cont_phone");
        String ins_provider = request.getParameter("ins_provider");
        String ins_policy_number = request.getParameter("ins_policy_number");
        String med_history = request.getParameter("med_history");
        String curr_medications = request.getParameter("curr_medications");

        Patient newPat = new Patient(pat_id, firstname, lastname, dob, gender, address, phone, email, emer_cont_name, emer_cont_phone, ins_provider, ins_policy_number, med_history, curr_medications);
        patDao.updatePatient(newPat);
        response.sendRedirect("PatientServlet?action=list");
    }

    private void listPat(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        List<Patient> listPat = patDao.selectAllPatients();
        request.setAttribute("listPatient", listPat);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/patient/pat-list.jsp");
        dispatcher.forward(request, response);
    }

    private void searchPat(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        String idParam = request.getParameter("pat_id");
        Integer id = null;

        if (idParam != null && !idParam.isEmpty()) {
            try {
                id = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid ID format");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/patient/pat-list.jsp");
                dispatcher.forward(request, response);
                return;
            }
        }

        List<Patient> listPat;
        if (id != null) {
            listPat = patDao.searchPatientId(id);
        } else {
            listPat = patDao.selectAllPatients();
        }

        request.setAttribute("listPatient", listPat);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/patient/pat-list.jsp");
        dispatcher.forward(request, response);
    }
}
