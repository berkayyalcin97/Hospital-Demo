package com.adesso.tutorial.jpapresentationproject.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.adesso.tutorial.jpapresentationproject.Entity.table.Assistant;
import com.adesso.tutorial.jpapresentationproject.service.AssistantService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/assistants")
@RequiredArgsConstructor
public class AssistantController {

    private static final Logger logger = LoggerFactory.getLogger(AssistantController.class);
    private final AssistantService assistantService;

    //CRUD
    @PostMapping
    public ResponseEntity<Assistant> createAssistant(@Valid @RequestBody Assistant assistant) {
        return ResponseEntity.ok(assistantService.saveAssistant(assistant));
    }

    @GetMapping
    public ResponseEntity<List<Assistant>> getAllAssistants() {
        return ResponseEntity.ok(assistantService.getAllAssistants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Assistant> getAssistantById(@PathVariable Long id) {
        return assistantService.getAssistantById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Assistant> updateAssistant(@PathVariable Long id, 
                                                   @Valid @RequestBody Assistant assistant) {
        try {
            Assistant updatedAssistant = assistantService.updateAssistant(id, assistant);
            return ResponseEntity.ok(updatedAssistant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssistant(@PathVariable Long id) {
        assistantService.deleteAssistant(id);
        return ResponseEntity.noContent().build();
    }

    //relationship methods

    @PostMapping("/{assistantId}/assign-doctor/{doctorId}")
    public ResponseEntity<Assistant> assignAssistantToDoctor(@PathVariable Long assistantId, 
                                                           @PathVariable Long doctorId) {
        try {
            Assistant assistant = assistantService.assignAssistantToDoctor(assistantId, doctorId);
            return ResponseEntity.ok(assistant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{assistantId}/remove-from-doctor")
    public ResponseEntity<Assistant> removeAssistantFromDoctor(@PathVariable Long assistantId) {
        try {
            Assistant assistant = assistantService.removeAssistantFromDoctor(assistantId);
            return ResponseEntity.ok(assistant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //spesific finder methods -NATİVE SQL

    @GetMapping("/high-salary")
    public ResponseEntity<List<Assistant>> getHighSalaryActiveAssistants(@RequestParam Double salary) {
        return ResponseEntity.ok(assistantService.findHighSalaryActiveAssistants(salary));
    }

    @GetMapping("/doctor/{doctorId}/count")
    public ResponseEntity<Long> countActiveAssistantsByDoctorId(@PathVariable Long doctorId) {
        return ResponseEntity.ok(assistantService.countActiveAssistantsByDoctorId(doctorId));
    }

    //pagıng and sortıng

    @GetMapping("/paged/title/{title}")
    public ResponseEntity<Page<Assistant>> getAssistantsByTitlePaged(
        @PathVariable String title,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "firstName") String sortBy,
        @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).ascending()
            : Sort.by(sortBy).descending();
        PageRequest pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(assistantService.getAssistantsByTitle(title, pageable));
    }

    //locking
    @PutMapping("/{assistantId}/increase-salary")
    public ResponseEntity<Assistant> increaseSalary(
            @PathVariable Long assistantId,
            @RequestParam("amount") Double increaseAmount) {
        
        logger.info("Salary increase request - assistant ıd: {}, increase amounth: {} EU", assistantId, increaseAmount);
        
        try {
            Assistant updatedAssistant = assistantService.increaseSalary(assistantId, increaseAmount);
            logger.info("salary increse successful - assistant ıd: {}, new salary: {} EU",
                       assistantId, updatedAssistant.getSalary());
            return ResponseEntity.ok(updatedAssistant);
        } catch (RuntimeException e) {
            logger.error("SALARY İNCREASE REQUEST DENİED - Assistant ID: {}, error: {}", assistantId, e.getMessage());
            throw e;
        }
    }
}