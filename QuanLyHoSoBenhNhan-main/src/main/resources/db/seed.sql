-- ================================
-- ROLES
-- ================================
INSERT INTO roles (code,name,description) VALUES
('ADMIN','Administrator','Quản trị hệ thống'),
('DOCTOR','Doctor','Bác sĩ'),
('RECEPTION','Receptionist','Lễ tân'),
('PHARMACIST','Pharmacist','Nhà thuốc');

-- ================================
-- PERMISSIONS
-- ================================
INSERT INTO permissions (code,name,description) VALUES
('USER_VIEW','View users','Xem người dùng'),
('USER_CREATE','Create users','Tạo người dùng'),
('PATIENT_VIEW','View patients','Xem bệnh nhân'),
('PATIENT_CREATE','Create patient','Thêm bệnh nhân'),
('APPOINTMENT_VIEW','View appointments','Xem lịch khám'),
('APPOINTMENT_CREATE','Create appointment','Tạo lịch khám');

-- ================================
-- ROLE PERMISSIONS
-- ================================
INSERT INTO role_permissions (role_id,permission_id) VALUES
(1,1),(1,2),(1,3),(1,4),(1,5),(1,6),
(2,3),(2,5),
(3,3),(3,4),(3,5),(3,6);

-- ================================
-- USERS
-- ================================
INSERT INTO users (username,password_hash,full_name,email,role_id,status) VALUES
('admin','123456','System Admin','admin@hospital.com',1,1),
('doctor1','123456','Dr Nguyễn Văn A','doctor1@hospital.com',2,1),
('reception1','123456','Lễ tân 1','reception@hospital.com',3,1);

-- ================================
-- DEPARTMENTS
-- ================================
INSERT INTO departments (code,name,description,status) VALUES
('CARD','Tim mạch','Khoa tim mạch',1),
('NEURO','Thần kinh','Khoa thần kinh',1),
('ORTHO','Chấn thương chỉnh hình','Khoa xương khớp',1);

-- ================================
-- SPECIALIZATIONS
-- ================================
INSERT INTO specializations (department_id,code,name,description,status) VALUES
(1,'CARD01','Bác sĩ tim mạch','Chuyên khoa tim',1),
(2,'NEURO01','Bác sĩ thần kinh','Chuyên khoa thần kinh',1),
(3,'ORTHO01','Bác sĩ chỉnh hình','Chuyên khoa xương',1);

-- ================================
-- DOCTORS
-- ================================
INSERT INTO doctors (user_id,specialization_id,license_number,status) VALUES
(2,1,'LIC001',1);

-- ================================
-- PATIENTS
-- ================================
INSERT INTO patients (full_name,date_of_birth,gender,email,phone,address,status) VALUES
('Trần Văn B','1990-05-10',1,'b@gmail.com','0901111111','TPHCM',1),
('Nguyễn Thị C','1995-03-12',0,'c@gmail.com','0902222222','Hà Nội',1);

-- ================================
-- APPOINTMENTS
-- ================================
INSERT INTO appointments (patient_id,doctor_id,appointment_time,status,reason) VALUES
(1,1,'2026-03-20 08:00:00',1,'Đau ngực'),
(2,1,'2026-03-20 09:00:00',1,'Đau đầu');

-- ================================
-- MEDICAL RECORDS
-- ================================
INSERT INTO medical_records (appointment_id,patient_id,doctor_id) VALUES
(1,1,1),
(2,2,1);

-- ================================
-- SYMPTOMS
-- ================================
INSERT INTO medical_record_symptoms (medical_record_id,symptom) VALUES
(1,'Đau ngực'),
(2,'Đau đầu');

-- ================================
-- DIAGNOSIS
-- ================================
INSERT INTO medical_record_diagnoses (medical_record_id,diagnosis) VALUES
(1,'Thiếu máu cơ tim'),
(2,'Đau nửa đầu');

-- ================================
-- SERVICES
-- ================================
INSERT INTO services (service_name,price,description,status) VALUES
('Khám tổng quát',100000,'Khám bệnh cơ bản',1),
('Xét nghiệm máu',200000,'Blood test',1);

-- ================================
-- BILLING
-- ================================
INSERT INTO billing_records (medical_record_id,total_amount,paid_amount,status) VALUES
(1,100000,100000,1),
(2,200000,0,0);

INSERT INTO billing_items (service_id,billing_record_id,item_type,price,status) VALUES
(1,1,1,100000,1),
(2,2,1,200000,1);

-- ================================
-- MEDICINES
-- ================================
INSERT INTO medicines (medicine_name,unit,current_price,description,status) VALUES
('Paracetamol','Viên',2000,'Giảm đau hạ sốt',1),
('Amoxicillin','Viên',3000,'Kháng sinh',1);

-- ================================
-- SUPPLIERS
-- ================================
INSERT INTO suppliers (supplier_name,phone,address) VALUES
('Công ty dược A','0909999999','TPHCM');

-- ================================
-- IMPORT RECEIPTS
-- ================================
INSERT INTO import_receipts (supplier_id,import_date) VALUES
(1,'2026-03-01');

INSERT INTO import_receipt_details
(import_receipt_id,medicine_id,batch_number,expiry_date,quantity,import_price)
VALUES
(1,1,'BATCH001','2027-01-01',1000,1000);

-- ================================
-- MEDICINE BATCHES
-- ================================
INSERT INTO medicine_batches
(medicine_id,batch_number,quantity,reserved_quantity,import_price,expiry_date)
VALUES
(1,'BATCH001',1000,0,1000,'2027-01-01');

-- ================================
-- PRESCRIPTIONS
-- ================================
INSERT INTO prescriptions (medical_record_id,status) VALUES
(1,1);

INSERT INTO prescription_details
(prescription_id,medicine_id,quantity,price,dosage,instruction)
VALUES
(1,1,10,2000,'2 lần/ngày','Sau ăn');