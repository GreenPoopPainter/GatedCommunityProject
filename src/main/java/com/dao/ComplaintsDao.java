package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.model.AppUsers;
import com.model.Complaints;
import com.utils.Configuration;
import com.utils.DBConnections;

public class ComplaintsDao {
	
	
	

	
	public List<Complaints> getAllComplaintsForUser(AppUsers users){
		List<Complaints> comp = new ArrayList<>();
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.SELECT_QUERY_COMPLAINT);
			statement.setString(1, users.getUsername());
			long complaint_id;
			String user_id;
			String complaint_text;
			LocalDateTime complaint_date;
			String status;
			String resolution;
			LocalDateTime resolved_date;
			LocalDateTime last_updated;
			
			ResultSet result = statement.executeQuery();
			
		    
			while(result.next()) {
				complaint_id = result.getLong(1);
				user_id= result.getString(2);
				complaint_text = result.getString(3);
				complaint_date = result.getTimestamp(4).toLocalDateTime();
				status = result.getString(5);
			    resolution = result.getString(6);
			    resolved_date = result.getTimestamp(7) != null ? result.getTimestamp(7).toLocalDateTime() : null;
			    last_updated = result.getTimestamp(8) != null ? result.getTimestamp(8).toLocalDateTime() : null;
			    
			    Complaints userComplaints = new Complaints(complaint_id, user_id, complaint_text, complaint_date, status, resolution, resolved_date, last_updated);
			    comp.add(userComplaints);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return comp;
		
	}
	
	public long submitComplaint(Complaints complaint) {
		long generatedId = 0;
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.SUBMIT_COMPLAINT_QUERY, Statement.RETURN_GENERATED_KEYS);
			statement.setString(1, complaint.getUser_id());
			statement.setString(2, complaint.getComplaint_text());
			statement.executeUpdate();
			
			ResultSet key = statement.getGeneratedKeys();
			
			if(key.next()) {
				generatedId = key.getLong(1);
				complaint.setComplaint_id(generatedId);
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return generatedId;
	}
	
	
	public Complaints viewComplaintStatus(Complaints complaint) {
		Complaints userComplaints = new Complaints();
		
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.VIEW_COMPLAINT_STATUS_QUERY);
			statement.setLong(1, complaint.getComplaint_id());
			ResultSet result = statement.executeQuery();
			long complaint_id;
			String user_id;
			String complaint_text;
			String status;
	
			while(result.next()) {
				Complaints c = new Complaints (
					complaint_id = result.getLong(1),
					user_id =result.getString(2),
					complaint_text = result.getString(3),
					status =result.getString(4)
						);
				userComplaints = c;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(complaint.getUser_id().equalsIgnoreCase(userComplaints.getUser_id())) {
			return userComplaints;
		}else {
			return null;
		}
		
	}
	
	public void updateComplaint(Complaints complaint) {
		
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.UPDATE_COMPLAINT_QUERY);
			statement.setString(1, complaint.getComplaint_text());
			statement.setString(2, complaint.getUser_id());
			statement.setLong(3, complaint.getComplaint_id());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void cancelComplaint(Complaints complaint) {
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.CANCEL_COMPLAINT_QUERY);
		
			statement.setLong(1, complaint.getComplaint_id());
			statement.setString(2, complaint.getUser_id());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	public List<Complaints> getAllComplaintsForAdmin(){
		List<Complaints> comp = new ArrayList<>();
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.SELECT_ADMIN_QUERY);
			
			long complaint_id;
			String user_id;
			String complaint_text;
			LocalDateTime complaint_date;
			String status;
			String resolution;
			LocalDateTime resolved_date;
			LocalDateTime last_updated;
			
			ResultSet result = statement.executeQuery();
			
		    
			while(result.next()) {
				complaint_id = result.getLong(1);
				user_id= result.getString(2);
				complaint_text = result.getString(3);
				complaint_date = result.getTimestamp(4).toLocalDateTime();
				status = result.getString(5);
			    resolution = result.getString(6);
			    resolved_date = result.getTimestamp(7) != null ? result.getTimestamp(7).toLocalDateTime() : null;
			    last_updated = result.getTimestamp(8) != null ? result.getTimestamp(8).toLocalDateTime() : null;
			    
			    Complaints userComplaints = new Complaints(complaint_id, user_id, complaint_text, complaint_date, status, resolution, resolved_date, last_updated);
			    comp.add(userComplaints);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return comp;
		
	}
	

	public void adminUpdateStatus(Complaints complaint) {
		
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.UPDATE_ADMIN_QUERY);
			statement.setString(1, complaint.getStatus());
			statement.setString(2, complaint.getResolution());
			statement.setLong(3, complaint.getComplaint_id());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

}
