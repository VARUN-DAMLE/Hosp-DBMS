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

import net.hospital.dao.PatientDao;
import net.hospital.dao.RoomDao;
import net.hospital.model.Patient;
import net.hospital.model.Room;
import net.hospital.model.Staff;

@WebServlet("/RoomServlet/*")
public class RoomServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    RoomDao roomDao;
    PatientDao patDao;
    
    public RoomServlet() {
    	this.roomDao = new RoomDao();
    	this.patDao = new PatientDao();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	this.doGet(request, response);
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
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
	                insertRoom(request, response);
	                break;
	            case "delete":
	                deleteRoom(request, response);
	                break;
	            case "edit":
	                showEditForm(request, response);
	                break;
	            case "update":
	                updateRoom(request, response);
	                break;
	            case "search":
	                searchRoom(request, response);
	                break;
	            case "list":
	            default:
	                listRoom(request, response);
	                break;
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }

	private void listRoom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Room> listRoom = roomDao.selectAllRoom();
        request.setAttribute("listRoom", listRoom);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/room/room-list.jsp");
        dispatcher.forward(request, response);
	}

	private void searchRoom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		String idParam = request.getParameter("id");
		Integer id = null;
		
		if (idParam != null && !idParam.isEmpty()) {
            try {
                id = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid ID format");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/room/room-list.jsp");
                dispatcher.forward(request, response);
                return;
            }
        }
		
		List<Room> listRoom;
        if (id != null) {
            listRoom = roomDao.searchRoomfByID(id);
        } else {
            listRoom = roomDao.selectAllRoom();
        }

        request.setAttribute("listRoom", listRoom);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/staff/staff-list.jsp");
        dispatcher.forward(request, response);
	}

	private void updateRoom(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		int room_id = Integer.parseInt(request.getParameter("room_id"));
		String type = request.getParameter("type");
		String department = request.getParameter("department");
		String status = request.getParameter("status");
		int pat_id = Integer.parseInt(request.getParameter("pat_id"));
		String cleaning = request.getParameter("cleaning");
		
		Room room = new Room(room_id, type, department, status, pat_id, cleaning);
		roomDao.UpdateRoom(room);
		response.sendRedirect("RoomServlet?action=list");

	}

	private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		List<Patient> patients = patDao.selectAllPatients();
		request.setAttribute("patients", patients);
		
		int id = Integer.parseInt(request.getParameter("id"));
		Room existingRoom = roomDao.selectRoomById(id);
		
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/room/room-form.jsp");
		request.setAttribute("room", existingRoom);
		dispatcher.forward(request, response);
	}

	private void deleteRoom(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
		int id = Integer.parseInt(request.getParameter("id"));
		roomDao.deleteRoom(id);
		response.sendRedirect("RoomServlet?action=list");

	}

	private void insertRoom(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
		String type = request.getParameter("type");
		String department = request.getParameter("department");
		String status = request.getParameter("status");
		int pat_id = Integer.parseInt(request.getParameter("pat_id"));
		String cleaning = request.getParameter("cleaning");
		
		Room room = new Room(type, department, status, pat_id, cleaning);
		
		roomDao.insertRoom(room);
		response.sendRedirect("RoomServlet?action=list");
	}

	private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		List<Patient> patients = patDao.selectAllPatients();
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/room/room-form.jsp");
		request.setAttribute("patients", patients);
		dispatcher.forward(request, response);
	}
}
