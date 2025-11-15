package net.hospital.model;

import java.time.LocalDate;

public class Patient {
    private int pat_id;
    private String firstname;
    private String lastname;
    private LocalDate dob;
    private String gender;
    private String address;
    private String phone;
    private String email;
    private String emer_cont_name;
    private String emer_cont_phone;
    private String ins_provider;
    private String ins_policy_number;
    private String med_history;
    private String curr_medications;

    // Constructors, getters, and setters

    public Patient(int pat_id, String firstname, String lastname, LocalDate dob, String gender, String address, String phone, String email, String emer_cont_name, String emer_cont_phone, String ins_provider, String ins_policy_number, String med_history, String curr_medications) {
        this.pat_id = pat_id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.dob = dob;
        this.gender = gender;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.emer_cont_name = emer_cont_name;
        this.emer_cont_phone = emer_cont_phone;
        this.ins_provider = ins_provider;
        this.ins_policy_number = ins_policy_number;
        this.med_history = med_history;
        this.curr_medications = curr_medications;
    }
    
    
    public Patient(String firstname, String lastname, LocalDate dob, String gender, String address, String phone, String email, String emer_cont_name, String emer_cont_phone, String ins_provider, String ins_policy_number, String med_history, String curr_medications) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.dob = dob;
        this.gender = gender;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.emer_cont_name = emer_cont_name;
        this.emer_cont_phone = emer_cont_phone;
        this.ins_provider = ins_provider;
        this.ins_policy_number = ins_policy_number;
        this.med_history = med_history;
        this.curr_medications = curr_medications;
    }

    

    public int getPat_id() {
		return pat_id;
	}



	public void setPat_id(int pat_id) {
		this.pat_id = pat_id;
	}



	public String getFirstname() {
		return firstname;
	}



	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}



	public String getLastname() {
		return lastname;
	}



	public void setLastname(String lastname) {
		this.lastname = lastname;
	}



	public LocalDate getDob() {
		return dob;
	}



	public void setDob(LocalDate dob) {
		this.dob = dob;
	}



	public String getGender() {
		return gender;
	}



	public void setGender(String gender) {
		this.gender = gender;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}



	public String getPhone() {
		return phone;
	}



	public void setPhone(String phone) {
		this.phone = phone;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getEmer_cont_name() {
		return emer_cont_name;
	}



	public void setEmer_cont_name(String emer_cont_name) {
		this.emer_cont_name = emer_cont_name;
	}



	public String getEmer_cont_phone() {
		return emer_cont_phone;
	}



	public void setEmer_cont_phone(String emer_cont_phone) {
		this.emer_cont_phone = emer_cont_phone;
	}



	public String getIns_provider() {
		return ins_provider;
	}



	public void setIns_provider(String ins_provider) {
		this.ins_provider = ins_provider;
	}



	public String getIns_policy_number() {
		return ins_policy_number;
	}



	public void setIns_policy_number(String ins_policy_number) {
		this.ins_policy_number = ins_policy_number;
	}



	public String getMed_history() {
		return med_history;
	}



	public void setMed_history(String med_history) {
		this.med_history = med_history;
	}



	public String getCurr_medications() {
		return curr_medications;
	}



	public void setCurr_medications(String curr_medications) {
		this.curr_medications = curr_medications;
	}
}

