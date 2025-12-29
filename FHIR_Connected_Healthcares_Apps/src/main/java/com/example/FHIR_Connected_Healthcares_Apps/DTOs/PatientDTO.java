package com.example.FHIR_Connected_Healthcares_Apps.DTOs;

import java.time.LocalDate;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PatientDTO {
	

	    private String fhirId;
	    private String firstName;
	    private String lastName;
	    private String gender;
	    private LocalDate birthDate;
	    private String phone;
	    private String email;     // Optional
	    private String address;
	    private Boolean active;
		public PatientDTO(String fhirId, String firstName, String lastName, String gender, LocalDate birthDate,
				String phone, String email, String address, Boolean active) {
			super();
			this.fhirId = fhirId;
			this.firstName = firstName;
			this.lastName = lastName;
			this.gender = gender;
			this.birthDate = birthDate;
			this.phone = phone;
			this.email = email;
			this.address = address;
			this.active = active;
		}
		public PatientDTO() {
			super();
		}
		public String getFhirId() {
			return fhirId;
		}
		public void setFhirId(String fhirId) {
			this.fhirId = fhirId;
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
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
		public LocalDate getBirthDate() {
			return birthDate;
		}
		public void setBirthDate(LocalDate birthDate) {
			this.birthDate = birthDate;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public Boolean getActive() {
			return active;
		}
		public void setActive(Boolean active) {
			this.active = active;
		}
		@Override
		public String toString() {
			return "PatientDTO [fhirId=" + fhirId + ", firstName=" + firstName + ", lastName=" + lastName + ", gender="
					+ gender + ", birthDate=" + birthDate + ", phone=" + phone + ", email=" + email + ", address="
					+ address + ", active=" + active + "]";
		}








}
