package net.hospital.dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


import net.hospital.model.Patient;

public class PatientDao {
    private String jdbcURL = "jdbc:mysql://localhost:3306/hospital?useSSL=false";
    private String jdbcUsername = "root";
    private String jdbcPassword = "V@run@123";

    private static final String INSERT_USER_SQL = "INSERT INTO patient (firstname, lastname, dob, gender, address, phone, email, emer_cont_name, emer_cont_phone, ins_provider, ins_policy_number, med_history, curr_medications) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);"; 
    private static final String UPDATE_USERS_SQL = "update patient set firstname = ?, lastname = ?, dob = ?, gender = ?, address = ?, phone = ?, email = ?, emer_cont_name = ?, emer_cont_phone = ?, ins_provider = ?, ins_policy_number = ?, med_history = ?, curr_medications  = ? where pat_id = ? ;";
    private static final String SELECT_USER_BY_ID = "select * from patient where pat_id = ?;";
    private static final String SELECT_ALL_USER = "select * from patient;";
    private static final String DELETE_USERS_SQL = "delete from patient where pat_id = ?;";
    
    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public void insertPatient(Patient pat) throws SQLException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USER_SQL)) {
        	LocalDate dob = pat.getDob();
            Date sqlDate = Date.valueOf(dob);
                     
            preparedStatement.setString(1, pat.getFirstname());
            preparedStatement.setString(2, pat.getLastname());
            preparedStatement.setDate(3, sqlDate);
            preparedStatement.setString(4, pat.getGender());
            preparedStatement.setString(5, pat.getAddress());
            preparedStatement.setString(6, pat.getPhone());
            preparedStatement.setString(7, pat.getEmail());
            preparedStatement.setString(8, pat.getEmer_cont_name());
            preparedStatement.setString(9, pat.getEmer_cont_phone());
            preparedStatement.setString(10, pat.getIns_provider());
            preparedStatement.setString(11, pat.getIns_policy_number());
            preparedStatement.setString(12, pat.getMed_history());
            preparedStatement.setString(13, pat.getCurr_medications());
                        
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean updatePatient(Patient pat) throws SQLException {
        boolean rowUpdated ;
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_USERS_SQL)) {
        	LocalDate dob = pat.getDob();
            Date sqlDate = Date.valueOf(dob);
            
            preparedStatement.setString(1, pat.getFirstname());
            preparedStatement.setString(2, pat.getLastname());
            preparedStatement.setDate(3, sqlDate);
            preparedStatement.setString(4, pat.getGender());
            preparedStatement.setString(5, pat.getAddress());
            preparedStatement.setString(6, pat.getPhone());
            preparedStatement.setString(7, pat.getEmail());
            preparedStatement.setString(8, pat.getEmer_cont_name());
            preparedStatement.setString(9, pat.getEmer_cont_phone());
            preparedStatement.setString(10, pat.getIns_provider());
            preparedStatement.setString(11, pat.getIns_policy_number());
            preparedStatement.setString(12, pat.getMed_history());
            preparedStatement.setString(13, pat.getCurr_medications());
            preparedStatement.setInt(14, pat.getPat_id());
            rowUpdated = preparedStatement.executeUpdate() > 0;
            
        }
        return rowUpdated;
    }

    public Patient selectPatient(int ID) throws SQLException {
        Patient pat= null;
        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(SELECT_USER_BY_ID)) {
            ps.setInt(1, ID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            	int pat_id = rs.getInt("pat_id");
            	String firstname= rs.getString("firstname");
            	String lastname = rs.getString("lastname");
            	Date sqlDate = rs.getDate("dob");
                LocalDate dob = sqlDate.toLocalDate();
            	String gender = rs.getString("gender");
            	String address = rs.getString("address");
            	String phone = rs.getString("phone");
            	String email = rs.getString("email");
            	String emer_cont_name = rs.getString("emer_cont_name");
            	String emer_cont_phone = rs.getString("emer_cont_phone");
            	String ins_provider = rs.getString("ins_provider");
            	String ins_policy_number = rs.getString("ins_policy_number");
            	String med_history= rs.getString("med_history");
            	String curr_medications = rs.getString("curr_medications");
            	
                pat = new Patient(pat_id, firstname, lastname, dob, gender, address, phone, email, emer_cont_name, emer_cont_phone, ins_provider, ins_policy_number, med_history, curr_medications);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pat;
    }

    public List<Patient> selectAllPatients() throws SQLException {
        List<Patient> pat = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(SELECT_ALL_USER)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            	int pat_id = rs.getInt("pat_id");
            	String firstname= rs.getString("firstname");
            	String lastname = rs.getString("lastname");
            	Date sqlDate = rs.getDate("dob");
                LocalDate dob = sqlDate.toLocalDate();
            	String gender = rs.getString("gender");
            	String address = rs.getString("address");
            	String phone = rs.getString("phone");
            	String email = rs.getString("email");
            	String emer_cont_name = rs.getString("emer_cont_name");
            	String emer_cont_phone = rs.getString("emer_cont_phone");
            	String ins_provider = rs.getString("ins_provider");
            	String ins_policy_number = rs.getString("ins_policy_number");
            	String med_history= rs.getString("med_history");
            	String curr_medications = rs.getString("curr_medications");
            	
                pat.add(new Patient(pat_id, firstname, lastname, dob, gender, address, phone, email, emer_cont_name, emer_cont_phone, ins_provider, ins_policy_number, med_history, curr_medications));
            }}
         catch (SQLException e) {
            e.printStackTrace();
        }
        return pat;
    }

    public boolean deletePatient(int id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(DELETE_USERS_SQL)) {
            ps.setInt(1, id);
            rowDeleted = ps.executeUpdate() > 0;
        }
        return rowDeleted;
    }
    
    public List<Patient> searchPatientId(int ID) throws SQLException {
    	List<Patient> pat = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(SELECT_USER_BY_ID)) {
                ps.setInt(1, ID);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            	int pat_id = rs.getInt("pat_id");
            	String firstname= rs.getString("firstname");
            	String lastname = rs.getString("lastname");
            	Date sqlDate = rs.getDate("dob");
                LocalDate dob = sqlDate.toLocalDate();
            	String gender = rs.getString("gender");
            	String address = rs.getString("address");
            	String phone = rs.getString("phone");
            	String email = rs.getString("email");
            	String emer_cont_name = rs.getString("emer_cont_name");
            	String emer_cont_phone = rs.getString("emer_cont_phone");
            	String ins_provider = rs.getString("ins_provider");
            	String ins_policy_number = rs.getString("ins_policy_number");
            	String med_history= rs.getString("med_history");
            	String curr_medications = rs.getString("curr_medications");
            	
                pat.add(new Patient(pat_id, firstname, lastname, dob, gender, address, phone, email, emer_cont_name, emer_cont_phone, ins_provider, ins_policy_number, med_history, curr_medications));
			}
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pat;
    }
    
    
}
