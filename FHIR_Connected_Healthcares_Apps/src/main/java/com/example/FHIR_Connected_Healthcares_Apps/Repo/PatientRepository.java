package com.example.FHIR_Connected_Healthcares_Apps.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.FHIR_Connected_Healthcares_Apps.Models.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByFhirId(String fhirId);

    Optional<Patient> findByPhone(String phone);
    
    Optional<Patient> findByFhirId(String fhirId);
    
    

}