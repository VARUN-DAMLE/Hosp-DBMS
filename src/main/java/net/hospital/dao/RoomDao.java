package net.hospital.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import net.hospital.model.Room;

public class RoomDao {
	private String jdbcURL = "jdbc:mysql://localhost:3306/hospital?useSSL=false";
    private String jdbcUsername = "root";
    private String jdbcPassword = "V@run@123";
    
    private static final String INSERT_ROOM_SQL = "INSERT INTO room (room_number, room_type, occupancy_status, daily_rate, assigned_patient_id) VALUES (?, ?, ?, ?, ?);";
    private static final String UPDATE_ROOM_SQL = "UPDATE room SET room_number = ?, room_type = ?, occupancy_status = ?, daily_rate = ?, assigned_patient_id = ? WHERE room_id = ?;";
    private static final String SELECT_ROOM_BY_ID = "SELECT * FROM room WHERE room_id = ?;";
    private static final String SELECT_ALL_ROOMS = "SELECT * FROM room;";
    private static final String DELETE_ROOM_SQL = "DELETE FROM room WHERE room_id = ?;";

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

	public void insertRoom(Room room) throws SQLException {
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(INSERT_ROOM_SQL)){
					ps.setString(1, room.getType());
					ps.setString(2, room.getDepartment());
					ps.setString(3, room.getStatus());
					ps.setInt(4,  room.getPat_id());
					ps.setString(5, room.getCleaning());
					
					ps.executeUpdate();
					
				}catch(Exception e) {
					e.printStackTrace();
				}
	}

	public boolean deleteRoom(int id) throws SQLException {
		boolean rowDeleted = false;
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(DELETE_ROOM_SQL)){
			ps.setInt(1,  id);
			rowDeleted = ps.executeUpdate()>0;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rowDeleted;
	}

	public Room selectRoomById(int id) throws SQLException {
		Room room = null;
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_ROOM_BY_ID)){
			ps.setInt(1,  id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int room_id = rs.getInt("room_id");
				String type = rs.getString("type");
				String department = rs.getString("department");
				String status = rs.getString("status");
				int pat_id = rs.getInt("pat_id");
				String cleaning = rs.getString("cleaning");
				
				room = new Room(room_id, type, department, status, pat_id, cleaning);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return room;
	}

	public boolean UpdateRoom(Room room) throws SQLException {
		boolean rowUpdated = false;
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(UPDATE_ROOM_SQL)){
			ps.setString(1, room.getType());
			ps.setString(2, room.getDepartment());
			ps.setString(3, room.getStatus());
			ps.setInt(4,  room.getPat_id());
			ps.setString(5, room.getCleaning());
			ps.setInt(6, room.getRoom_id());
			
			rowUpdated = ps.executeUpdate()>0;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rowUpdated;
	}

	public List<Room> searchRoomfByID(Integer id) throws SQLException {
		List<Room> room = new ArrayList<>();
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_ROOM_BY_ID)){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int room_id = rs.getInt("room_id");
				String type = rs.getString("type");
				String department = rs.getString("department");
				String status = rs.getString("status");
				int pat_id = rs.getInt("pat_id");
				String cleaning = rs.getString("cleaning");
				
				room.add(new Room(room_id, type, department, status, pat_id, cleaning));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return room;
	}

	public List<Room> selectAllRoom() {
		List<Room> room = new ArrayList<>();
		try(Connection connection = getConnection();
				PreparedStatement ps = connection.prepareStatement(SELECT_ALL_ROOMS)){
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int room_id = rs.getInt("room_id");
				String type = rs.getString("type");
				String department = rs.getString("department");
				String status = rs.getString("status");
				int pat_id = rs.getInt("pat_id");
				String cleaning = rs.getString("cleaning");
				
				room.add(new Room(room_id, type, department, status, pat_id, cleaning));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return room;
	}

}
