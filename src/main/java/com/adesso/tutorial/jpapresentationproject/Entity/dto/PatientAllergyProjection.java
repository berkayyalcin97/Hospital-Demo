package com.adesso.tutorial.jpapresentationproject.Entity.dto;

public interface PatientAllergyProjection {

    Long getPatientId();
    String getFirstName();
    String getLastName();
    String getPatientNumber();
    String getMedicalHistory();
    String getAllergies();
    String getDoctorName();
    String getDoctorSpecialization();
}
