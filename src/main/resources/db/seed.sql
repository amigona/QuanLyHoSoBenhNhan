-- COMPLETE FIXED SEED.SQL - Matches schema column counts exactly
USE quanlyhosobenhnhan;
-- 1. DELETE in correct FK order
DELETE FROM billing_items;
DELETE FROM billing_records;
DELETE FROM prescription_details;
DELETE FROM prescriptions;
DELETE FROM medical_record_diagnoses;
DELETE FROM medical_record_symptoms;
DELETE FROM medical_records;
DELETE FROM appointments;
DELETE FROM medicine_batches;
DELETE FROM import_receipt_details;
DELETE FROM import_receipts;
DELETE FROM doctors;
DELETE FROM role_permissions;
DELETE FROM users;
DELETE FROM patients;
DELETE FROM specializations;
DELETE FROM departments;
DELETE FROM roles;
DELETE FROM permissions;
DELETE FROM services;
DELETE FROM suppliers;
DELETE FROM medicines;
-- 2. ROLES
INSERT INTO roles (id, code, name, description)
VALUES (1, 'ADMIN', 'Quản trị viên', 'Full access'),
    (
        2,
        'DOCTOR',
        'Bác sĩ',
        'Medical records, appointments'
    ),
    (
        3,
        'RECEPTIONIST',
        'Lễ tân',
        'Patients, appointments'
    ),
    (
        4,
        'PHARMACIST',
        'Dược sĩ',
        'Pharmacy management'
    );
-- 3. PERMISSIONS (MANAGE simplified)
INSERT INTO permissions (
        id,
        code,
        name,
        description,
        component_class,
        display_order
    )
VALUES (
        1,
        'USER_MANAGE',
        'Quản lý user',
        'Full CRUD users',
        'UserGUI',
        1
    ),
    (
        2,
        'ROLE_MANAGE',
        'Quản lý vai trò',
        'Role management',
        'RoleGUI',
        2
    ),
    (
        3,
        'PHARMACY_MANAGE',
        'Quản lý kho thuốc',
        'Pharmacy CRUD',
        'MedicineGUI',
        3
    ),
    (
        4,
        'PATIENT_MANAGE',
        'Quản lý bệnh nhân',
        'Patient CRUD',
        'PatientGUI',
        4
    ),
    (
        9,
        'DEPARTMENT_MANAGE',
        'Quản lý khoa',
        'Department CRUD',
        'DepartmentGUI',
        5
    ),
    (
        10,
        'DOCTOR_MANAGE',
        'Quản lý bác sĩ',
        'Doctor CRUD',
        'DoctorGUI',
        6
    ),
    (
        5,
        'MEDICAL_RECORD_VIEW',
        'Xem hồ sơ bệnh án',
        'View only',
        NULL,
        99
    ),
    (
        6,
        'APPOINTMENT_VIEW',
        'Xem lịch hẹn',
        'View appointments',
        NULL,
        99
    ),
    (
        7,
        'BOOK_APPOINTMENT',
        'Đặt lịch hẹn',
        'Book',
        NULL,
        99
    ),
    (
        8,
        'INVOICE_VIEW',
        'Xem hóa đơn',
        'View invoices',
        NULL,
        99
    ),
    (
        11,
        'DISPENSE_VIEW',
        'Phát thuốc',
        'Dispense',
        NULL,
        99
    ),
    (
        12,
        'REPORT_VIEW',
        'Báo cáo',
        'Reports',
        NULL,
        99
    );
-- 4. ROLE PERMISSIONS
INSERT INTO role_permissions (role_id, permission_id)
VALUES -- ADMIN all
    (1, 1),
    (1, 2),
    (1, 3),
    (1, 4),
    (1, 5),
    (1, 6),
    (1, 7),
    (1, 8),
    (1, 9),
    (1, 10),
    (1, 11),
    (1, 12),
    -- DOCTOR
    (2, 5),
    (2, 6),
    (2, 10),
    (2, 12),
    -- RECEPTIONIST
    (3, 4),
    (3, 6),
    (3, 7),
    (3, 8),
    -- PHARMACIST
    (4, 3),
    (4, 11),
    (4, 12);
-- 5. USERS (password: admin123 hashed)
INSERT INTO users (
        username,
        password_hash,
        full_name,
        email,
        role_id,
        status
    )
VALUES (
        'admin',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'Quản trị viên',
        'admin@hospital.vn',
        1,
        1
    ),
    (
        'doctor1',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'BS. Trần Minh',
        'doctor1@hospital.vn',
        2,
        1
    ),
    (
        'recept1',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'Lễ tân Lan',
        'recept1@hospital.vn',
        3,
        1
    ),
    (
        'pharma1',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'Dược sĩ Hùng',
        'pharma1@hospital.vn',
        4,
        1
    );
-- 6. DEPARTMENTS (10)
INSERT INTO departments (id, code, name, description, status)
VALUES (1, 'KTDT', 'Tiêu hóa', 'Tiêu hóa', 1),
    (2, 'KTMH', 'Tim mạch', 'Tim mạch', 1),
    (3, 'KNOI', 'Nội khoa', 'Nội tổng quát', 1),
    (4, 'KHOE', 'Ngoại khoa', 'Ngoại tổng quát', 1),
    (5, 'KTHO', 'Thần kinh', 'Thần kinh', 1),
    (6, 'KDAL', 'Da liễu', 'Da liễu', 1),
    (7, 'KNHI', 'Nhi khoa', 'Nhi khoa', 1),
    (8, 'KSAN', 'Sản khoa', 'Sản phụ khoa', 1),
    (9, 'KCAP', 'Cấp cứu', 'Cấp cứu', 1),
    (10, 'KXTN', 'Xét nghiệm', 'Xét nghiệm', 1);
-- 7. SPECIALIZATIONS (10)
INSERT INTO specializations (
        department_id,
        id,
        code,
        name,
        description,
        status
    )
VALUES (
        1,
        1,
        'TD001',
        'Tiêu hóa tổng quát',
        'Tiêu hóa',
        1
    ),
    (1, 2, 'TD002', 'Gan mật tụy', 'Gan mật', 1),
    (2, 3, 'TM001', 'Tim mạch tổng quát', 'Tim', 1),
    (2, 4, 'TM002', 'Huyết áp', 'Huyết áp', 1),
    (3, 5, 'NK001', 'Nội tổng quát', 'Nội khoa', 1),
    (3, 6, 'NK002', 'Hô hấp', 'Phổi', 1),
    (
        4,
        7,
        'NK003',
        'Ngoại tổng quát',
        'Ngoại khoa',
        1
    ),
    (
        4,
        8,
        'NK004',
        'Chấn thương chỉnh hình',
        'Xương khớp',
        1
    ),
    (5, 9, 'TH001', 'Thần kinh', 'Não', 1),
    (6, 10, 'DL001', 'Da liễu', 'Da', 1);
-- 8. DOCTORS (8) - user_id from users
INSERT INTO doctors (
        id,
        user_id,
        specialization_id,
        license_number,
        status
    )
VALUES (1, 2, 1, 'BS001', 1),
    (2, 2, 2, 'BS002', 1),
    (3, 2, 3, 'BS003', 1),
    (4, 2, 4, 'BS004', 1),
    (5, 2, 5, 'BS005', 1),
    (6, 2, 6, 'BS006', 1),
    (7, 2, 7, 'BS007', 1),
    (8, 2, 8, 'BS008', 1);
-- 9. PATIENTS (10)
INSERT INTO patients (
        id,
        full_name,
        date_of_birth,
        gender,
        email,
        phone,
        address,
        status
    )
VALUES (
        1,
        'Nguyễn Văn A',
        '1990-01-01',
        1,
        'a@email.com',
        '123456789',
        '123 ABC',
        1
    ),
    (
        2,
        'Trần Thị B',
        '1985-05-15',
        0,
        'b@email.com',
        '987654321',
        '456 DEF',
        1
    ),
    (
        3,
        'Lê Văn C',
        '1992-03-20',
        1,
        'c@email.com',
        '111222333',
        '789 GHI',
        1
    ),
    (
        4,
        'Phạm Thị D',
        '1978-08-10',
        0,
        'd@email.com',
        '444555666',
        '321 JKL',
        1
    ),
    (
        5,
        'Hoàng Văn E',
        '1988-12-25',
        1,
        'e@email.com',
        '777888999',
        '654 MNO',
        1
    ),
    (
        6,
        'Ngô Thị F',
        '1995-02-14',
        0,
        'f@email.com',
        '222333444',
        '987 PQR',
        1
    ),
    (
        7,
        'Vũ Văn G',
        '1980-07-07',
        1,
        'g@email.com',
        '555666777',
        '147 STU',
        1
    ),
    (
        8,
        'Đặng Thị H',
        '1993-11-11',
        0,
        'h@email.com',
        '888999000',
        '258 VWX',
        1
    ),
    (
        9,
        'Bùi Văn I',
        '1982-04-04',
        1,
        'i@email.com',
        '333444555',
        '369 YZA',
        1
    ),
    (
        10,
        'Trương Thị K',
        '1991-09-09',
        0,
        'k@email.com',
        '666777888',
        '741 BCD',
        1
    );
DELETE FROM suppliers;
INSERT INTO suppliers (supplier_name, phone, address)
VALUES (
        'Công ty Dược phẩm ABC',
        '0123456789',
        '123 Đường Láng, Hà Nội'
    ),
    (
        'Nhà thuốc XYZ',
        '0987654321',
        '456 Nguyễn Trãi, TP.HCM'
    ),
    (
        'Cty Thuốc Đông y DEF',
        '0111222333',
        '789 Hai Bà Trưng, Đà Nẵng'
    ),
    (
        'Pharma GHI Ltd',
        '0999888777',
        '147 Lê Lợi, Cần Thơ'
    ),
    (
        'Dược phẩm Việt Nam',
        '0222333444',
        '258 Trần Hưng Đạo, Nha Trang'
    );