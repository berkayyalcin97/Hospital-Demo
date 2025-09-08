-- Mock Data for Doctor-Patient Relationships
-- This script creates relationships between doctors and patients through the junction table

-- Emergency Medicine doctors treating various patients
INSERT INTO doctor_patient (doctor_id, patient_id) VALUES
-- Dr. Emre Güneş (Emergency Medicine) - treating trauma and emergency cases
(1, 8),  -- Canan Özkan (multiple trauma)
(1, 9),  -- Burak Şen (bipolar disorder - emergency visit)
(1, 5),  -- Mustafa Demir (stroke patient - emergency)

-- Dr. Cem Akın (Emergency Medicine) - treating emergency cases
(10, 6), -- Zeynep Acar (pediatric autism - emergency visit)
(10, 7), -- Eren Kaya (pediatric heart defect - emergency)

-- Dr. Burcu Aydın (Radiology) - providing imaging services
(2, 1),  -- Mehmet Yılmaz (kidney disease - needs imaging)
(2, 2),  -- Fatma Koç (cancer survivor - follow-up scans)
(2, 3),  -- Ahmet Gül (COPD - chest imaging)
(2, 8),  -- Canan Özkan (trauma - imaging studies)

-- Dr. Kemal Ersoy (General Surgery) - surgical patients
(3, 8),  -- Canan Özkan (trauma surgery)
(3, 12), -- Ayşe Türk (cholecystectomy)
(3, 7),  -- Eren Kaya (congenital heart defect - surgical consultation)

-- Dr. İbrahim Yıldız (Anesthesiology) - supporting surgeries
(4, 8),  -- Canan Özkan (anesthesia for trauma surgery)
(4, 12), -- Ayşe Türk (anesthesia for cholecystectomy)
(4, 7),  -- Eren Kaya (pediatric anesthesia)

-- Dr. Sema Bulut (Oncology) - cancer patients
(5, 2),  -- Fatma Koç (breast cancer survivor)
(5, 11), -- Osman Polat (cancer screening - elderly)

-- Dr. Murat Şen (Urology) - urological conditions
(6, 1),  -- Mehmet Yılmaz (kidney disease)
(6, 15), -- İsmail Akgün (routine urological check)

-- Dr. Zeynep Özdemir (Gynecology) - women's health
(7, 2),  -- Fatma Koç (gynecological follow-up)
(7, 13), -- Selin Özgür (pregnancy care)
(7, 10), -- Hatice Arslan (elderly women's health)

-- Dr. Volkan Kılıç (Ophthalmology) - eye care
(8, 10), -- Hatice Arslan (age-related eye problems)
(8, 14), -- Can Yıldırım (pediatric eye examination)

-- Dr. Pınar Çetin (ENT) - ear, nose, throat
(9, 14), -- Can Yıldırım (pediatric asthma - ENT consultation)
(9, 6),  -- Zeynep Acar (autism - sensory issues)

-- Dr. Betül Sarı (Internal Medicine) - general internal medicine
(11, 1), -- Mehmet Yılmaz (diabetes and hypertension)
(11, 4), -- Emine Çelik (rheumatoid arthritis)
(11, 9), -- Burak Şen (bipolar disorder - medical management)
(11, 15),-- İsmail Akgün (routine health check)

-- Dr. Ahmet Kaya (Cardiology) - heart conditions
(12, 5), -- Mustafa Demir (post-stroke cardiac care)
(12, 7), -- Eren Kaya (congenital heart defect)
(12, 1); -- Mehmet Yılmaz (cardiac complications from diabetes)
