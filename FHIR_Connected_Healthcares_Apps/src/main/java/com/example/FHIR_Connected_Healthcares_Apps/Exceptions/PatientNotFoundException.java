package com.example.FHIR_Connected_Healthcares_Apps.Exceptions;

public class PatientNotFoundException  extends RuntimeException {
	public PatientNotFoundException(String message) {
        super(message);
    }
}
