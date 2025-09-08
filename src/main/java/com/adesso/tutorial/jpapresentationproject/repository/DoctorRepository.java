package com.adesso.tutorial.jpapresentationproject.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import com.adesso.tutorial.jpapresentationproject.Entity.table.Doctor;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Patient;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Query("SELECT d FROM Doctor d")
    List<Doctor> findAllDoctors();

    //spesific finder methods -query generatiionn

    Optional<Doctor> findByLicenseNumber(String licenseNumber);
    List<Doctor> findBySpecialization(String specialization);
    List<Doctor> findByDepartment(String department);
    Optional<Doctor> findByEmail(String email);

    //spesific finder methods -jpql
    @Query("SELECT d FROM Doctor d WHERE d.specialization = :specialization AND d.isAvailable = true")
    List<Doctor> findAvailableDoctorsBySpecialization(@Param("specialization") String specialization);

    @Query("SELECT d FROM Doctor d WHERE d.experienceYears >= :minYears ORDER BY d.experienceYears DESC")
    List<Doctor> findDoctorsByExperienceYears(@Param("minYears") int minYears);

    @Query("SELECT DISTINCT d FROM Doctor d INNER JOIN FETCH d.patients")
    List<Doctor> findAllDoctorsWithPatients();

    // Patients by doctorId
    @Query("SELECT p FROM Doctor d JOIN d.patients p WHERE d.id = :doctorId")
    Page<Patient> findPatientsByDoctorId(@Param("doctorId") Long doctorId, Pageable pageable);
}