package com.adesso.tutorial.jpapresentationproject.Entity.table;


import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "patient_details")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PatientDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "medical_history")
    private String medicalHistory;

    @Column(name = "allergies")
    private String allergies;

    @Column(name = "emergency_contact")
    private String emergencyContact;

    @Size(max = 1000, message = "Notes must be max 1000 chars")
    @Column(name = "notes", length = 1000)
    private String notes;

}
