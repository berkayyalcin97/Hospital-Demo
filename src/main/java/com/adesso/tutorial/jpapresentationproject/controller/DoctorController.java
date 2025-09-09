package com.adesso.tutorial.jpapresentationproject.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.adesso.tutorial.jpapresentationproject.Entity.dto.CreateDoctorWithAssistantDto;
import com.adesso.tutorial.jpapresentationproject.Entity.dto.PatientAllergyProjection;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Doctor;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Patient;
import com.adesso.tutorial.jpapresentationproject.service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    // CRUD
    @PostMapping
    public Doctor saveDoctor(@RequestBody Doctor doctor) {
        return doctorService.saveDoctor(doctor);
    }

    @PostMapping("/create-with-assistant")
    public Doctor createDoctorWithAssistant(@RequestBody CreateDoctorWithAssistantDto dto) {
        return doctorService.createDoctorWithAssistant(dto.getDoctor(), dto.getAssistant());
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        return doctorService.getDoctorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        try {
            return ResponseEntity.ok(doctorService.updateDoctor(id, doctor));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    // RELATIONSHIPS
    @PostMapping("/{doctorId}/patients/{patientId}")
    public Doctor assignPatient(@PathVariable Long doctorId, @PathVariable Long patientId) {
        return doctorService.assignPatientToDoctor(doctorId, patientId);
    }

    @DeleteMapping("/{doctorId}/patients/{patientId}")
    public Doctor removePatient(@PathVariable Long doctorId, @PathVariable Long patientId) {
        return doctorService.removePatientFromDoctor(doctorId, patientId);
    }

    //spesific finder methods -query generatiionn

    @GetMapping("/license/{licenseNumber}")
    public ResponseEntity<Doctor> findByLicenseNumber(@PathVariable String licenseNumber) {
        return doctorService.findDoctorByLicenseNumber(licenseNumber)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/specialization/{specialization}")
    public List<Doctor> findBySpecialization(@PathVariable String specialization) {
        return doctorService.findDoctorsBySpecialization(specialization);
    }

    @GetMapping("/department/{department}")
    public List<Doctor> findByDepartment(@PathVariable String department) {
        return doctorService.findDoctorsByDepartment(department);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Doctor> findByEmail(@PathVariable String email) {
        return doctorService.findDoctorByEmail(email)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    //spesific finder methods -jpql

    @GetMapping("/available/specialization/{specialization}")
    public List<Doctor> getAvailableDoctorsBySpecialization(@PathVariable String specialization) {
        return doctorService.getAvailableDoctorsBySpecialization(specialization);
    }

    @GetMapping("/experience/{minYears}")
    public List<Doctor> getDoctorsByExperienceYears(@PathVariable int minYears) {
        return doctorService.getDoctorsByExperienceYears(minYears);
    }

    @GetMapping("/with-patients")
    public List<Doctor> getAllDoctorsWithPatients() {
        return doctorService.getAllDoctorsWithPatients();
    }

    //Pageable
    @GetMapping("/{doctorId}/patients")
    public Page<Patient> getPatientsByDoctor(
            @PathVariable Long doctorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "firstName") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {

        Sort.Direction direction = sortDirection.equalsIgnoreCase("desc") ?
            Sort.Direction.DESC : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        return doctorService.getPatientsByDoctorId(doctorId, pageable);
    }

    @GetMapping("/{doctorId}/patients/allergy/{allergyName}")
    public ResponseEntity<List<PatientAllergyProjection>> findPatientsByDoctorAndAllergy(
            @PathVariable Long doctorId,
            @PathVariable String allergyName) {

        List<PatientAllergyProjection> patients = doctorService.findPatientsByDoctorIdAndAllergy(doctorId, allergyName);
        return ResponseEntity.ok(patients);
    }
}