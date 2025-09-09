package com.adesso.tutorial.jpapresentationproject.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Patient;
import com.adesso.tutorial.jpapresentationproject.Entity.table.PatientDetail;
import com.adesso.tutorial.jpapresentationproject.repository.PatientDetailRepository;
import com.adesso.tutorial.jpapresentationproject.repository.PatientRepository;
import com.adesso.tutorial.jpapresentationproject.repository.PatientSpecification;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientDetailRepository patientDetailRepository;


    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }
    @Transactional
    public Patient createPatientWithDetail(Patient patient, PatientDetail patientDetail) {
        patient.setPatientDetail(patientDetail);
        return patientRepository.save(patient);
    }
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    //relationship Methods

    @Transactional
    public Patient addDetailToPatient(Long patientId, PatientDetail patientDetail) {
        Optional<Patient> patientOpt = patientRepository.findById(patientId);
        if (patientOpt.isPresent()) {
            Patient patient = patientOpt.get();
            patient.setPatientDetail(patientDetail);
            return patientRepository.save(patient);
        }
        throw new RuntimeException("Patient not found with id: " + patientId);
    }

    @Transactional
    public void removeDetailFromPatient(Long patientId) {
        Optional<Patient> patientOpt = patientRepository.findById(patientId);
        if (patientOpt.isPresent()) {
            Patient patient = patientOpt.get();
            PatientDetail detail = patient.getPatientDetail();
            if (detail != null) {
                patient.setPatientDetail(null);
                patientRepository.save(patient);
                patientDetailRepository.delete(detail);
            }
        }
    }

    //spesific finder methods -jpql

    public List<Patient> findPatientsByAllergy(String allergy) {
        return patientRepository.findPatientsByAllergy(allergy);
    }

    //spesific finder methods -native query

    public List<Patient> findPatientsByBirthYear(int year) {
        return patientRepository.findPatientsByBirthYear(year);
    }

    //dynamic search
    public List<Patient> searchPatientsByName(String firstName, String lastName) {
        return patientRepository.findAll(PatientSpecification.searchByName(firstName, lastName));
    }
    
}