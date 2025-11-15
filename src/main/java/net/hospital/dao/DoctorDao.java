package net.hospital.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import net.hospital.model.Doctor;

public class DoctorDao {
    private String jdbcURL = "jdbc:mysql://localhost:3306/hospital?useSSL=false";
    private String jdbcUsername = "root";
    private String jdbcPassword = "V@run@123";

    private static final String INSERT_DOCTOR_SQL = "INSERT INTO doctor (FirstName, LastName, Specialty, Department, PhoneNumber, Email, OfficeAddress, LicenseNumber, YearsOfExperience, Education, Certifications, WorkingHours) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
    private static final String UPDATE_DOCTOR_SQL = "UPDATE doctor SET FirstName = ?, LastName = ?, Specialty = ?, Department = ?, PhoneNumber = ?, Email = ?, OfficeAddress = ?, LicenseNumber = ?, YearsOfExperience = ?, Education = ?, Certifications = ?, WorkingHours = ? WHERE DoctorID = ?;";
    private static final String SELECT_DOCTOR_BY_ID = "SELECT * FROM doctor WHERE DoctorID = ?;";
    private static final String SELECT_ALL_DOCTOR = "SELECT * FROM doctor;";
    private static final String DELETE_DOCTOR_SQL = "DELETE FROM doctor WHERE DoctorID = ?;";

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

    public void insertDoctor(Doctor doc) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_DOCTOR_SQL)) {
            
            preparedStatement.setString(1, doc.getFirstName());
            preparedStatement.setString(2, doc.getLastName());
            preparedStatement.setString(3, doc.getSpecialty());
            preparedStatement.setString(4, doc.getDepartment());
            preparedStatement.setString(5, doc.getPhoneNumber());
            preparedStatement.setString(6, doc.getEmail());
            preparedStatement.setString(7, doc.getOfficeAddress());
            preparedStatement.setString(8, doc.getLicenseNumber());
            preparedStatement.setInt(9, doc.getYearsOfExperience());
            preparedStatement.setString(10, doc.getEducation());
            preparedStatement.setString(11, doc.getCertifications());
            preparedStatement.setString(12, doc.getWorkingHours());
            
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean updateDoctor(Doctor doc) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_DOCTOR_SQL)) {
            
            preparedStatement.setString(1, doc.getFirstName());
            preparedStatement.setString(2, doc.getLastName());
            preparedStatement.setString(3, doc.getSpecialty());
            preparedStatement.setString(4, doc.getDepartment());
            preparedStatement.setString(5, doc.getPhoneNumber());
            preparedStatement.setString(6, doc.getEmail());
            preparedStatement.setString(7, doc.getOfficeAddress());
            preparedStatement.setString(8, doc.getLicenseNumber());
            preparedStatement.setInt(9, doc.getYearsOfExperience());
            preparedStatement.setString(10, doc.getEducation());
            preparedStatement.setString(11, doc.getCertifications());
            preparedStatement.setString(12, doc.getWorkingHours());
            preparedStatement.setInt(13, doc.getDoctorID());
            rowUpdated = preparedStatement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    public Doctor selectDoctor(int id) throws SQLException {
        Doctor doc = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_DOCTOR_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int doctorID = rs.getInt("DoctorID");
                String firstName = rs.getString("FirstName");
                String lastName = rs.getString("LastName");
                String specialty = rs.getString("Specialty");
                String department = rs.getString("Department");
                String phoneNumber = rs.getString("PhoneNumber");
                String email = rs.getString("Email");
                String officeAddress = rs.getString("OfficeAddress");
                String licenseNumber = rs.getString("LicenseNumber");
                int yearsOfExperience = rs.getInt("YearsOfExperience");
                String education = rs.getString("Education");
                String certifications = rs.getString("Certifications");
                String workingHours = rs.getString("WorkingHours");

                doc = new Doctor(doctorID, firstName, lastName, specialty, department, phoneNumber, email, officeAddress, licenseNumber, yearsOfExperience, education, certifications, workingHours);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doc;
    }

    public List<Doctor> selectAllDoctors() throws SQLException {
        List<Doctor> doctors = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_DOCTOR)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int doctorID = rs.getInt("DoctorID");
                String firstName = rs.getString("FirstName");
                String lastName = rs.getString("LastName");
                String specialty = rs.getString("Specialty");
                String department = rs.getString("Department");
                String phoneNumber = rs.getString("PhoneNumber");
                String email = rs.getString("Email");
                String officeAddress = rs.getString("OfficeAddress");
                String licenseNumber = rs.getString("LicenseNumber");
                int yearsOfExperience = rs.getInt("YearsOfExperience");
                String education = rs.getString("Education");
                String certifications = rs.getString("Certifications");
                String workingHours = rs.getString("WorkingHours");

                doctors.add(new Doctor(doctorID, firstName, lastName, specialty, department, phoneNumber, email, officeAddress, licenseNumber, yearsOfExperience, education, certifications, workingHours));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doctors;
    }

    public boolean deleteDoctor(int id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_DOCTOR_SQL)) {
            ps.setInt(1, id);
            rowDeleted = ps.executeUpdate() > 0;
        }
        return rowDeleted;
    }

    public List<Doctor> searchDoctorById(int id) throws SQLException {
        List<Doctor> doctors = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_DOCTOR_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int doctorID = rs.getInt("DoctorID");
                String firstName = rs.getString("FirstName");
                String lastName = rs.getString("LastName");
                String specialty = rs.getString("Specialty");
                String department = rs.getString("Department");
                String phoneNumber = rs.getString("PhoneNumber");
                String email = rs.getString("Email");
                String officeAddress = rs.getString("OfficeAddress");
                String licenseNumber = rs.getString("LicenseNumber");
                int yearsOfExperience = rs.getInt("YearsOfExperience");
                String education = rs.getString("Education");
                String certifications = rs.getString("Certifications");
                String workingHours = rs.getString("WorkingHours");

                doctors.add(new Doctor(doctorID, firstName, lastName, specialty, department, phoneNumber, email, officeAddress, licenseNumber, yearsOfExperience, education, certifications, workingHours));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doctors;
    }
}
