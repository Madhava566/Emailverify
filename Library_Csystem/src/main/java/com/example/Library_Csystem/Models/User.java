package com.example.Library_Csystem.Models;




import java.math.BigDecimal;

import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class User {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "user_id")
	    private Long id;

	 @Column(name = "username", nullable = false, unique = true, length = 50)
	    private String username;
	    @Column(name = "first_name")
	    private String firstName;

	    @Column(name = "last_name")
	    private String lastName;

	    @Column(name = "email", unique = true, nullable = false)
	    private String email;

	    @Column(name = "password")
	    private String password;

	    @Column(name = "phone_numbers")
	    private String phoneNumbers; 

	    @Column(name = "addresses")
	    private String addresses;

		public User(Long id, String username, String firstName, String lastName, String email, String password,
				String phoneNumbers, String addresses) {
			super();
			this.id = id;
			this.username = username;
			this.firstName = firstName;
			this.lastName = lastName;
			this.email = email;
			this.password = password;
			this.phoneNumbers = phoneNumbers;
			this.addresses = addresses;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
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

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getPhoneNumbers() {
			return phoneNumbers;
		}

		public void setPhoneNumbers(String phoneNumbers) {
			this.phoneNumbers = phoneNumbers;
		}

		public String getAddresses() {
			return addresses;
		}

		public void setAddresses(String addresses) {
			this.addresses = addresses;
		}

		@Override
		public String toString() {
			return "User []";
		}

		public User() {
			super();
			// TODO Auto-generated constructor stub
		}

		public String getName() {
			// TODO Auto-generated method stub
			return null;
		}

		public int getStockQuantity() {
			// TODO Auto-generated method stub
			return 0;
		}

		public BigDecimal getPrice() {
			// TODO Auto-generated method stub
			return null;
		}

		public int getStock() {
			// TODO Auto-generated method stub
			return 0;
		}

		public void setStock(int i) {
			// TODO Auto-generated method stub
			
		}
	    
		
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    

}