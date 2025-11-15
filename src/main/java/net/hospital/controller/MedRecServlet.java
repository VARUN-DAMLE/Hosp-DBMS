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

import net.hospital.dao.DoctorDao;
import net.hospital.dao.MedRecDao;
import net.hospital.dao.PatientDao;
import net.hospital.model.Doctor;
import net.hospital.model.MedRec;
import net.hospital.model.Patient;

@WebServlet("/MedRecServlet/*")
public class MedRecServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    private MedRecDao medDao;
    private PatientDao patDao;
    private DoctorDao docDao;
    
    public MedRecServlet()
    {
    	this.docDao = new DoctorDao();
    	this.medDao = new MedRecDao();
    	this.patDao = new PatientDao();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	this.doGet(request, response);
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		
		if(action == null) {
			action = "list";
		}
		
		try {
			switch(action) {
			case "new":
                showNewForm(request, response);
                break;
            case "insert":
                insertMedRec(request, response);
                break;
            case "delete":
                deleteMedRec(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "update":
                updateMedRec(request, response);
                break;
            case "search":
                searchMedRec(request, response);
                break;
            case "list":
            default:
                listMedRec(request, response);
                break;
			}
		}catch(SQLException | IOException | ServletException e) {
			throw new ServletException(e);
		}
	}

	private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		List<Patient> patients = patDao.selectAllPatients();
        List<Doctor> doctors = docDao.selectAllDoctors();

        request.setAttribute("patients", patients);
        request.setAttribute("doctors", doctors);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/medrec/medrec-form.jsp");
		dispatcher.forward(request, response);
		}
	
	private void insertMedRec(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, NumberFormatException {
		int pat_id = Integer.parseInt(request.getParameter("pat_id"));
		int DoctorID = Integer.parseInt(request.getParameter("DoctorID"));
		
		String dateString = request.getParameter("dateOfRec");
		LocalDate dateOfRec = LocalDate.parse(dateString, formatter);
		
		String diag = request.getParameter("diag");
		String treatmentPlan = request.getParameter("treatmentPlan");
		String labTestResults = request.getParameter("labTestResults");
		String prescribedMeds = request.getParameter("prescribedMeds");
		String followdate = request.getParameter("followUp");
		LocalDate followUp = LocalDate.parse(followdate, formatter);
		String notes = request.getParameter("notes");
		
		MedRec medrec = new MedRec(pat_id, DoctorID, dateOfRec, diag, treatmentPlan, labTestResults, prescribedMeds, followUp, notes);
		medDao.insertMed(medrec);
		response.sendRedirect("MedRecServlet?action=list");
	}
	
	private void deleteMedRec(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		int rec_id = Integer.parseInt(request.getParameter("id"));
		medDao.deleteMedRec(rec_id);
		response.sendRedirect("MedRecServlet?action=list");
	}
	
	private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		List<Patient> patients = patDao.selectAllPatients();
        List<Doctor> doctors = docDao.selectAllDoctors();

        request.setAttribute("patients", patients);
        request.setAttribute("doctors", doctors);
		
		int rec_id = Integer.parseInt(request.getParameter("id"));
		MedRec existingRec = medDao.selectMedRec(rec_id);
		RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/medrec/medrec-form.jsp");
		request.setAttribute("medrec", existingRec);
		dispatcher.forward(request, response);
	}
	
	private void updateMedRec(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		int rec_id = Integer.parseInt(request.getParameter("rec_id"));
		int pat_id = Integer.parseInt(request.getParameter("pat_id"));
		int DoctorID = Integer.parseInt(request.getParameter("DoctorID"));
		String dateString = request.getParameter("dateOfRec");
		LocalDate dateOfRec = LocalDate.parse(dateString, formatter);
		String diag = request.getParameter("diag");
		String treatmentPlan = request.getParameter("treatmentPlan");
		String labTestResults = request.getParameter("labTestResults");
		String prescribedMeds = request.getParameter("prescribedMeds");
		String followdate = request.getParameter("followUp");
		LocalDate followUp = LocalDate.parse(followdate, formatter);
		String notes = request.getParameter("notes");
		
		MedRec med = new MedRec (rec_id, pat_id, DoctorID, dateOfRec, diag, treatmentPlan, labTestResults, prescribedMeds, followUp, notes);
		medDao.updateMedRec(med);
		response.sendRedirect("MedRecServlet?action=list");
	}
	
	private void searchMedRec(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		String idParam = request.getParameter("rec_id");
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

        List<MedRec> listMed;
        if (id != null) {
            listMed = medDao.searchMedRecId(id);
        } else {
            listMed = medDao.selectAllMedRec();
        }

        request.setAttribute("listMedRec", listMed);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/medrec/medrec-list.jsp");
        dispatcher.forward(request, response);
	}
	
	private void listMedRec(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		List<MedRec> listMed = medDao.selectAllMedRec();
        request.setAttribute("listMedRec", listMed);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/medrec/medrec-list.jsp");
        dispatcher.forward(request, response);
	}
}
