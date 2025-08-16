package com.generate.model;

public class JwtResponse {

	private String token;
	private String userName;
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public JwtResponse(String token, String userName) {
		super();
		this.token = token;
		this.userName = userName;
	}
	
	public JwtResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "JwtResponse [token=" + token + ", userName=" + userName + "]";
	}
	
}