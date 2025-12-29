package com.example.FHIR_Connected_Healthcares_Apps.Models;

import java.sql.Timestamp;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "fhir_id", nullable = false, unique = true)
	    private String fhirId;

	    private String firstName;
	    private String lastName;

	    @Enumerated(EnumType.STRING)
	    private Gender gender;

	    private LocalDate birthDate;

	    private String phone;

	    @Column(nullable = true) // ✅ Explicitly show email is optional
	    private String email;

	    @Column(columnDefinition = "TEXT")
	    private String address;

	    private Boolean active = true;

	    @Column(updatable = false)
	    private java.sql.Timestamp createdAt;

	    private java.sql.Timestamp updatedAt;

	    @PrePersist
	    protected void onCreate() {
	        this.createdAt = new java.sql.Timestamp(System.currentTimeMillis());
	        this.updatedAt = new java.sql.Timestamp(System.currentTimeMillis());
	    }

	    @PreUpdate
	    protected void onUpdate() {
	        this.updatedAt = new java.sql.Timestamp(System.currentTimeMillis());
	    }

	    public enum Gender {
	        male, female, other, unknown
	    }

		public Patient(Long id, String fhirId, String firstName, String lastName, Gender gender, LocalDate birthDate,
				String phone, String email, String address, Boolean active, Timestamp createdAt, Timestamp updatedAt) {
			super();
			this.id = id;
			this.fhirId = fhirId;
			this.firstName = firstName;
			this.lastName = lastName;
			this.gender = gender;
			this.birthDate = birthDate;
			this.phone = phone;
			this.email = email;
			this.address = address;
			this.active = active;
			this.createdAt = createdAt;
			this.updatedAt = updatedAt;
		}

		public Patient() {
			super();
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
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

		public Gender getGender() {
			return gender;
		}

		public void setGender(Gender gender) {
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

		public java.sql.Timestamp getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(java.sql.Timestamp createdAt) {
			this.createdAt = createdAt;
		}

		public java.sql.Timestamp getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(java.sql.Timestamp updatedAt) {
			this.updatedAt = updatedAt;
		}

		@Override
		public String toString() {
			return "Patient [id=" + id + ", fhirId=" + fhirId + ", firstName=" + firstName + ", lastName=" + lastName
					+ ", gender=" + gender + ", birthDate=" + birthDate + ", phone=" + phone + ", email=" + email
					+ ", address=" + address + ", active=" + active + ", createdAt=" + createdAt + ", updatedAt="
					+ updatedAt + "]";
		}

	
	
	
}
