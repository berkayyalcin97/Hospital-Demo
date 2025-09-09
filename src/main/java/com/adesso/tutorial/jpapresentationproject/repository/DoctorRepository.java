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
import com.adesso.tutorial.jpapresentationproject.Entity.dto.PatientAllergyProjection;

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

    @Query(value = """
        SELECT 
            p.id as patientId,
            p.first_name as firstName,
            p.last_name as lastName,
            CONCAT('P-', LPAD(p.id, 6, '0')) as patientNumber,
            pd.medical_history as medicalHistory,
            pd.allergies as allergies,
            CONCAT(d.first_name, ' ', d.last_name) as doctorName,
            d.specialization as doctorSpecialization
        FROM patients p
        INNER JOIN patient_details pd ON p.patient_detail_id = pd.id
        INNER JOIN doctor_patient dp ON p.id = dp.patient_id
        INNER JOIN doctors d ON dp.doctor_id = d.id
        WHERE d.id = :doctorId 
        AND LOWER(pd.allergies) LIKE LOWER(CONCAT('%', :allergyName, '%'))
        ORDER BY p.last_name, p.first_name
        """, nativeQuery = true)
    List<PatientAllergyProjection> findPatientsByDoctorIdAndAllergy(
            @Param("doctorId") Long doctorId,
            @Param("allergyName") String allergyName);
}