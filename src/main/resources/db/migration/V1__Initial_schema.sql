-- V1__initial_schema.sql
-- Initial schema creation for Hospital Management System
-- This migration creates all the necessary tables for doctors, assistants, patients, and patient details

-- Create patient_details table first (referenced by patients)
CREATE TABLE patient_details (
                                 id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                 medical_history TEXT,
                                 allergies TEXT,
                                 emergency_contact VARCHAR(255),
                                 notes VARCHAR(1000)
);

-- Create doctors table
CREATE TABLE doctors (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         first_name VARCHAR(20) NOT NULL,
                         last_name VARCHAR(20) NOT NULL,
                         email VARCHAR(255) UNIQUE,
                         phone_number VARCHAR(255),
                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                         specialization VARCHAR(100) NOT NULL,
                         license_number VARCHAR(255) UNIQUE,
                         department VARCHAR(255),
                         experience_years INT,
                         is_available BOOLEAN DEFAULT TRUE
);

-- Create patients table
CREATE TABLE patients (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          first_name VARCHAR(20) NOT NULL,
                          last_name VARCHAR(20) NOT NULL,
                          email VARCHAR(255) UNIQUE,
                          phone_number VARCHAR(255),
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                          birth_date DATE NOT NULL,
                          blood_type VARCHAR(10),
                          emargency_contact_number VARCHAR(255), -- Note: keeping your typo as it matches entity
                          patient_detail_id BIGINT UNIQUE,
                          FOREIGN KEY (patient_detail_id) REFERENCES patient_details(id) ON DELETE CASCADE
);

-- Create assistants table
CREATE TABLE assistants (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            first_name VARCHAR(20) NOT NULL,
                            last_name VARCHAR(20) NOT NULL,
                            email VARCHAR(255) UNIQUE,
                            phone_number VARCHAR(255),
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                            title VARCHAR(100) NOT NULL,
                            department VARCHAR(255),
                            salary DECIMAL(10,2),
                            shift_type VARCHAR(50),
                            is_active BOOLEAN DEFAULT TRUE,
                            doctor_id BIGINT,
                            FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE SET NULL
);

-- Create junction table for doctor-patient many-to-many relationship
CREATE TABLE doctor_patient (
                                doctor_id BIGINT NOT NULL,
                                patient_id BIGINT NOT NULL,
                                PRIMARY KEY (doctor_id, patient_id),
                                FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE,
                                FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE
);

-- Add indexes for better performance
CREATE INDEX idx_doctors_specialization ON doctors(specialization);
CREATE INDEX idx_doctors_department ON doctors(department);
CREATE INDEX idx_patients_birth_date ON patients(birth_date);
CREATE INDEX idx_patients_blood_type ON patients(blood_type);
CREATE INDEX idx_assistants_department ON assistants(department);
CREATE INDEX idx_assistants_doctor_id ON assistants(doctor_id);