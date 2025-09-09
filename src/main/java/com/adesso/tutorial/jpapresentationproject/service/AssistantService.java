package com.adesso.tutorial.jpapresentationproject.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import com.adesso.tutorial.jpapresentationproject.Entity.table.Assistant;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Doctor;
import com.adesso.tutorial.jpapresentationproject.repository.AssistantRepository;
import com.adesso.tutorial.jpapresentationproject.repository.DoctorRepository;

@Service
@RequiredArgsConstructor
public class AssistantService {

    private final AssistantRepository assistantRepository;
    private final DoctorRepository doctorRepository;

    //CRUD OPS
    public Assistant saveAssistant(Assistant assistant) {
        return assistantRepository.save(assistant);
    }
    public Optional<Assistant> getAssistantById(Long id) {
        return assistantRepository.findById(id);
    }
    public List<Assistant> getAllAssistants() {
        return assistantRepository.findAll();
    }
    @Transactional
    public Assistant updateAssistant(Long id, Assistant assistantDetails) {
        return assistantRepository.findById(id)
            .map(existingAssistant -> {
                assistantDetails.setId(existingAssistant.getId());
                return assistantRepository.save(assistantDetails);
            })
            .orElseThrow(() -> new RuntimeException("Assistant not found with id: " + id));
    }
    public void deleteAssistant(Long id) {
        assistantRepository.deleteById(id);
    }

    //relationship Methods

    @Transactional
    public Assistant assignAssistantToDoctor(Long assistantId, Long doctorId) {
        Optional<Assistant> assistantOpt = assistantRepository.findById(assistantId);
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);

        if (assistantOpt.isPresent() && doctorOpt.isPresent()) {
            Assistant assistant = assistantOpt.get();
            Doctor doctor = doctorOpt.get();
            doctor.addAssistant(assistant);
            doctorRepository.save(doctor);
            return assistant;
        }
        throw new RuntimeException("Assistant or Doctor not found");
    }

    @Transactional
    public Assistant removeAssistantFromDoctor(Long assistantId) {
        Optional<Assistant> assistantOpt = assistantRepository.findById(assistantId);

        if (assistantOpt.isPresent()) {
            Assistant assistant = assistantOpt.get();
            if (assistant.getDoctor() != null) {
                Doctor doctor = assistant.getDoctor();
                doctor.removeAssistant(assistant);
                doctorRepository.save(doctor);
            }
            return assistant;
        }
        throw new RuntimeException("Assistant not found");
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void addAssistantToDoctor(Assistant assistant, Doctor doctor) {
        assistant.setDoctor(doctor);
        assistantRepository.save(assistant);
    }

    //spesific finder methods -native sql

    public List<Assistant> findHighSalaryActiveAssistants(Double salary) {
        return assistantRepository.findHighSalaryActiveAssistants(salary);
    }

    public Long countActiveAssistantsByDoctorId(Long doctorId) {
        return assistantRepository.countActiveAssistantsByDoctorId(doctorId);
    }

    //paging and sorting

    public Page<Assistant> getAssistantsByTitle(String title, Pageable pageable) {
        return assistantRepository.findByTitle(title, pageable);
    }

    //locking - all in this way we locked all operation because ve made our method Transactional
    @Transactional
    public Assistant increaseSalary(Long assistantId, Double increaseAmount) {

        // begin of locking
        Optional<Assistant> assistantOpt = assistantRepository.findByIdWithLock(assistantId);

        if (!assistantOpt.isPresent()) {
            throw new RuntimeException("Assistant not found. ID: " + assistantId);
        }
        Assistant assistant = assistantOpt.get();
        Double currentSalary = assistant.getSalary() != null ? assistant.getSalary() : 0.0;

        if (increaseAmount == null || increaseAmount <= 0) {
            throw new RuntimeException("Incorrect increase amounth");
        }

        Double newSalary = currentSalary + increaseAmount;

        if (newSalary > 70000.0) {
            throw new RuntimeException("Cannot increase salary new amouth more than 70k "
            );
        }
        assistant.setSalary(newSalary);
        return assistantRepository.save(assistant);
        //end of locking
    }


}