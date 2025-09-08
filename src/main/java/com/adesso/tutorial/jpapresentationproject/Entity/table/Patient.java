package com.adesso.tutorial.jpapresentationproject.Entity.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.adesso.tutorial.jpapresentationproject.Entity.base.PersonBaseEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "patients")
public class Patient extends PersonBaseEntity {

    @NotNull(message = "Birth Date must not be empty")
    @Past(message = "BirthDate must be past date")
    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(name = "blood_type")
    private String bloodType;

    @Column(name = "emargency_contact_number")
    private String emergencyNumber;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_detail_id", unique = true)
    private PatientDetail patientDetail;

    @ManyToMany(mappedBy = "patients", fetch = FetchType.LAZY)
    @JsonBackReference
    private Set<Doctor> doctors = new HashSet<>();

    public void addDoctor(Doctor doctor) {
        this.doctors.add(doctor);
        doctor.getPatients().add(this);
    }

    public void removeDoctor(Doctor doctor) {
        this.doctors.remove(doctor);
        doctor.getPatients().remove(this);
    }
}
