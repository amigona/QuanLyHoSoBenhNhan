-- =====================================================
-- RESET (tùy chọn nếu cần seed lại sạch)
-- =====================================================
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE invoice_items;
TRUNCATE TABLE invoices;
TRUNCATE TABLE prescription_items;
TRUNCATE TABLE prescriptions;
TRUNCATE TABLE medical_record_symptoms;
TRUNCATE TABLE medical_record_diseases;
TRUNCATE TABLE medical_records;
TRUNCATE TABLE disease_symptoms;
TRUNCATE TABLE diseases;
TRUNCATE TABLE symptoms;
TRUNCATE TABLE appointments;
TRUNCATE TABLE medicine_batches;
TRUNCATE TABLE medicines;
TRUNCATE TABLE suppliers;
TRUNCATE TABLE patients;
TRUNCATE TABLE doctors;
TRUNCATE TABLE departments;
TRUNCATE TABLE user_roles;
TRUNCATE TABLE role_permissions;
TRUNCATE TABLE permissions;
TRUNCATE TABLE users;
TRUNCATE TABLE roles;
SET FOREIGN_KEY_CHECKS = 1;
-- =====================================================
-- ROLES
-- =====================================================
INSERT INTO roles (id, role_name, description)
VALUES (1, 'ADMIN', 'Quản trị hệ thống'),
    (2, 'DOCTOR', 'Bác sĩ'),
    (3, 'RECEPTIONIST', 'Lễ tân'),
    (4, 'PHARMACIST', 'Dược sĩ');
-- =====================================================
-- PERMISSIONS
-- =====================================================
INSERT INTO permissions (permission_code, description)
VALUES ('PATIENT_MANAGE', 'Quản lý bệnh nhân'),
    ('MEDICAL_RECORD_MANAGE', 'Quản lý hồ sơ bệnh án'),
    ('APPOINTMENT_MANAGE', 'Quản lý lịch khám'),
    ('MEDICINE_MANAGE', 'Quản lý thuốc'),
    ('PRESCRIPTION_MANAGE', 'Quản lý đơn thuốc'),
    ('INVOICE_MANAGE', 'Quản lý hóa đơn'),
    ('USER_MANAGE', 'Quản lý người dùng'),
    ('ROLE_MANAGE', 'Quản lý vai trò'),
    ('PERMISSION_MANAGE', 'Quản lý quyền');
-- =====================================================
-- ROLE PERMISSIONS
-- =====================================================
-- ADMIN full quyền
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id,
    p.id
FROM roles r
    JOIN permissions p
WHERE r.role_name = 'ADMIN';
-- DOCTOR
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id,
    p.id
FROM roles r
    JOIN permissions p
WHERE r.role_name = 'DOCTOR'
    AND p.permission_code IN (
        'PATIENT_MANAGE',
        'MEDICAL_RECORD_MANAGE',
        'APPOINTMENT_MANAGE',
        'PRESCRIPTION_MANAGE'
    );
-- RECEPTIONIST
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id,
    p.id
FROM roles r
    JOIN permissions p
WHERE r.role_name = 'RECEPTIONIST'
    AND p.permission_code IN (
        'PATIENT_MANAGE',
        'APPOINTMENT_MANAGE',
        'INVOICE_MANAGE'
    );
-- PHARMACIST
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id,
    p.id
FROM roles r
    JOIN permissions p
WHERE r.role_name = 'PHARMACIST'
    AND p.permission_code IN ('MEDICINE_MANAGE', 'PRESCRIPTION_MANAGE');
-- =====================================================
-- USERS
-- =====================================================
INSERT INTO users (username, password_hash)
VALUES (
        'admin',
        '$2a$10$7EqJtq98hPqEX7fNZaFWoO5u7F5QW7hq3n0OeGztqKq7Y5d3F5e7K'
    ),
    (
        'doctor_account',
        '$2a$10$7EqJtq98hPqEX7fNZaFWoO5u7F5QW7hq3n0OeGztqKq7Y5d3F5e7K'
    ),
    (
        'reception_account',
        '$2a$10$7EqJtq98hPqEX7fNZaFWoO5u7F5QW7hq3n0OeGztqKq7Y5d3F5e7K'
    ),
    (
        'pharma_account',
        '$2a$10$7EqJtq98hPqEX7fNZaFWoO5u7F5QW7hq3n0OeGztqKq7Y5d3F5e7K'
    );
-- USER ROLES
INSERT INTO user_roles (user_id, role_id)
SELECT u.id,
    r.id
FROM users u
    JOIN roles r
WHERE (
        u.username = 'admin'
        AND r.role_name = 'ADMIN'
    )
    OR (
        u.username = 'doctor_account'
        AND r.role_name = 'DOCTOR'
    )
    OR (
        u.username = 'reception_account'
        AND r.role_name = 'RECEPTIONIST'
    )
    OR (
        u.username = 'pharma_account'
        AND r.role_name = 'PHARMACIST'
    );
-- =====================================================
-- DEPARTMENTS
-- =====================================================
INSERT INTO departments (department_name)
VALUES ('Nội tổng quát'),
    ('Ngoại tổng quát'),
    ('Tim mạch'),
    ('Chấn thương chỉnh hình'),
    ('Hô hấp');
-- =====================================================
-- DOCTORS
-- =====================================================
INSERT INTO doctors (doctor_name, department_id, specialization)
VALUES ('Nguyễn Văn An', 1, 'Tim mạch can thiệp'),
    ('Trần Minh Hoàng', 2, 'Tiêu hóa'),
    ('Lê Quốc Bảo', 3, 'Phẫu thuật tổng quát'),
    ('Phạm Đức Thịnh', 4, 'Chấn thương'),
    ('Hoàng Gia Huy', 5, 'Hô hấp chuyên sâu');
-- =====================================================
-- PATIENTS
-- =====================================================
INSERT INTO patients (
        patient_name,
        date_of_birth,
        gender,
        phone,
        address,
        status
    )
VALUES (
        'Patient 1',
        '1985-02-10',
        'MALE',
        '0901000001',
        'Nha Trang',
        'ACTIVE'
    ),
    (
        'Patient 2',
        '1992-07-15',
        'FEMALE',
        '0901000002',
        'Cam Ranh',
        'ACTIVE'
    ),
    (
        'Patient 3',
        '1978-11-21',
        'MALE',
        '0901000003',
        'Diên Khánh',
        'INACTIVE'
    ),
    (
        'Patient 4',
        '2000-03-01',
        'FEMALE',
        '0901000004',
        'Nha Trang',
        'ACTIVE'
    );
-- =====================================================
-- APPOINTMENTS
-- =====================================================
INSERT INTO appointments (patient_id, doctor_id, requested_time, status)
VALUES (1, 2, NOW(), 'CONFIRMED'),
    (4, 1, DATE_ADD(NOW(), INTERVAL 1 DAY), 'PENDING');
-- =====================================================
-- SYMPTOMS
-- =====================================================
INSERT INTO symptoms (symptom_name)
VALUES ('Sốt'),
    ('Ho'),
    ('Đau đầu'),
    ('Khó thở');
-- =====================================================
-- DISEASES
-- =====================================================
INSERT INTO diseases (disease_name, description)
VALUES ('Viêm phổi', 'Nhiễm trùng phổi'),
    ('Cảm cúm', 'Bệnh truyền nhiễm do virus');
-- DISEASE_SYMPTOMS
INSERT INTO disease_symptoms (disease_id, symptom_id)
VALUES (1, 1),
    (1, 4),
    (2, 1),
    (2, 2),
    (2, 3);
-- =====================================================
-- MEDICAL RECORDS
-- =====================================================
INSERT INTO medical_records (patient_id, doctor_id, diagnosis, status)
VALUES (1, 2, 'Nghi ngờ viêm phổi', 'OPEN'),
    (4, 1, 'Cảm cúm thông thường', 'OPEN');
-- MEDICAL_RECORD_SYMPTOMS
INSERT INTO medical_record_symptoms (medical_record_id, symptom_id)
VALUES (1, 1),
    (1, 4),
    (2, 1),
    (2, 2);
-- =====================================================
-- SUPPLIERS
-- =====================================================
INSERT INTO suppliers (supplier_name, phone, address)
VALUES ('Công ty Dược A', '0909999991', 'TP HCM'),
    ('Công ty Dược B', '0909999992', 'Hà Nội');
-- =====================================================
-- MEDICINES
-- =====================================================
INSERT INTO medicines (medicine_name, unit, price, status)
VALUES ('Paracetamol', 'Viên', 2000, 'ACTIVE'),
    ('Amoxicillin', 'Viên', 5000, 'ACTIVE'),
    ('Ibuprofen', 'Viên', 3000, 'ACTIVE');
-- MEDICINE_BATCHES
INSERT INTO medicine_batches (
        medicine_id,
        supplier_id,
        quantity,
        expiration_date
    )
VALUES (1, 1, 1000, '2027-01-01'),
    (2, 1, 500, '2027-06-01'),
    (3, 2, 800, '2027-08-01');
-- =====================================================
-- PRESCRIPTIONS
-- =====================================================
INSERT INTO prescriptions (medical_record_id, created_at)
VALUES (1, NOW()),
    (2, NOW());
-- PRESCRIPTION_ITEMS
INSERT INTO prescription_items (prescription_id, medicine_id, quantity, price)
VALUES (1, 1, 10, 2000),
    (1, 2, 5, 5000),
    (2, 3, 7, 3000);
-- =====================================================
-- INVOICES
-- =====================================================
INSERT INTO invoices (patient_id, total_amount, status)
VALUES (1, 45000, 'PAID'),
    (4, 21000, 'UNPAID');
-- INVOICE_ITEMS
INSERT INTO invoice_items (invoice_id, description, amount)
VALUES (1, 'Thuốc theo đơn', 45000),
    (2, 'Thuốc theo đơn', 21000);
-- =====================================================
-- END SEED
-- =====================================================