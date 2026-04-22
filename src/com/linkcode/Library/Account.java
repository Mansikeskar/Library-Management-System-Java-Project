package com.linkcode.Library;

public class Account {
	
	static protected String username;
	static protected String password;
	
	public Account(String u, String p) {
		
		this.username= u;
		this.password = p;
		
	}
	
	public boolean login(String u, String p) {
		
		return this.username.equals(u)&& this.password.equals(p);
	}
	
	

}
