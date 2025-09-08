package com.adesso.tutorial.jpapresentationproject.Entity.table;

import com.adesso.tutorial.jpapresentationproject.Entity.base.PersonBaseEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "assistants")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Assistant extends PersonBaseEntity {

    @NotBlank(message = "Title cannot be blank")
    @Size(min = 2, max = 50, message = "Title must be between 2-50 chars")
    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "department")
    private String department;

    @Column(name = "salary")
    private Double salary;

    @Column(name = "shift_type")
    private String shiftType;

    @Column(name = "is_active")
    private Boolean isActive = true;

    // Many-to-One relationship with Doctor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    @JsonBackReference
    private Doctor doctor;
}