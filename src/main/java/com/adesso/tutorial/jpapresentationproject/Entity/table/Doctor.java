package com.adesso.tutorial.jpapresentationproject.Entity.table;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.adesso.tutorial.jpapresentationproject.Entity.base.PersonBaseEntity;

@Entity
@Table(name = "doctors")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Doctor extends PersonBaseEntity {

    @NotBlank(message = "Specialization cannot be blank")
    @Size(min = 2, max = 100, message = "Specialization must be between 2-50 chars")
    @Column(name = "specialization", nullable = false)
    private String specialization;

    @Column(name = "license_number", unique = true)
    private String licenseNumber;

    @Column(name = "department")
    private String department;

    @Column(name = "experience_years")
    private Integer experienceYears;

    @Column(name = "is_available")
    private Boolean isAvailable = true;

    // One-to-Many relationship with Assistant Entity
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Assistant> assistants = new ArrayList<>();

    // Many-to-Many relationship with Patient Entity (Doctor side owns the relationship)
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
        name = "doctor_patient", 
        joinColumns = @JoinColumn(name = "doctor_id"),
        inverseJoinColumns = @JoinColumn(name = "patient_id")
    )
    @JsonIgnore
    private Set<Patient> patients = new HashSet<>();

    public void addPatient(Patient patient) {
        this.patients.add(patient);
        patient.getDoctors().add(this);
    }

    public void removePatient(Patient patient) {
        this.patients.remove(patient);
        patient.getDoctors().remove(this);
    }

    public void addAssistant(Assistant assistant) {
        this.assistants.add(assistant);
        assistant.setDoctor(this);
    }

    public void removeAssistant(Assistant assistant) {
        this.assistants.remove(assistant);
        assistant.setDoctor(null);
    }
}