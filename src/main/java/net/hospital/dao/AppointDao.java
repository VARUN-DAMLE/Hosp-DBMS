package net.hospital.dao;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import net.hospital.model.Appoint;

public class AppointDao {
    private String jdbcURL = "jdbc:mysql://localhost:3306/hospital?useSSL=false";
    private String jdbcUsername = "root";
    private String jdbcPassword = "V@run@123";

    private static final String INSERT_APPOINTMENT_SQL = "INSERT INTO appointment (pat_id, DoctorID, dateOfApp, timeOfApp, reason, status, notes) VALUES (?, ?, ?, ?, ?, ?, ?);";
    private static final String UPDATE_APPOINTMENT_SQL = "UPDATE appointment SET pat_id = ?, DoctorID = ?, dateOfApp = ?, timeOfApp = ?, reason = ?, status = ?, notes = ? WHERE app_id = ?;";
    private static final String SELECT_APPOINTMENT_BY_ID = "SELECT * FROM appointment WHERE app_id = ?;";
    private static final String SELECT_ALL_APPOINTMENT = "SELECT * FROM appointment;";
    private static final String DELETE_APPOINTMENT_SQL = "DELETE FROM appointment WHERE app_id = ?;";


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

    public void insertAppointment(Appoint app) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_APPOINTMENT_SQL)) {
        	LocalDate DateOfApp = app.getDateOfApp();
            Date sqlDate = Date.valueOf(DateOfApp);
            
            preparedStatement.setInt(1, app.getPat_id());
            preparedStatement.setInt(2, app.getDoctorID());
            preparedStatement.setDate(3, sqlDate);
            preparedStatement.setString(4, app.getTimeOfApp());
            preparedStatement.setString(5, app.getReason());
            preparedStatement.setString(6, app.getStatus());
            preparedStatement.setString(7, app.getNotes());
            
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean updateAppointment(Appoint app) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_APPOINTMENT_SQL)) {
        	LocalDate DateOfApp = app.getDateOfApp();
            Date sqlDate = Date.valueOf(DateOfApp);
            
        	preparedStatement.setInt(1, app.getPat_id());
            preparedStatement.setInt(2, app.getDoctorID());
            preparedStatement.setDate(3, sqlDate);
            preparedStatement.setString(4, app.getTimeOfApp());
            preparedStatement.setString(5, app.getReason());
            preparedStatement.setString(6, app.getStatus());
            preparedStatement.setString(7, app.getNotes());
            preparedStatement.setInt(8,  app.getApp_id());
            rowUpdated = preparedStatement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    public Appoint selectAppointment(int id) throws SQLException {
        Appoint app = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_APPOINTMENT_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            	int app_id = rs.getInt("app_id");
            	int pat_id= rs.getInt("pat_id");
                int DoctorID = rs.getInt("DoctorID");
                Date sqlDate = rs.getDate("dateOfApp");
                // Convert java.sql.Date to java.time.LocalDate
                LocalDate dateOfApp = sqlDate.toLocalDate();
                String timeOfApp = rs.getString("timeOfApp");
                String reason = rs.getString("reason");
                String status = rs.getString("status");
                String notes = rs.getString("notes");

                app = new Appoint(app_id, pat_id, DoctorID, dateOfApp, timeOfApp, reason, status, notes);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return app;
    }

    public List<Appoint> selectAllAppointments() throws SQLException {
        List<Appoint> appoints = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_APPOINTMENT)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            	int app_id = rs.getInt("app_id");
            	int pat_id= rs.getInt("pat_id");
                int DoctorID = rs.getInt("DoctorID");
                Date sqlDate = rs.getDate("dateOfApp");
                // Convert java.sql.Date to java.time.LocalDate
                LocalDate dateOfApp = sqlDate.toLocalDate();
                String timeOfApp = rs.getString("timeOfApp");
                String reason = rs.getString("reason");
                String status = rs.getString("status");
                String notes = rs.getString("notes");
                
                appoints.add(new Appoint(app_id, pat_id, DoctorID, dateOfApp, timeOfApp, reason, status, notes));

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appoints;
    }

    public boolean deleteAppointment(int id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_APPOINTMENT_SQL)) {
            ps.setInt(1, id);
            rowDeleted = ps.executeUpdate() > 0;
        }
        return rowDeleted;
    }

    public List<Appoint> searchAppointmentById(int id) throws SQLException {
        List<Appoint> appoints = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_APPOINTMENT_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            	int app_id = rs.getInt("app_id");
            	int pat_id= rs.getInt("pat_id");
                int DoctorID = rs.getInt("DoctorID");
                Date sqlDate = rs.getDate("dateOfApp");
                // Convert java.sql.Date to java.time.LocalDate
                LocalDate dateOfApp = sqlDate.toLocalDate();
                String timeOfApp = rs.getString("timeOfApp");
                String reason = rs.getString("reason");
                String status = rs.getString("status");
                String notes = rs.getString("notes");

                appoints.add(new Appoint(app_id, pat_id, DoctorID, dateOfApp, timeOfApp, reason, status, notes));            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appoints;
    }
}
