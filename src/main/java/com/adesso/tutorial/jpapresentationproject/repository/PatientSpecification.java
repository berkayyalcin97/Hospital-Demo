package com.adesso.tutorial.jpapresentationproject.repository;

import org.springframework.data.jpa.domain.Specification;
import com.adesso.tutorial.jpapresentationproject.Entity.table.Patient;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;

public class PatientSpecification {

    public static Specification<Patient> searchByName(String firstName, String lastName) {
        return (Root<Patient> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (firstName != null && !firstName.trim().isEmpty()) {
                Predicate firstNamePredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("firstName")),
                    "%" + firstName.toLowerCase().trim() + "%"
                );
                predicates.add(firstNamePredicate);
            }

            if (lastName != null && !lastName.trim().isEmpty()) {
                Predicate lastNamePredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("lastName")),
                    "%" + lastName.toLowerCase().trim() + "%"
                );
                predicates.add(lastNamePredicate);
            }

            if (predicates.isEmpty()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

