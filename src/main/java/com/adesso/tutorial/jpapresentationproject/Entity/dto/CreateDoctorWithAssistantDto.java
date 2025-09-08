package com.adesso.tutorial.jpapresentationproject.Entity.dto;

import com.adesso.tutorial.jpapresentationproject.Entity.table.Assistant;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Doctor;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateDoctorWithAssistantDto {
    private Doctor doctor;
    private Assistant assistant;
}