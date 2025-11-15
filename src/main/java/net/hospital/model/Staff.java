package net.hospital.model;

import java.time.LocalDate;

public class Staff {
	private int staff_id;
	private String firstname;
	private String lastname;
	private String role;
	private String department;
	private String phone;
	private String email;
	private LocalDate employment_date;
	private int salary;
	private String shift_timing;
	
	public Staff(int staff_id, String firstname, String lastname, String role, String department, String phone,
			String email, LocalDate employment_date, int salary, String shift_timing) {
		super();
		this.staff_id = staff_id;
		this.firstname = firstname;
		this.lastname = lastname;
		this.role = role;
		this.department = department;
		this.phone = phone;
		this.email = email;
		this.employment_date = employment_date;
		this.salary = salary;
		this.shift_timing = shift_timing;
	}

	public Staff(String firstname, String lastname, String role, String department, String phone, String email,
			LocalDate employment_date, int salary, String shift_timing) {
		super();
		this.firstname = firstname;
		this.lastname = lastname;
		this.role = role;
		this.department = department;
		this.phone = phone;
		this.email = email;
		this.employment_date = employment_date;
		this.salary = salary;
		this.shift_timing = shift_timing;
	}

	public int getStaff_id() {
		return staff_id;
	}

	public void setStaff_id(int staff_id) {
		this.staff_id = staff_id;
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

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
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

	public LocalDate getEmployment_date() {
		return employment_date;
	}

	public void setEmployment_date(LocalDate employment_date) {
		this.employment_date = employment_date;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public String getShift_timing() {
		return shift_timing;
	}

	public void setShift_timing(String shift_timing) {
		this.shift_timing = shift_timing;
	}
	
	
}
