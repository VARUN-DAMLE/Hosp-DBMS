package net.hospital.model;

import java.time.LocalDate;

public class MedRec {
	private int rec_id;
	private int pat_id;
	private int DoctorID;
	private LocalDate dateOfRec;
	private String diag;
	private String treatmentPlan;
	private String prescribedMeds;
	private String labTestResults;
	private LocalDate followUp;
	private String notes;
	
	public MedRec(int rec_id, int pat_id, int doctorID, LocalDate dateOfRec, String diag, String treatmentPlan,
			String prescribedMeds, String labTestResults, LocalDate followUp, String notes) {
		super();
		this.rec_id = rec_id;
		this.pat_id = pat_id;
		this.DoctorID = doctorID;
		this.dateOfRec = dateOfRec;
		this.diag = diag;
		this.treatmentPlan = treatmentPlan;
		this.prescribedMeds = prescribedMeds;
		this.labTestResults = labTestResults;
		this.followUp = followUp;
		this.notes = notes;
	}

	public MedRec(int pat_id, int doctorID, LocalDate dateOfRec, String diag, String treatmentPlan,
			String prescribedMeds, String labTestResults, LocalDate followUp, String notes) {
		super();
		this.pat_id = pat_id;
		this.DoctorID = doctorID;
		this.dateOfRec = dateOfRec;
		this.diag = diag;
		this.treatmentPlan = treatmentPlan;
		this.prescribedMeds = prescribedMeds;
		this.labTestResults = labTestResults;
		this.followUp = followUp;
		this.notes = notes;
	}

	public int getRec_id() {
		return rec_id;
	}

	public void setRec_id(int rec_id) {
		this.rec_id = rec_id;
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

	public LocalDate getDateOfRec() {
		return dateOfRec;
	}

	public void setDateOfRec(LocalDate dateOfRec) {
		this.dateOfRec = dateOfRec;
	}

	public String getDiag() {
		return diag;
	}

	public void setDiag(String diag) {
		this.diag = diag;
	}

	public String getTreatmentPlan() {
		return treatmentPlan;
	}

	public void setTreatmentPlan(String treatmentPlan) {
		this.treatmentPlan = treatmentPlan;
	}

	public String getPrescribedMeds() {
		return prescribedMeds;
	}

	public void setPrescribedMeds(String prescribedMeds) {
		this.prescribedMeds = prescribedMeds;
	}

	public String getLabTestResults() {
		return labTestResults;
	}

	public void setLabTestResults(String labTestResults) {
		this.labTestResults = labTestResults;
	}

	public LocalDate getFollowUp() {
		return followUp;
	}

	public void setFollowUp(LocalDate followUp) {
		this.followUp = followUp;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}
	
	
}
