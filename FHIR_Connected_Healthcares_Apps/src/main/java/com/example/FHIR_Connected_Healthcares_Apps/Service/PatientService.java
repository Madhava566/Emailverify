package com.example.FHIR_Connected_Healthcares_Apps.Service;

import com.example.FHIR_Connected_Healthcares_Apps.DTOs.PatientDTO;
import com.example.FHIR_Connected_Healthcares_Apps.Models.Patient;

public interface PatientService {

    /**
     * Registers a new patient.
     * 
     * @param patientDTO the patient data transfer object containing registration info
     * @return the saved Patient entity
     * @throws PatientAlreadyExistsException if a patient with the same fhirId already exists
     */
    Patient registerPatient(PatientDTO patientDTO);

    /**
     * Retrieves a patient by FHIR ID.
     *
     * @param fhirId the FHIR ID
     * @return the Patient entity
     * @throws PatientNotFoundException if no patient is found with the given FHIR ID
     */
    Patient getPatientByFhirId(String fhirId);

    /**
     * Retrieves a patient by phone number.
     *
     * @param phone the phone number
     * @return the Patient entity
     * @throws PatientNotFoundException if no patient is found with the given phone number
     */
    Patient getPatientByPhone(String phone);
    
    
    
    Patient updatePatient(String fhirId, PatientDTO patientDTO);
    void deletePatientByFhirId(String fhirId);

    void deletePatientByPhone(String phone);



}
