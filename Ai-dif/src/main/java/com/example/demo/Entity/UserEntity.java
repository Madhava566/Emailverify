



package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users") // Specify the table name in the database
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Automatically generate ID
    private Long id;

    @Column(nullable = false) // Ensure this field is not null
    private String firstName;

    @Column(nullable = false) // Ensure this field is not null
    private String lastName;

    @Column(nullable = false, unique = true) // Ensure email is unique
    private String email;

    @Column(name = "mobile_number", nullable = false) // Column name with underscore
    private String mobileNumber;

    @Column(nullable = false) // You might want to store password securely
    private String password;

    @Column(nullable = false) // Confirm password can be omitted in DB, used for validation
    private String confirmPassword;

    private String address; // Making this optional
    private String pincode; // Making this optional
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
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
	public UserEntity(Long id, String firstName, String lastName, String email, String mobileNumber, String password,
			String confirmPassword, String address, String pincode) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.mobileNumber = mobileNumber;
		this.password = password;
		this.confirmPassword = confirmPassword;
		this.address = address;
		this.pincode = pincode;
	}
	public UserEntity() {
		super();
	
	}
    
    
    
    

}