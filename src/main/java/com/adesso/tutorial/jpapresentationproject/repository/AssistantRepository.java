package com.adesso.tutorial.jpapresentationproject.repository;

import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Assistant;
import jakarta.persistence.LockModeType;

@Repository
public interface AssistantRepository extends JpaRepository<Assistant, Long> {

    // Custom Native Queries
    @Query(value = "SELECT a.* FROM assistants a WHERE a.salary > :salary AND a.is_active = true",
        nativeQuery = true)
    List<Assistant> findHighSalaryActiveAssistants(@Param("salary") Double salary);

    @Query(value = "SELECT COUNT(*) FROM assistants WHERE doctor_id = :doctorId AND is_active = true",
        nativeQuery = true)
    Long countActiveAssistantsByDoctorId(@Param("doctorId") Long doctorId);

    // Paging methods

    Page<Assistant> findByTitle(String title, Pageable pageable);

    //locing
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT a FROM Assistant a WHERE a.id = :id")
    Optional<Assistant> findByIdWithLock(@Param("id") Long id);

}