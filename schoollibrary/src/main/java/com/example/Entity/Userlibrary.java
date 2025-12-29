package com.example.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user")
public class Userlibrary {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "user_id", length = 45)
    private int userid;

    @Column(name = "user_name", length = 255)
    private String username;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "first_name", length = 255)
    private String firstname;

    @Column(name = "last_name", length = 255)
    private String lastname;

    @Column(name = "mobile_number", unique = true)
    private String mobilenumber;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "pincode", length = 6)
    private String pincode;

    @Column(name = "password", length = 255)
    private String password;

    @Column(name = "confirm_password", length = 255)
    private String confirmPassword;
    
    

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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	public Userlibrary(int userid, String username, String email, String firstname, String lastname,
			String mobilenumber, String address, String pincode, String password, String confirmPassword) {
		super();
		this.userid = userid;
		this.username = username;
		this.email = email;
		this.firstname = firstname;
		this.lastname = lastname;
		this.mobilenumber = mobilenumber;
		this.address = address;
		this.pincode = pincode;
		this.password = password;
		this.confirmPassword = confirmPassword;
	}

	public Userlibrary() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

    
    
    
}