package net.hospital.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import net.hospital.model.Staff;

public class StaffDao {
	private String URL = "jdbc:mysql://localhost:3306/hospital?useSSL=false";
	private String username = "root";
	private String pass = "V@run@123";
	
	private static final String INSERT_STAFF_SQL = "INSERT INTO staff (firstname, lastname, role, department, phone, email, employment_date, salary, shift_timing) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?);";
	private static final String UPDATE_STAFF_SQL = "UPDATE staff SET firstname = ?, lastname = ?, role = ?, department = ?, phone = ?, email = ?, employment_date = ?, salary = ?, shift_timing = ? WHERE staff_id = ?;";
	private static final String SELECT_STAFF_BY_ID = "SELECT * FROM staff WHERE staff_id = ?;";
	private static final String SELECT_ALL_STAFF = "SELECT * FROM staff;";
	private static final String DELETE_STAFF_SQL = "DELETE FROM staff WHERE staff_id = ?;";
	
	private Connection getConnection() {
		 Connection connection = null;
	        try {
	            Class.forName("com.mysql.jdbc.Driver");
	            connection = DriverManager.getConnection(URL, username, pass);
	        } catch (SQLException e) {
	            e.printStackTrace();
	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	        return connection;
	}
	
	public void insertStaff(Staff staff) throws SQLException {
		try(Connection connection = getConnection();
				PreparedStatement ps  = connection.prepareStatement(INSERT_STAFF_SQL)){
			LocalDate date = staff.getEmployment_date();
			Date sqlDate = Date.valueOf(date);
			
			ps.setString(1, staff.getFirstname());
			ps.setString(2, staff.getLastname());
			ps.setString(3, staff.getRole());
			ps.setString(4,  staff.getDepartment());
			ps.setString(5, staff.getPhone());
			ps.setString(6,  staff.getEmail());
			ps.setDate(7, sqlDate);
			ps.setInt(8,  staff.getSalary());
			ps.setString(9, staff.getShift_timing());
			
			ps.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	public boolean deleteStaff(int id) throws SQLException {
		boolean rowDeleted = false;
		try(Connection connection = getConnection();
				PreparedStatement ps  = connection.prepareStatement(DELETE_STAFF_SQL)){
			ps.setInt(1,  id);
			rowDeleted = ps.executeUpdate()>0;
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rowDeleted;
	}

	public Staff selectStaffByID(int id) throws SQLException {
		Staff staff = null;

		try(Connection connection = getConnection();
				PreparedStatement ps  = connection.prepareStatement(SELECT_STAFF_BY_ID)){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int staff_id = rs.getInt("staff_id");
				String firstname = rs.getString("firstname");
				String lastname = rs.getString("lastname");
				String role = rs.getString("role");
				String department = rs.getString("department");
				String phone = rs.getString("phone");
				String email = rs.getString("email");
				Date dateStr = rs.getDate("employment_date");
				LocalDate employment_date = dateStr.toLocalDate();
				int salary = rs.getInt("salary");
				String shift_timing = rs.getString("shift_timing");
				
				staff = new Staff(staff_id, firstname, lastname, role, department, phone,email, employment_date, salary, shift_timing);
				
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return staff;
	}

	public boolean UpdateStaff(Staff staff) throws SQLException {
		boolean rowUpdated = false;
		
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(UPDATE_STAFF_SQL)){
			LocalDate date = staff.getEmployment_date();
			Date sqlDate = Date.valueOf(date);
			
			ps.setString(1, staff.getFirstname());
			ps.setString(2, staff.getLastname());
			ps.setString(3, staff.getRole());
			ps.setString(4,  staff.getDepartment());
			ps.setString(5, staff.getPhone());
			ps.setString(6,  staff.getEmail());
			ps.setDate(7, sqlDate);
			ps.setInt(8,  staff.getSalary());
			ps.setString(9, staff.getShift_timing());
			ps.setInt(10, staff.getStaff_id());
			
			rowUpdated = ps.executeUpdate()>0;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rowUpdated;
	}

	public List<Staff> searchStaffByID(Integer id) throws SQLException {
		List<Staff> staff = new ArrayList<>();
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_STAFF_BY_ID)){
			ps.setInt(1,  id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int staff_id = rs.getInt("staff_id");
				String firstname = rs.getString("firstname");
				String lastname = rs.getString("lastname");
				String role = rs.getString("role");
				String department = rs.getString("department");
				String phone = rs.getString("phone");
				String email = rs.getString("email");
				Date dateStr = rs.getDate("employment_date");
				LocalDate employment_date = dateStr.toLocalDate();
				int salary = rs.getInt("salary");
				String shift_timing = rs.getString("shift_timing");
				
				staff.add(new Staff(staff_id, firstname, lastname, role, department, phone,email, employment_date, salary, shift_timing));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return staff;
	}

	public List<Staff> selectAllStaff() {
		List<Staff> staff = new ArrayList<>();
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_ALL_STAFF)){
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int staff_id = rs.getInt("staff_id");
				String firstname = rs.getString("firstname");
				String lastname = rs.getString("lastname");
				String role = rs.getString("role");
				String department = rs.getString("department");
				String phone = rs.getString("phone");
				String email = rs.getString("email");
				Date dateStr = rs.getDate("employment_date");
				LocalDate employment_date = dateStr.toLocalDate();
				int salary = rs.getInt("salary");
				String shift_timing = rs.getString("shift_timing");
				
				staff.add(new Staff(staff_id, firstname, lastname, role, department, phone,email, employment_date, salary, shift_timing));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return staff;
	}

}
