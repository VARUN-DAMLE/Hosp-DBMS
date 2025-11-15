package net.hospital.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import net.hospital.model.Billing;

public class BillingDao {
	
	private String jdbcURL = "jdbc:mysql://localhost:3306/hospital?useSSL=false";
    private String jdbcUsername = "root";
    private String jdbcPassword = "V@run@123";
    
    private static final String INSERT_BILLING_SQL = "INSERT INTO billing (pat_id, date_of_bill, list_of_services, total_amount, amount_paid, insurance_coverage_amount, outstanding_balance, payment_due_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?);"; 
    private static final String UPDATE_BILLING_SQL = "UPDATE billing SET pat_id = ?, date_of_bill = ?, list_of_services = ?, total_amount = ?, amount_paid = ?, insurance_coverage_amount = ?, outstanding_balance = ?, payment_due_date = ? WHERE bill_id = ?;";
    private static final String SELECT_BILLING_BY_ID = "SELECT * FROM billing WHERE bill_id = ?;";
    private static final String SELECT_ALL_BILLINGS = "SELECT * FROM billing;";
    private static final String DELETE_BILLING_SQL = "DELETE FROM billing WHERE bill_id = ?;";
    
    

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
    
	public void insertBill(Billing bill) throws SQLException {
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(INSERT_BILLING_SQL)){
			LocalDate billDate = bill.getDate_of_bill();
            Date sqlDate = Date.valueOf(billDate);
            
            LocalDate dueDate = bill.getPayment_due_date();
            Date due = Date.valueOf(dueDate);
            
			ps.setInt(1, bill.getPat_id());
			ps.setDate(2,  sqlDate);
			ps.setString(3, bill.getList_of_services());
			ps.setInt(4, bill.getTotal_amount());
			ps.setInt(5, bill.getAmount_paid());
			ps.setInt(6, bill.getInsurance_coverage_amount());
			ps.setInt(7, bill.getOutstanding_balance());
			ps.setDate(8, due);
			
			ps.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	public boolean deleteBill(int id) throws SQLException {
		boolean rowDeleted = false;
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(DELETE_BILLING_SQL)){
			ps.setInt(1, id);
			rowDeleted = ps.executeUpdate()>0;
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rowDeleted;
	}

	public Billing selectBillbyId(int id) throws SQLException {
		Billing bill = null;
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_BILLING_BY_ID)){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int bill_id = rs.getInt("bill_id");
				int pat_id = rs.getInt("pat_id");
				Date dateStr = rs.getDate("date_of_bill");
				LocalDate date_of_bill = dateStr.toLocalDate();
				String list_of_services = rs.getString("list_of_services");
				int total_amount = rs.getInt("total_amount");
				int amount_paid = rs.getInt("amount_paid");
				int insurance_coverage_amount = rs.getInt("insurance_coverage_amount");
				int outstanding_balance = rs.getInt("outstanding_balance");
				Date payStr = rs.getDate("payment_due_date");
				LocalDate payment_due_date = payStr.toLocalDate();
				
				bill = new Billing(bill_id, pat_id, date_of_bill, list_of_services, total_amount, amount_paid, insurance_coverage_amount, outstanding_balance, payment_due_date);
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bill;
	}

	public boolean updateBill(Billing bill) throws SQLException {
		boolean rowUpdated = false;
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(UPDATE_BILLING_SQL)){
			LocalDate billDate = bill.getDate_of_bill();
            Date sqlDate = Date.valueOf(billDate);
            
            LocalDate dueDate = bill.getPayment_due_date();
            Date due = Date.valueOf(dueDate);
            
			ps.setInt(1, bill.getPat_id());
			ps.setDate(2,  sqlDate);
			ps.setString(3, bill.getList_of_services());
			ps.setInt(4, bill.getTotal_amount());
			ps.setInt(5, bill.getAmount_paid());
			ps.setInt(6, bill.getInsurance_coverage_amount());
			ps.setInt(7, bill.getOutstanding_balance());
			ps.setDate(8, due);
			ps.setInt(9, bill.getBill_id());
			
			rowUpdated = ps.executeUpdate()>0;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rowUpdated;		
	}

	public List<Billing> searchBillbyId(Integer id) throws SQLException {
		List<Billing> bills = new ArrayList<>();
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_BILLING_BY_ID)){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int bill_id = rs.getInt("bill_id");
				int pat_id = rs.getInt("pat_id");
				Date dateStr = rs.getDate("date_of_bill");
				LocalDate date_of_bill = dateStr.toLocalDate();
				String list_of_services = rs.getString("list_of_services");
				int total_amount = rs.getInt("total_amount");
				int amount_paid = rs.getInt("amount_paid");
				int insurance_coverage_amount = rs.getInt("insurance_coverage_amount");
				int outstanding_balance = rs.getInt("outstanding_balance");
				Date payStr = rs.getDate("payment_due_date");
				LocalDate payment_due_date = payStr.toLocalDate();
				
				bills.add(new Billing(bill_id, pat_id, date_of_bill, list_of_services, total_amount, amount_paid, insurance_coverage_amount, outstanding_balance, payment_due_date));
				
			}
		}
		return bills;
	}

	public List<Billing> selectAllBills() throws SQLException {
		List<Billing> bills = new ArrayList<>();
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_ALL_BILLINGS)){
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int bill_id = rs.getInt("bill_id");
				int pat_id = rs.getInt("pat_id");
				Date dateStr = rs.getDate("date_of_bill");
				LocalDate date_of_bill = dateStr.toLocalDate();
				String list_of_services = rs.getString("list_of_services");
				int total_amount = rs.getInt("total_amount");
				int amount_paid = rs.getInt("amount_paid");
				int insurance_coverage_amount = rs.getInt("insurance_coverage_amount");
				int outstanding_balance = rs.getInt("outstanding_balance");
				Date payStr = rs.getDate("payment_due_date");
				LocalDate payment_due_date = payStr.toLocalDate();
				
				bills.add(new Billing(bill_id, pat_id, date_of_bill, list_of_services, total_amount, amount_paid, insurance_coverage_amount, outstanding_balance, payment_due_date));
				
			}
		}
		return bills;
	}

}

