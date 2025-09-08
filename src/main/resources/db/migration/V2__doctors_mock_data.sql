-- Mock Data for Doctors
-- This script contains sample doctor data for testing and development

INSERT INTO doctors (first_name, last_name, email, phone_number, specialization, license_number, department, experience_years, is_available) VALUES
('Dr. Emre', 'Güneş', 'emre.gunes@hospital.com', '+90 532 500 60 70', 'Emergency Medicine', 'LIC001', 'Emergency Department', 6, TRUE),
('Dr. Burcu', 'Aydın', 'burcu.aydin@hospital.com', '+90 532 600 70 80', 'Radiology', 'LIC002', 'Radiology Department', 9, TRUE),
('Dr. Kemal', 'Ersoy', 'kemal.ersoy@hospital.com', '+90 532 700 80 90', 'General Surgery', 'LIC003', 'Surgery Department', 18, TRUE),
('Dr. İbrahim', 'Yıldız', 'ibrahim.yildiz@hospital.com', '+90 532 101 01 01', 'Anesthesiology', 'LIC004', 'Anesthesiology Department', 14, TRUE),
('Dr. Sema', 'Bulut', 'sema.bulut@hospital.com', '+90 532 102 02 02', 'Oncology', 'LIC005', 'Oncology Department', 16, TRUE),
('Dr. Murat', 'Şen', 'murat.sen@hospital.com', '+90 532 103 03 03', 'Urology', 'LIC006', 'Urology Department', 9, TRUE),
('Dr. Zeynep', 'Özdemir', 'zeynep.ozdemir@hospital.com', '+90 532 104 04 04', 'Gynecology', 'LIC007', 'Women Health Department', 13, TRUE),
('Dr. Volkan', 'Kılıç', 'volkan.kilic@hospital.com', '+90 532 105 05 05', 'Ophthalmology', 'LIC008', 'Eye Department', 11, FALSE),
('Dr. Pınar', 'Çetin', 'pinar.cetin@hospital.com', '+90 532 106 06 06', 'ENT', 'LIC009', 'ENT Department', 8, TRUE),
('Dr. Cem', 'Akın', 'cem.akin@hospital.com', '+90 532 107 07 07', 'Emergency Medicine', 'LIC010', 'Emergency Department', 5, TRUE),
('Dr. Betül', 'Sarı', 'betul.sari@hospital.com', '+90 532 108 08 08', 'Internal Medicine', 'LIC011', 'Internal Medicine Department', 12, TRUE),
('Dr. Ahmet', 'Kaya', 'ahmet.kaya@hospital.com', '+90 532 109 09 09', 'Cardiology', 'LIC012', 'Cardiology Department', 15, TRUE);
