INSERT IGNORE INTO doctors
(fullname, specialization, qualification, email, phone, experience, consultation_fee, available)
VALUES

-- CARDIOLOGY (3)
('Dr. Arjun Kumar', 'Cardiology', 'MD, DM Cardiology', 'arjun.cardiology@careplus.demo', '9000000001', 15, 800, true),
('Dr. Meera Krishnan', 'Cardiology', 'MD, DM Cardiology', 'meera.cardiology@careplus.demo', '9000000002', 11, 750, true),
('Dr. Rahul Menon', 'Cardiology', 'MD Cardiology', 'rahul.cardiology@careplus.demo', '9000000003', 8, 650, true),

-- GENERAL MEDICINE (3)
('Dr. Priya Raman', 'General Medicine', 'MD General Medicine', 'priya.general@careplus.demo', '9000000004', 12, 500, true),
('Dr. Karthik Raj', 'General Medicine', 'MD General Medicine', 'karthik.general@careplus.demo', '9000000005', 9, 450, true),
('Dr. Divya Mohan', 'General Medicine', 'MBBS, MD', 'divya.general@careplus.demo', '9000000006', 7, 400, true),

-- DERMATOLOGY (2)
('Dr. Ananya Bose', 'Dermatology', 'MD Dermatology', 'ananya.derma@careplus.demo', '9000000007', 10, 600, true),
('Dr. Vishal Nair', 'Dermatology', 'MD Dermatology', 'vishal.derma@careplus.demo', '9000000008', 6, 500, true),

-- GYNECOLOGY (2)
('Dr. Lakshmi Devi', 'Gynecology', 'MS Obstetrics and Gynecology', 'lakshmi.gyn@careplus.demo', '9000000009', 14, 700, true),
('Dr. Sneha Iyer', 'Gynecology', 'MD Obstetrics and Gynecology', 'sneha.gyn@careplus.demo', '9000000010', 8, 600, true),

-- OPHTHALMOLOGY (2)
('Dr. Naveen Shah', 'Ophthalmology', 'MS Ophthalmology', 'naveen.eye@careplus.demo', '9000000011', 9, 550, true),
('Dr. Aishwarya Rao', 'Ophthalmology', 'MS Ophthalmology', 'aishwarya.eye@careplus.demo', '9000000012', 5, 450, true),

-- ORTHOPEDICS (3)
('Dr. Sanjay Kumar', 'Orthopedics', 'MS Orthopedics', 'sanjay.ortho@careplus.demo', '9000000013', 16, 750, true),
('Dr. Harini Prakash', 'Orthopedics', 'MS Orthopedics', 'harini.ortho@careplus.demo', '9000000014', 10, 650, true),
('Dr. Ajay Varma', 'Orthopedics', 'DNB Orthopedics', 'ajay.ortho@careplus.demo', '9000000015', 7, 550, true),

-- ENT (2)
('Dr. Ramesh Babu', 'ENT', 'MS ENT', 'ramesh.ent@careplus.demo', '9000000016', 12, 550, true),
('Dr. Nisha Thomas', 'ENT', 'MS ENT', 'nisha.ent@careplus.demo', '9000000017', 6, 450, true),

-- NEUROLOGY (2)
('Dr. Suresh Anand', 'Neurology', 'DM Neurology', 'suresh.neuro@careplus.demo', '9000000018', 15, 850, true),
('Dr. Keerthana S', 'Neurology', 'DM Neurology', 'keerthana.neuro@careplus.demo', '9000000019', 8, 700, true),

-- PEDIATRICS (2)
('Dr. Malini Joseph', 'Pediatrics', 'MD Pediatrics', 'malini.pedia@careplus.demo', '9000000020', 11, 550, true),
('Dr. Varun Das', 'Pediatrics', 'MD Pediatrics', 'varun.pedia@careplus.demo', '9000000021', 5, 450, true),

-- PSYCHIATRY (2)
('Dr. Kavya Nair', 'Psychiatry', 'MD Psychiatry', 'kavya.psych@careplus.demo', '9000000022', 9, 650, true),
('Dr. Aditya Sen', 'Psychiatry', 'MD Psychiatry', 'aditya.psych@careplus.demo', '9000000023', 6, 550, true),

-- ONCOLOGY (2)
('Dr. Deepak Reddy', 'Oncology', 'DM Medical Oncology', 'deepak.onco@careplus.demo', '9000000024', 13, 900, true),
('Dr. Pooja Menon', 'Oncology', 'MD Oncology', 'pooja.onco@careplus.demo', '9000000025', 7, 750, true),

-- UROLOGY (2)
('Dr. Manoj Pillai', 'Urology', 'MCh Urology', 'manoj.uro@careplus.demo', '9000000026', 12, 700, true),
('Dr. Shalini Roy', 'Urology', 'MS, MCh Urology', 'shalini.uro@careplus.demo', '9000000027', 6, 600, true),

-- GASTROENTEROLOGY (2)
('Dr. Ashwin Kumar', 'Gastroenterology', 'DM Gastroenterology', 'ashwin.gastro@careplus.demo', '9000000028', 14, 750, true),
('Dr. Ritu Sharma', 'Gastroenterology', 'DM Gastroenterology', 'ritu.gastro@careplus.demo', '9000000029', 8, 650, true),

-- PULMONOLOGY (2)
('Dr. Bala Murugan', 'Pulmonology', 'MD Pulmonary Medicine', 'bala.pulmo@careplus.demo', '9000000030', 10, 600, true),
('Dr. Swetha Paul', 'Pulmonology', 'MD Pulmonary Medicine', 'swetha.pulmo@careplus.demo', '9000000031', 5, 500, true),

-- NEPHROLOGY (2)
('Dr. Gokul Raj', 'Nephrology', 'DM Nephrology', 'gokul.nephro@careplus.demo', '9000000032', 12, 700, true),
('Dr. Tanya Das', 'Nephrology', 'DM Nephrology', 'tanya.nephro@careplus.demo', '9000000033', 6, 600, true),

-- DENTISTRY (2)
('Dr. Sahana R', 'Dentistry', 'BDS, MDS', 'sahana.dental@careplus.demo', '9000000034', 8, 400, true),
('Dr. Pranav Kumar', 'Dentistry', 'BDS, MDS', 'pranav.dental@careplus.demo', '9000000035', 5, 350, true),

-- ENDOCRINOLOGY (2)
('Dr. Vidhya S', 'Endocrinology', 'DM Endocrinology', 'vidhya.endo@careplus.demo', '9000000036', 10, 650, true),
('Dr. Akhil Thomas', 'Endocrinology', 'DM Endocrinology', 'akhil.endo@careplus.demo', '9000000037', 6, 550, true),

-- RHEUMATOLOGY (2)
('Dr. Rekha Nair', 'Rheumatology', 'MD, DM Rheumatology', 'rekha.rheuma@careplus.demo', '9000000038', 9, 650, true),
('Dr. Joseph Mathew', 'Rheumatology', 'MD Rheumatology', 'joseph.rheuma@careplus.demo', '9000000039', 5, 550, true),

-- EMERGENCY & TRAUMA CARE (2)
('Dr. Hari Prasad', 'Emergency & Trauma Care', 'MD Emergency Medicine', 'hari.emergency@careplus.demo', '9000000040', 11, 600, true),
('Dr. Monica George', 'Emergency & Trauma Care', 'MD Emergency Medicine', 'monica.emergency@careplus.demo', '9000000041', 6, 500, true),

-- PHYSIOTHERAPY & REHABILITATION (2)
('Dr. Abinaya K', 'Physiotherapy & Rehabilitation', 'MPT Orthopedics', 'abinaya.physio@careplus.demo', '9000000042', 8, 400, true),
('Dr. Rohit Das', 'Physiotherapy & Rehabilitation', 'MPT Neurology', 'rohit.physio@careplus.demo', '9000000043', 5, 350, true),

-- RADIOLOGY & IMAGING (2)
('Dr. Sandeep Rao', 'Radiology & Imaging', 'MD Radiology', 'sandeep.radio@careplus.demo', '9000000044', 12, 650, true),
('Dr. Nandhini M', 'Radiology & Imaging', 'MD Radiology', 'nandhini.radio@careplus.demo', '9000000045', 6, 550, true),

-- DIETETICS & NUTRITION (2)
('Dr. Aarthi S', 'Dietetics & Nutrition', 'MSc Clinical Nutrition', 'aarthi.nutrition@careplus.demo', '9000000046', 7, 350, true),
('Dr. Rahul Das', 'Dietetics & Nutrition', 'MSc Dietetics', 'rahul.nutrition@careplus.demo', '9000000047', 4, 300, true),

-- GENERAL SURGERY (2)
('Dr. Prakash N', 'General Surgery', 'MS General Surgery', 'prakash.surgery@careplus.demo', '9000000048', 13, 750, true),
('Dr. Meena Raj', 'General Surgery', 'MS General Surgery', 'meena.surgery@careplus.demo', '9000000049', 7, 650, true),

-- NEUROSURGERY (2)
('Dr. Aravind Kumar', 'Neurosurgery', 'MCh Neurosurgery', 'aravind.neuro.surgery@careplus.demo', '9000000050', 14, 1000, true),
('Dr. Swathi Rao', 'Neurosurgery', 'MCh Neurosurgery', 'swathi.neuro.surgery@careplus.demo', '9000000051', 7, 850, true),

-- PLASTIC & RECONSTRUCTIVE SURGERY (2)
('Dr. Nitin Raj', 'Plastic & Reconstructive Surgery', 'MCh Plastic Surgery', 'nitin.plastic@careplus.demo', '9000000052', 10, 900, true),
('Dr. Roshni Paul', 'Plastic & Reconstructive Surgery', 'MCh Plastic Surgery', 'roshni.plastic@careplus.demo', '9000000053', 5, 750, true),

-- ANAESTHESIOLOGY (2)
('Dr. Senthil Kumar', 'Anaesthesiology', 'MD Anaesthesiology', 'senthil.anaesthesia@careplus.demo', '9000000054', 12, 600, true),
('Dr. Neha Kapoor', 'Anaesthesiology', 'MD Anaesthesiology', 'neha.anaesthesia@careplus.demo', '9000000055', 6, 500, true);