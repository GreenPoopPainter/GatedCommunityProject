package com.model;



public class AppUsers {
	
	private String username;
	
	private String password;
	
	private Role role;
	
	public AppUsers() {
		
	}

	public AppUsers(String username, String password, Role role) {
		super();
		this.username = username;
		this.password = password;
		this.role = role;
	}
	
	public AppUsers(String username, String password) {
		super();
		this.username = username;
		this.password = password;
		
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "AppUsers [username=" + username + ", password=" + password + ", role=" + role + "]";
	}
	
	
	
	
	
	
	
}
		
		
		
		
		
		
	    
	    

