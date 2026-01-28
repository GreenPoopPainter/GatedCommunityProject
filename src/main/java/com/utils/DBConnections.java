package com.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnections {
	
	public static Connection connection = null;
	
	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		if (connection==null) {
			connection = DriverManager.getConnection(Configuration.URL, Configuration.USERNAME, Configuration.PASSWORD);
		}
		return connection;
	}
}
