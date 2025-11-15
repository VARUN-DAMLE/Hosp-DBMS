package net.hospital.model;

public class Room {
	private int room_id;
	private String type;
	private String department;
	private String status;
	private int pat_id;
	private String cleaning;
	
	public Room(int room_id, String type, String department, String status, int pat_id, String cleaning) {
		super();
		this.room_id = room_id;
		this.type = type;
		this.department = department;
		this.status = status;
		this.pat_id = pat_id;
		this.cleaning = cleaning;
	}

	public Room(String type, String department, String status, int pat_id, String cleaning) {
		super();
		this.type = type;
		this.department = department;
		this.status = status;
		this.pat_id = pat_id;
		this.cleaning = cleaning;
	}

	public int getRoom_id() {
		return room_id;
	}

	public void setRoom_id(int room_id) {
		this.room_id = room_id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getPat_id() {
		return pat_id;
	}

	public void setPat_id(int pat_id) {
		this.pat_id = pat_id;
	}

	public String getCleaning() {
		return cleaning;
	}

	public void setCleaning(String cleaning) {
		this.cleaning = cleaning;
	}
	
	
}
