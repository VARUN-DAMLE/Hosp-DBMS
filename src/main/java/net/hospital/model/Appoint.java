package net.hospital.model;

import java.time.LocalDate;


public class Appoint {
	private int app_id;
	private int pat_id;
	private int DoctorID;
	private LocalDate dateOfApp;
	private String timeOfApp;
	private String reason;
	private String status;
	private String notes;
	
	public Appoint(int app_id, int pat_id, int doctorID, LocalDate dateOfApp, String timeOfApp, String reason,
			String status, String notes) {
		super();
		this.app_id = app_id;
		this.pat_id = pat_id;
		DoctorID = doctorID;
		this.dateOfApp = dateOfApp;
		this.timeOfApp = timeOfApp;
		this.reason = reason;
		this.status = status;
		this.notes = notes;
	}

	public Appoint(int pat_id, int doctorID, LocalDate dateOfApp, String timeOfApp, String reason, String status,
			String notes) {
		super();
		this.pat_id = pat_id;
		DoctorID = doctorID;
		this.dateOfApp = dateOfApp;
		this.timeOfApp = timeOfApp;
		this.reason = reason;
		this.status = status;
		this.notes = notes;
	}

	public int getApp_id() {
		return app_id;
	}

	public void setApp_id(int app_id) {
		this.app_id = app_id;
	}

	public int getPat_id() {
		return pat_id;
	}

	public void setPat_id(int pat_id) {
		this.pat_id = pat_id;
	}

	public int getDoctorID() {
		return DoctorID;
	}

	public void setDoctorID(int doctorID) {
		DoctorID = doctorID;
	}

	public LocalDate getDateOfApp() {
		return dateOfApp;
	}

	public void setDateOfApp(LocalDate dateOfApp) {
		this.dateOfApp = dateOfApp;
	}

	public String getTimeOfApp() {
		return timeOfApp;
	}

	public void setTimeOfApp(String timeOfApp) {
		this.timeOfApp = timeOfApp;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}
	
	
	
}
