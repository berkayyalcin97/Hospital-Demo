package com.adesso.tutorial.jpapresentationproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adesso.tutorial.jpapresentationproject.Entity.table.PatientDetail;

@Repository
public interface PatientDetailRepository extends JpaRepository<PatientDetail, Long> {
}