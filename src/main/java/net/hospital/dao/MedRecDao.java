package net.hospital.dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


import net.hospital.model.MedRec;

public class MedRecDao {
	private String jdbcURL = "jdbc:mysql://localhost:3306/hospital?useSSL=false";
    private String jdbcUsername = "root";
    private String jdbcPassword = "V@run@123";
    
    private static final String INSERT_MEDICAL_RECORD_SQL = "INSERT INTO medicalrecord (pat_id, DoctorID, dateOfRec, diag, treatmentPlan, prescribedMeds, labTestResults, followUp, notes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?);";
    private static final String UPDATE_MEDICAL_RECORD_SQL = "UPDATE medicalrecord SET pat_id = ?, DoctorID = ?, dateOfRec = ?, diag = ?, treatmentPlan = ?, prescribedMeds = ?, labTestResults = ?, followUp = ?, notes = ? WHERE rec_id = ?;";
    private static final String SELECT_MEDICAL_RECORD_BY_ID = "SELECT * FROM medicalrecord WHERE rec_id = ?;";
    private static final String SELECT_ALL_MEDICAL_RECORDS = "SELECT * FROM medicalrecord;";
    private static final String DELETE_MEDICAL_RECORD_SQL = "DELETE FROM medicalrecord WHERE rec_id = ?;";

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

	public void insertMed(MedRec medrec) throws SQLException {
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(INSERT_MEDICAL_RECORD_SQL)){
			LocalDate dateOfRecString = medrec.getDateOfRec();
			Date sqlDate = Date.valueOf(dateOfRecString);
			
			LocalDate FollowString = medrec.getFollowUp();
			Date sqlFollow = Date.valueOf(FollowString);
			
			ps.setInt(1, medrec.getPat_id());
			ps.setInt(2, medrec.getDoctorID());
			ps.setDate(3, sqlDate);
			ps.setString(4, medrec.getDiag());
			ps.setString(5,  medrec.getTreatmentPlan());
			ps.setString(6, medrec.getPrescribedMeds());
			ps.setString(7, medrec.getLabTestResults());
			ps.setDate(8, sqlFollow);
			ps.setString(9,  medrec.getNotes());
			
			ps.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	public boolean deleteMedRec(int rec_id) throws SQLException {
		boolean rowDeleted;
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(DELETE_MEDICAL_RECORD_SQL)){
			ps.setInt(1, rec_id);
			rowDeleted = ps.executeUpdate() > 0;
		}
		return rowDeleted;
	}

	public MedRec selectMedRec(int id) throws SQLException {
		MedRec med = null;
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_MEDICAL_RECORD_BY_ID)){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int rec_id = rs.getInt("rec_id");
				int pat_id = rs.getInt("pat_id");
				int DoctorID = rs.getInt("DoctorID");
				Date sqlDate = rs.getDate("dateOfRec");
				LocalDate dateOfRec = sqlDate.toLocalDate();
				String diag = rs.getString("diag");
				String treatmentPlan = rs.getString("treatmentPlan");
				String prescribedMeds = rs.getString("prescribedMeds");
				String labTestResults = rs.getString("labTestResults");
				Date sqlFollow = rs.getDate("followUp");
				LocalDate followUp = sqlFollow.toLocalDate();
				String notes = rs.getString("notes");
				
				med = new MedRec(rec_id, pat_id, DoctorID, dateOfRec, diag, treatmentPlan, prescribedMeds, labTestResults, followUp, notes);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return med;
	}

	public boolean updateMedRec(MedRec med) throws SQLException {
		boolean rowUpdated; 
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(UPDATE_MEDICAL_RECORD_SQL)){
			LocalDate dateOfRecString = med.getDateOfRec();
			Date sqlDate = Date.valueOf(dateOfRecString);
			
			LocalDate followString = med.getFollowUp();
			Date followSql = Date.valueOf(followString);
			
			ps.setInt(1,  med.getPat_id());
			ps.setInt(2,  med.getDoctorID());
			ps.setDate(3, sqlDate);
			ps.setString(4, med.getDiag());
			ps.setString(5, med.getTreatmentPlan());
			ps.setString(6, med.getPrescribedMeds());
			ps.setString(7, med.getLabTestResults());
			ps.setDate(8, followSql);
			ps.setString(9, med.getNotes());
			ps.setInt(10, med.getRec_id());
			
			rowUpdated = ps.executeUpdate() > 0;
		}
		
		return rowUpdated;
	}

	public List<MedRec> searchMedRecId(Integer id) throws SQLException {
		List<MedRec> medrec = new ArrayList<>();
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_MEDICAL_RECORD_BY_ID)){
			ps.setInt(1, id);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				int rec_id = rs.getInt("rec_id");
				int pat_id = rs.getInt("pat_id");
				int DoctorID = rs.getInt("DoctorID");
				Date sqlDate = rs.getDate("dateOfRec");
				LocalDate dateOfRec = sqlDate.toLocalDate();
				String diag = rs.getString("diag");
				String treatmentPlan = rs.getString("treatmentPlan");
				String prescribedMeds = rs.getString("prescribedMeds");
				String labTestResults = rs.getString("labTestResults");
				Date sqlFollow = rs.getDate("followUp");
				LocalDate followUp = sqlFollow.toLocalDate();
				String notes = rs.getString("notes");
				
				medrec.add(new MedRec(rec_id, pat_id, DoctorID, dateOfRec, diag, treatmentPlan, prescribedMeds, labTestResults, followUp, notes));
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return medrec;
	}

	public List<MedRec> selectAllMedRec() throws SQLException {
		List<MedRec> medrec = new ArrayList<>();
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_ALL_MEDICAL_RECORDS)){
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int rec_id = rs.getInt("rec_id");
				int pat_id = rs.getInt("pat_id");
				int DoctorID = rs.getInt("DoctorID");
				Date sqlDate = rs.getDate("dateOfRec");
				LocalDate dateOfRec = sqlDate.toLocalDate();
				String diag = rs.getString("diag");
				String treatmentPlan = rs.getString("treatmentPlan");
				String prescribedMeds = rs.getString("prescribedMeds");
				String labTestResults = rs.getString("labTestResults");
				Date sqlFollow = rs.getDate("followUp");
				LocalDate followUp = sqlFollow.toLocalDate();
				String notes = rs.getString("notes");
				
				medrec.add(new MedRec(rec_id, pat_id, DoctorID, dateOfRec, diag, treatmentPlan, prescribedMeds, labTestResults, followUp, notes));
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return medrec;
	}
    
    
}
