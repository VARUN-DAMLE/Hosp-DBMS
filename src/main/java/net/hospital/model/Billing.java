package net.hospital.model;

import java.time.LocalDate;

public class Billing {
	private int bill_id;
	private int pat_id;
	private LocalDate date_of_bill;
	private String list_of_services;
	private int total_amount;
	private int amount_paid;
	private int insurance_coverage_amount;
	private int outstanding_balance;
	private LocalDate payment_due_date;
	
	public Billing(int bill_id, int pat_id, LocalDate date_of_bill, String list_of_services, int total_amount,
			int amount_paid, int insurance_coverage_amount, int outstanding_balance, LocalDate payment_due_date) {
		super();
		this.bill_id = bill_id;
		this.pat_id = pat_id;
		this.date_of_bill = date_of_bill;
		this.list_of_services = list_of_services;
		this.total_amount = total_amount;
		this.amount_paid = amount_paid;
		this.insurance_coverage_amount = insurance_coverage_amount;
		this.outstanding_balance = outstanding_balance;
		this.payment_due_date = payment_due_date;
	}

	public Billing(int pat_id, LocalDate date_of_bill, String list_of_services, int total_amount, int amount_paid,
			int insurance_coverage_amount, int outstanding_balance, LocalDate payment_due_date) {
		super();
		this.pat_id = pat_id;
		this.date_of_bill = date_of_bill;
		this.list_of_services = list_of_services;
		this.total_amount = total_amount;
		this.amount_paid = amount_paid;
		this.insurance_coverage_amount = insurance_coverage_amount;
		this.outstanding_balance = outstanding_balance;
		this.payment_due_date = payment_due_date;
	}

	public int getBill_id() {
		return bill_id;
	}

	public void setBill_id(int bill_id) {
		this.bill_id = bill_id;
	}

	public int getPat_id() {
		return pat_id;
	}

	public void setPat_id(int pat_id) {
		this.pat_id = pat_id;
	}

	public LocalDate getDate_of_bill() {
		return date_of_bill;
	}

	public void setDate_of_bill(LocalDate date_of_bill) {
		this.date_of_bill = date_of_bill;
	}

	public String getList_of_services() {
		return list_of_services;
	}

	public void setList_of_services(String list_of_services) {
		this.list_of_services = list_of_services;
	}

	public int getTotal_amount() {
		return total_amount;
	}

	public void setTotal_amount(int total_amount) {
		this.total_amount = total_amount;
	}

	public int getAmount_paid() {
		return amount_paid;
	}

	public void setAmount_paid(int amount_paid) {
		this.amount_paid = amount_paid;
	}

	public int getInsurance_coverage_amount() {
		return insurance_coverage_amount;
	}

	public void setInsurance_coverage_amount(int insurance_coverage_amount) {
		this.insurance_coverage_amount = insurance_coverage_amount;
	}

	public int getOutstanding_balance() {
		return outstanding_balance;
	}

	public void setOutstanding_balance(int outstanding_balance) {
		this.outstanding_balance = outstanding_balance;
	}

	public LocalDate getPayment_due_date() {
		return payment_due_date;
	}

	public void setPayment_due_date(LocalDate payment_due_date) {
		this.payment_due_date = payment_due_date;
	}
	
	
}
