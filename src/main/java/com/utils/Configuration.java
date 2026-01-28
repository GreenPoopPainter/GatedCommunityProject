package com.utils;

public class Configuration {
	
	public static final String URL = "jdbc:mysql://localhost:3306/webprojects";
	public static final String USERNAME = "root";
	public static final String PASSWORD = "Aripaka@1";
	public static final String INSERT_QUERY = "insert into app_users values(?,?,?)";
	public static final String SELECT_QUERY = "Select * from app_users where username=?";
	public static final String SELECT_QUERY_COMPLAINT = "Select * from complaints where user_id=?";
	public static final String SUBMIT_COMPLAINT_QUERY = "insert into complaints (user_id, complaint_text) values (?,?)";
	public static final String VIEW_COMPLAINT_STATUS_QUERY = "Select complaint_id, user_id, complaint_text, status from complaints where complaint_id = ?";
	public static final String UPDATE_COMPLAINT_QUERY = "UPDATE complaints SET complaint_text = ? WHERE user_id = ? AND complaint_id =?";
	public static final String CANCEL_COMPLAINT_QUERY = "DELETE FROM complaints WHERE complaint_id = ? AND user_id = ?";
	public static final String SELECT_ADMIN_QUERY = "Select * from complaints";
	public static final String UPDATE_ADMIN_QUERY = "update complaints set status=? , resolution = ? where complaint_id= ?";
	

}
