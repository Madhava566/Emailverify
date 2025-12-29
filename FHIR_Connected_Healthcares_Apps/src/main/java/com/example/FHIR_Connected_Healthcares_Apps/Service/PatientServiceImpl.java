package com.example.FHIR_Connected_Healthcares_Apps.Service;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import com.example.FHIR_Connected_Healthcares_Apps.DTOs.PatientDTO;
import com.example.FHIR_Connected_Healthcares_Apps.Models.Patient;
import com.example.FHIR_Connected_Healthcares_Apps.Repo.PatientRepository;
import com.example.FHIR_Connected_Healthcares_Apps.Exceptions.PatientAlreadyExistsException;
import com.example.FHIR_Connected_Healthcares_Apps.Exceptions.PatientNotFoundException;

@Service
@Transactional
public class PatientServiceImpl implements PatientService{

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public Patient registerPatient(PatientDTO patientDTO) {
        if (patientRepository.existsByFhirId(patientDTO.getFhirId())) {
            throw new PatientAlreadyExistsException("Patient with this FHIR ID already exists");
        }

        Patient patient = new Patient();
        patient.setFhirId(patientDTO.getFhirId());
        patient.setFirstName(patientDTO.getFirstName());
        patient.setLastName(patientDTO.getLastName());

        if (patientDTO.getGender() != null) {
            patient.setGender(Patient.Gender.valueOf(patientDTO.getGender().toLowerCase()));
        } else {
            patient.setGender(Patient.Gender.unknown);
        }

        patient.setBirthDate(patientDTO.getBirthDate());
        patient.setPhone(patientDTO.getPhone());
        patient.setEmail(patientDTO.getEmail());
        patient.setAddress(patientDTO.getAddress());
        patient.setActive(true);

        return patientRepository.save(patient);
    }

    @Override
    public Patient getPatientByFhirId(String fhirId) {
        return patientRepository.findByFhirId(fhirId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with FHIR ID: " + fhirId));
    }

    @Override
    public Patient getPatientByPhone(String phone) {
        return patientRepository.findByPhone(phone)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with phone: " + phone));
    }
    @Override
    public Patient updatePatient(String fhirId, PatientDTO patientDTO) {
        Patient existingPatient = patientRepository.findByFhirId(fhirId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with FHIR ID: " + fhirId));

        // Update fields only if new values are provided
        existingPatient.setFirstName(patientDTO.getFirstName());
        existingPatient.setLastName(patientDTO.getLastName());

        if (patientDTO.getGender() != null) {
            existingPatient.setGender(Patient.Gender.valueOf(patientDTO.getGender().toLowerCase()));
        }

        existingPatient.setBirthDate(patientDTO.getBirthDate());
        existingPatient.setPhone(patientDTO.getPhone());
        existingPatient.setEmail(patientDTO.getEmail());
        existingPatient.setAddress(patientDTO.getAddress());

        return patientRepository.save(existingPatient);
    }
    @Override
    public void deletePatientByFhirId(String fhirId) {
        Patient patient = patientRepository.findByFhirId(fhirId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with FHIR ID: " + fhirId));
        patientRepository.delete(patient);
    }

    @Override
    public void deletePatientByPhone(String phone) {
        Patient patient = patientRepository.findByPhone(phone)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with phone: " + phone));
        patientRepository.delete(patient);
    }

}
