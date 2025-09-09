package com.adesso.tutorial.jpapresentationproject.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import com.adesso.tutorial.jpapresentationproject.Entity.table.Assistant;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Doctor;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Patient;
import com.adesso.tutorial.jpapresentationproject.Entity.dto.PatientAllergyProjection;
import com.adesso.tutorial.jpapresentationproject.repository.DoctorRepository;
import com.adesso.tutorial.jpapresentationproject.repository.PatientRepository;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AssistantService assistantService;

    // CRUD
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }
    @Transactional(propagation = Propagation.REQUIRED)
    public Doctor createDoctorWithAssistant(Doctor doctor, Assistant assistant) {
        Doctor savedDoctor = doctorRepository.save(doctor);
        assistantService.addAssistantToDoctor(assistant, savedDoctor);
        return doctor;
    }
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAllDoctors();
    }
    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }
    @Transactional
    public Doctor updateDoctor(Long id, Doctor doctorDetails) {
        return doctorRepository.findById(id)
            .map(existingDoctor -> {
                doctorDetails.setId(existingDoctor.getId());
                return doctorRepository.save(doctorDetails);
            })
            .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));
    }
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    //relationship methods

    @Transactional
    public Doctor assignPatientToDoctor(Long doctorId, Long patientId) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        Optional<Patient> patientOpt = patientRepository.findById(patientId);

        if (doctorOpt.isPresent() && patientOpt.isPresent()) {
            Doctor doctor = doctorOpt.get();
            Patient patient = patientOpt.get();
            doctor.addPatient(patient);
            return doctorRepository.save(doctor);
        }
        throw new RuntimeException("Doctor or Patient not found");
    }

    @Transactional
    public Doctor removePatientFromDoctor(Long doctorId, Long patientId) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        Optional<Patient> patientOpt = patientRepository.findById(patientId);

        if (doctorOpt.isPresent() && patientOpt.isPresent()) {
            Doctor doctor = doctorOpt.get();
            Patient patient = patientOpt.get();
            doctor.removePatient(patient);
            return doctorRepository.save(doctor);
        }
        throw new RuntimeException("Doctor or Patient not found");
    }

    //spesific finder methods -query generatiionn
    public Optional<Doctor> findDoctorByLicenseNumber(String licenseNumber) {
        return doctorRepository.findByLicenseNumber(licenseNumber);
    }

    public List<Doctor> findDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }

    public List<Doctor> findDoctorsByDepartment(String department) {
        return doctorRepository.findByDepartment(department);
    }

    public Optional<Doctor> findDoctorByEmail(String email) {
        return doctorRepository.findByEmail(email);
    }

    //spesific finder methods -jpql
    public List<Doctor> getAvailableDoctorsBySpecialization(String specialization) {
        return doctorRepository.findAvailableDoctorsBySpecialization(specialization);
    }

    public List<Doctor> getDoctorsByExperienceYears(int minYears) {
        return doctorRepository.findDoctorsByExperienceYears(minYears);
    }

    public List<Doctor> getAllDoctorsWithPatients() {
        return doctorRepository.findAllDoctorsWithPatients();
    }

    //paging
    public Page<Patient> getPatientsByDoctorId(Long doctorId, Pageable pageable) {
        return doctorRepository.findPatientsByDoctorId(doctorId, pageable);
    }

    public List<PatientAllergyProjection> findPatientsByDoctorIdAndAllergy(Long doctorId, String allergyName) {
        return doctorRepository.findPatientsByDoctorIdAndAllergy(doctorId, allergyName);
    }
}