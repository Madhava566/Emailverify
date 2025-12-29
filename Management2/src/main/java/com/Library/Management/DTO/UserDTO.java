package com.Library.Management.DTO;

import jakarta.persistence.Column;

public class UserDTO {
	 private int userid;
	    private String username;
	    private String email;
	    
	    private String firstname;
	    private String lastname;
	    private String mobilenumber;
	    private String city;
	   
	    private String password;
		public int getUserid() {
			return userid;
		}
		public void setUserid(int userid) {
			this.userid = userid;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getFirstname() {
			return firstname;
		}
		public void setFirstname(String firstname) {
			this.firstname = firstname;
		}
		public String getLastname() {
			return lastname;
		}
		public void setLastname(String lastname) {
			this.lastname = lastname;
		}
		public String getMobilenumber() {
			return mobilenumber;
		}
		public void setMobilenumber(String mobilenumber) {
			this.mobilenumber = mobilenumber;
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public UserDTO(int userid, String username, String email, String firstname, String lastname,
				String mobilenumber, String city, String password) {
			super();
			this.userid = userid;
			this.username = username;
			this.email = email;
			this.firstname = firstname;
			this.lastname = lastname;
			this.mobilenumber = mobilenumber;
			this.city = city;
			
			this.password = password;
		}
		
}
