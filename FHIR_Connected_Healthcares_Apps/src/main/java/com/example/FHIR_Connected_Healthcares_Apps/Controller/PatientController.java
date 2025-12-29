package com.example.FHIR_Connected_Healthcares_Apps.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.FHIR_Connected_Healthcares_Apps.DTOs.PatientDTO;
import com.example.FHIR_Connected_Healthcares_Apps.Models.Patient;
import com.example.FHIR_Connected_Healthcares_Apps.Service.PatientService;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping("/patient/save")
    public ResponseEntity<?> registerPatient(@RequestBody PatientDTO dto) {
        Patient savedPatient = patientService.registerPatient(dto);
        return ResponseEntity.ok(savedPatient);  // return patient object or message
    }

    @GetMapping("/fhir/{fhirId}")
    public ResponseEntity<Patient> getPatientByFhirId(@PathVariable String fhirId) {
        Patient patient = patientService.getPatientByFhirId(fhirId);
        return ResponseEntity.ok(patient);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<Patient> getPatientByPhone(@PathVariable String phone) {
        Patient patient = patientService.getPatientByPhone(phone);
        return ResponseEntity.ok(patient);
    }
    
    @PutMapping("/update/{fhirId}")
    public ResponseEntity<Patient> updatePatient(@PathVariable String fhirId, @RequestBody PatientDTO patientDTO) {
        Patient updatedPatient = patientService.updatePatient(fhirId, patientDTO);
        return ResponseEntity.ok(updatedPatient);
    }
    @DeleteMapping("/delete/fhir/{fhirId}")
    public ResponseEntity<String> deletePatientByFhirId(@PathVariable String fhirId) {
        patientService.deletePatientByFhirId(fhirId);
        return ResponseEntity.ok("Patient with FHIR ID " + fhirId + " has been deleted.");
    }

    @DeleteMapping("/delete/phone/{phone}")
    public ResponseEntity<String> deletePatientByPhone(@PathVariable String phone) {
        patientService.deletePatientByPhone(phone);
        return ResponseEntity.ok("Patient with phone number " + phone + " has been deleted.");
    }



}
