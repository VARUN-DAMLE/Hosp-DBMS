package net.hospital.model;

public class Doctor {
	private int DoctorID;
    private String FirstName;
    private String LastName;
    private String Specialty;
    private String Department;
    private String PhoneNumber;
    private String Email;
    private String OfficeAddress;
    private String LicenseNumber;
    private int YearsOfExperience;
    private String Education;
    private String Certifications;
    private String WorkingHours;
	
    public Doctor(int DoctorID, String firstName, String lastName, String specialty, String department,
			String phoneNumber, String email, String officeAddress, String licenseNumber, int yearsOfExperience,
			String education, String certifications, String workingHours) {
		super();
		this.DoctorID = DoctorID;
		FirstName = firstName;
		LastName = lastName;
		Specialty = specialty;
		Department = department;
		PhoneNumber = phoneNumber;
		Email = email;
		OfficeAddress = officeAddress;
		LicenseNumber = licenseNumber;
		YearsOfExperience = yearsOfExperience;
		Education = education;
		Certifications = certifications;
		WorkingHours = workingHours;
	}

	public Doctor(String firstName, String lastName, String specialty, String department, String phoneNumber,
			String email, String officeAddress, String licenseNumber, int yearsOfExperience, String education,
			String certifications, String workingHours) {
		super();
		FirstName = firstName;
		LastName = lastName;
		Specialty = specialty;
		Department = department;
		PhoneNumber = phoneNumber;
		Email = email;
		OfficeAddress = officeAddress;
		LicenseNumber = licenseNumber;
		YearsOfExperience = yearsOfExperience;
		Education = education;
		Certifications = certifications;
		WorkingHours = workingHours;
	}

	public int getDoctorID() {
		return DoctorID;
	}

	public void setDoctorID(int DoctorID) {
		this.DoctorID = DoctorID;
	}

	public String getFirstName() {
		return FirstName;
	}

	public void setFirstName(String firstName) {
		FirstName = firstName;
	}

	public String getLastName() {
		return LastName;
	}

	public void setLastName(String lastName) {
		LastName = lastName;
	}

	public String getSpecialty() {
		return Specialty;
	}

	public void setSpecialty(String specialty) {
		Specialty = specialty;
	}

	public String getDepartment() {
		return Department;
	}

	public void setDepartment(String department) {
		Department = department;
	}

	public String getPhoneNumber() {
		return PhoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		PhoneNumber = phoneNumber;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getOfficeAddress() {
		return OfficeAddress;
	}

	public void setOfficeAddress(String officeAddress) {
		OfficeAddress = officeAddress;
	}

	public String getLicenseNumber() {
		return LicenseNumber;
	}

	public void setLicenseNumber(String licenseNumber) {
		LicenseNumber = licenseNumber;
	}

	public int getYearsOfExperience() {
		return YearsOfExperience;
	}

	public void setYearsOfExperience(int yearsOfExperience) {
		YearsOfExperience = yearsOfExperience;
	}

	public String getEducation() {
		return Education;
	}

	public void setEducation(String education) {
		Education = education;
	}

	public String getCertifications() {
		return Certifications;
	}

	public void setCertifications(String certifications) {
		Certifications = certifications;
	}

	public String getWorkingHours() {
		return WorkingHours;
	}

	public void setWorkingHours(String workingHours) {
		WorkingHours = workingHours;
	}
}
