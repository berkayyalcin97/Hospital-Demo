-- Mock Data for Patient Details and Patients
-- This script contains sample patient data for testing and development

-- First insert patient details
INSERT INTO patient_details (medical_history, allergies, emergency_contact, notes) VALUES
('Chronic kidney disease stage 3, hypertension, diabetes type 2', 'Contrast dye, Sulfonamides', '+90 532 301 01 01', 'Requires pre-medication before contrast studies. Dialysis patient.'),
('Breast cancer survivor, completed chemotherapy 2021', 'Taxanes, Latex gloves', '+90 532 302 02 02', 'Regular oncology follow-ups. Port-a-cath in place.'),
('COPD, former smoker, oxygen dependent', 'Morphine, Codeine', '+90 532 303 03 03', 'Uses portable oxygen. Avoid respiratory depressants.'),
('Rheumatoid arthritis, on immunosuppressive therapy', 'NSAIDs, Aspirin', '+90 532 304 04 04', 'Increased infection risk. Monitor for joint swelling.'),
('Post-stroke recovery, left-sided weakness', 'Warfarin interactions', '+90 532 305 05 05', 'Speech therapy ongoing. Fall risk precautions.'),
('Autism spectrum disorder, sensory sensitivities', 'Food dyes, Artificial preservatives', '+90 532 306 06 06', 'Requires quiet environment. Parent must be present during procedures.'),
('Congenital heart defect, repaired in infancy', 'Penicillin', '+90 532 307 07 07', 'Antibiotic prophylaxis needed before dental procedures.'),
('Multiple trauma from motor vehicle accident', 'None known', '+90 532 308 08 08', 'Recent orthopedic surgery. Physical therapy ongoing.'),
('Bipolar disorder, medication compliant', 'Lithium toxicity history', '+90 532 309 09 09', 'Regular lithium levels monitoring required.'),
('Alzheimer disease early stage, lives with family', 'Sedatives cause confusion', '+90 532 310 10 10', 'Daughter is primary caregiver. Memory issues noted.'),
('Osteoporosis, multiple previous fractures', 'Calcium supplements cause kidney stones', '+90 532 311 11 11', 'Fall risk. Bone density monitoring needed.'),
('Post-operative cholecystectomy, recovering well', 'Morphine, Codeine', '+90 532 312 12 12', 'Prefers non-opioid pain management. Diet restrictions.'),
('Pregnancy, first trimester, high-risk', 'Shellfish, Iodine', '+90 532 313 13 13', 'Gestational diabetes monitoring required.'),
('Pediatric asthma, well-controlled', 'Cats, Dust mites', '+90 532 314 14 14', 'Inhaler always available. School nurse informed.'),
('Routine check-up, healthy adult', 'None known', '+90 532 315 15 15', 'Annual physical examination. No current concerns.');

-- Then insert patients
INSERT INTO patients (first_name, last_name, email, phone_number, birth_date, blood_type, emargency_contact_number, patient_detail_id) VALUES
('Mehmet', 'Yılmaz', 'mehmet.yilmaz.patient@example.com', '+90 532 401 01 01', '1965-03-12', 'A+', '+90 532 301 01 01', 1),
('Fatma', 'Koç', 'fatma.koc.patient@example.com', '+90 532 402 02 02', '1970-07-18', 'B+', '+90 532 302 02 02', 2),
('Ahmet', 'Gül', 'ahmet.gul.patient@example.com', '+90 532 403 03 03', '1955-11-25', 'O-', '+90 532 303 03 03', 3),
('Emine', 'Çelik', 'emine.celik.patient@example.com', '+90 532 404 04 04', '1968-09-03', 'AB-', '+90 532 304 04 04', 4),
('Mustafa', 'Demir', 'mustafa.demir.patient@example.com', '+90 532 405 05 05', '1972-01-14', 'A-', '+90 532 305 05 05', 5),
('Zeynep', 'Acar', 'zeynep.acar.child@example.com', '+90 532 406 06 06', '2015-05-20', 'B-', '+90 532 306 06 06', 6),
('Eren', 'Kaya', 'eren.kaya.child@example.com', '+90 532 407 07 07', '2018-12-08', 'O+', '+90 532 307 07 07', 7),
('Canan', 'Özkan', 'canan.ozkan.patient@example.com', '+90 532 408 08 08', '1985-04-30', 'A+', '+90 532 308 08 08', 8),
('Burak', 'Şen', 'burak.sen.patient@example.com', '+90 532 409 09 09', '1990-08-15', 'B+', '+90 532 309 09 09', 9),
('Hatice', 'Arslan', 'hatice.arslan.patient@example.com', '+90 532 410 10 10', '1945-02-28', 'AB+', '+90 532 310 10 10', 10),
('Osman', 'Polat', 'osman.polat.patient@example.com', '+90 532 411 11 11', '1948-06-12', 'O+', '+90 532 311 11 11', 11),
('Ayşe', 'Türk', 'ayse.turk.patient@example.com', '+90 532 412 12 12', '1982-10-05', 'A-', '+90 532 312 12 12', 12),
('Selin', 'Özgür', 'selin.ozgur.patient@example.com', '+90 532 413 13 13', '1995-09-22', 'B+', '+90 532 313 13 13', 13),
('Can', 'Yıldırım', 'can.yildirim.child@example.com', '+90 532 414 14 14', '2012-03-15', 'A+', '+90 532 314 14 14', 14),
('İsmail', 'Akgün', 'ismail.akgun.patient@example.com', '+90 532 415 15 15', '1988-11-30', 'O+', '+90 532 315 15 15', 15);
