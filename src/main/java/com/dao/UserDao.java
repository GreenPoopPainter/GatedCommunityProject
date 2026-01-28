package com.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.AppUsers;
import com.model.Role;
import com.utils.Configuration;
import com.utils.DBConnections;


public class UserDao {
	
	public void userDao() {
		
	}
	
	
	public void saveUser(AppUsers user) {
		Connection connection;
		try {
			connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.INSERT_QUERY);
			statement.setString(1, user.getUsername());
			statement.setString(2, user.getPassword());
			statement.setString(3, user.getRole().name().toUpperCase());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public boolean validateUser(AppUsers user) {
		Connection connection;
		try {
			connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.SELECT_QUERY);
			statement.setString(1, user.getUsername());
			ResultSet result = statement.executeQuery();
			String username = null;
			String password = null;
			
			while(result.next()) {
				username = result.getString(1);
				password = result.getString(2);
			}
			
			return (user.getUsername().equalsIgnoreCase(username)&& user.getPassword().equalsIgnoreCase(password));
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	public Role validateRole(AppUsers user) {
		Connection connection;
		Role role = null;
		try {
			connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Configuration.SELECT_QUERY);
			statement.setString(1, user.getUsername());
			ResultSet result = statement.executeQuery();
			String username = null;
			String password = null;
			
			
			while(result.next()) {
				username = result.getString(1);
				password = result.getString(2);
				role = Role.valueOf(result.getString(3).toUpperCase());
			}
			
			if(validateUser(user)) {
				return role;
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return role;
	}
	
	
	
	
	

}
