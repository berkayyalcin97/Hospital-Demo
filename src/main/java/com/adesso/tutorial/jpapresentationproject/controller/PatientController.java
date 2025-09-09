package com.adesso.tutorial.jpapresentationproject.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Patient;
import com.adesso.tutorial.jpapresentationproject.Entity.table.PatientDetail;
import com.adesso.tutorial.jpapresentationproject.service.PatientService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
        return ResponseEntity.ok(patientService.savePatient(patient));
    }

    @PostMapping("/with-detail")
    public ResponseEntity<Patient> createPatientWithDetail(
        @RequestBody Patient patient) {
        if (patient.getPatientDetail() == null) {
            return ResponseEntity.badRequest().build();
        }
        Patient savedPatient = patientService.createPatientWithDetail(
            patient, patient.getPatientDetail());
        return ResponseEntity.ok(savedPatient);
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        return patientService.getPatientById(id)
            .map(existing -> {
                patient.setId(existing.getId());
                return ResponseEntity.ok(patientService.savePatient(patient));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    // relationship methods
    @PutMapping("/{patientId}/detail")
    public ResponseEntity<Patient> addDetailToPatient(
            @PathVariable Long patientId,
            @RequestBody PatientDetail patientDetail) {
        try {
            Patient updatedPatient = patientService.addDetailToPatient(patientId, patientDetail);
            return ResponseEntity.ok(updatedPatient);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{patientId}/detail")
    public ResponseEntity<Void> removeDetailFromPatient(@PathVariable Long patientId) {
        try {
            patientService.removeDetailFromPatient(patientId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    //spesific finder methods -jpql
    @GetMapping("/allergy")
    public ResponseEntity<List<Patient>> findByAllergy(@RequestParam String allergy) {
        return ResponseEntity.ok(patientService.findPatientsByAllergy(allergy));
    }
    //spesific finder methods -native sql
    @GetMapping("/birth-year/{year}")
    public ResponseEntity<List<Patient>> findByBirthYear(@PathVariable int year) {
        return ResponseEntity.ok(patientService.findPatientsByBirthYear(year));
    }

    //dynamic search
    @GetMapping("/search")
    public ResponseEntity<List<Patient>> searchPatientsByName(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {
        List<Patient> patients = patientService.searchPatientsByName(firstName, lastName);
        return ResponseEntity.ok(patients);
    }

}