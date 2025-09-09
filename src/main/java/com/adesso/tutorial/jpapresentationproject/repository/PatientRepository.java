package com.adesso.tutorial.jpapresentationproject.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>, JpaSpecificationExecutor<Patient> {


    @Query("SELECT p FROM Patient p WHERE p.patientDetail.allergies LIKE %:allergy%")
    List<Patient> findPatientsByAllergy(@Param("allergy") String allergy);

    //spesific finder methods -native query
    @Query(value = "SELECT * FROM patients p WHERE YEAR(p.birth_date) = :year", nativeQuery = true)
    List<Patient> findPatientsByBirthYear(@Param("year") int year);

}