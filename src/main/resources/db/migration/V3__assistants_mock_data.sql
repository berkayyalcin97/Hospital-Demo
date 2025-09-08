-- Mock Data for Assistants
-- This script contains sample assistant/staff data for testing and development

INSERT INTO assistants (first_name, last_name, email, phone_number, title, department, salary, shift_type, is_active, doctor_id) VALUES
('Ayşe', 'Başkan', 'ayse.baskan@hospital.com', '+90 532 201 01 01', 'Head Nurse', 'ICU Department', 75000.0, 'Day Shift', TRUE, NULL),
('Mehmet', 'Çalışkan', 'mehmet.caliskan@hospital.com', '+90 532 202 02 02', 'Department Supervisor', 'Emergency Department', 68000.0, 'Night Shift', TRUE, 1),
('Fatma', 'Gürel', 'fatma.gurel@hospital.com', '+90 532 203 03 03', 'Chief Technician', 'Laboratory Department', 72000.0, 'Day Shift', TRUE, NULL),
('Ahmet', 'Karan', 'ahmet.karan@hospital.com', '+90 532 204 04 04', 'OR Nurse', 'Surgery Department', 62000.0, 'Day Shift', TRUE, 3),
('Elif', 'Duman', 'elif.duman@hospital.com', '+90 532 205 05 05', 'Anesthesia Technician', 'Anesthesiology Department', 55000.0, 'Day Shift', TRUE, 4),
('Serhat', 'Acar', 'serhat.acar@hospital.com', '+90 532 206 06 06', 'Oncology Nurse', 'Oncology Department', 58000.0, 'Day Shift', TRUE, 5),
('Deniz', 'Özen', 'deniz.ozen@hospital.com', '+90 532 207 07 07', 'Pediatric Nurse', 'Pediatrics Department', 53000.0, 'Evening Shift', TRUE, NULL),
('Gül', 'Ersöz', 'gul.ersoz@hospital.com', '+90 532 208 08 08', 'Medical Secretary', 'Administration', 42000.0, 'Day Shift', TRUE, NULL),
('Burak', 'Tekin', 'burak.tekin@hospital.com', '+90 532 209 09 09', 'Pharmacy Technician', 'Pharmacy Department', 46000.0, 'Day Shift', TRUE, NULL),
('Zehra', 'Aydın', 'zehra.aydin@hospital.com', '+90 532 210 10 10', 'Physical Therapist', 'Rehabilitation Department', 65000.0, 'Day Shift', TRUE, NULL),
('Canan', 'Yurt', 'canan.yurt@hospital.com', '+90 532 211 11 11', 'Night Nurse', 'General Ward', 50000.0, 'Night Shift', TRUE, 10),
('Hakan', 'Özcan', 'hakan.ozcan@hospital.com', '+90 532 212 12 12', 'Emergency Technician', 'Emergency Department', 52000.0, 'Night Shift', TRUE, 1),
('Selin', 'Koç', 'selin.koc@hospital.com', '+90 532 213 13 13', 'Radiology Technician', 'Radiology Department', 54000.0, 'Day Shift', TRUE, 2),
('Oğuz', 'Demir', 'oguz.demir@hospital.com', '+90 532 214 14 14', 'Surgical Assistant', 'Surgery Department', 59000.0, 'Day Shift', TRUE, 3),
('Melike', 'Arslan', 'melike.arslan@hospital.com', '+90 532 215 15 15', 'Gynecology Nurse', 'Women Health Department', 56000.0, 'Day Shift', TRUE, 7);
