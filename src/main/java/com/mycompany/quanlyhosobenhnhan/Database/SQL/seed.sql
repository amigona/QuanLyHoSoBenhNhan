/* ==================== INSERT DATA (MẪU) ==================== */
INSERT INTO roles (
        role_name,
        description,
        is_system,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'ADMIN',
        'Quản trị viên hệ thống',
        TRUE,
        NOW(),
        NOW(),
        FALSE
    ),
    ('DOCTOR', 'Bác sĩ', TRUE, NOW(), NOW(), FALSE),
    ('STAFF', 'Nhân viên', TRUE, NOW(), NOW(), FALSE),
    (
        'PHARMACIST',
        'Dược sĩ',
        TRUE,
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO permissions (
        permission_code,
        description,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'USER_MANAGE',
        'Quản lý người dùng',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'PATIENT_VIEW',
        'Xem bệnh nhân',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'PATIENT_CREATE',
        'Tạo bệnh nhân',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'PATIENT_UPDATE',
        'Cập nhật bệnh nhân',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'MEDICAL_RECORD_CREATE',
        'Tạo hồ sơ bệnh án',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'MEDICAL_RECORD_VIEW',
        'Xem hồ sơ bệnh án',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'INVOICE_CREATE',
        'Tạo hóa đơn',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'MEDICINE_MANAGE',
        'Quản lý thuốc',
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id,
    p.id
FROM roles r,
    permissions p
WHERE r.role_name = 'ADMIN';
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id,
    p.id
FROM roles r
    JOIN permissions p ON p.permission_code IN (
        'PATIENT_VIEW',
        'MEDICAL_RECORD_CREATE',
        'MEDICAL_RECORD_VIEW'
    )
WHERE r.role_name = 'DOCTOR';
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id,
    p.id
FROM roles r
    JOIN permissions p ON p.permission_code IN (
        'PATIENT_VIEW',
        'PATIENT_CREATE',
        'PATIENT_UPDATE',
        'INVOICE_CREATE'
    )
WHERE r.role_name = 'STAFF';
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id,
    p.id
FROM roles r
    JOIN permissions p ON p.permission_code IN ('MEDICINE_MANAGE')
WHERE r.role_name = 'PHARMACIST';
INSERT INTO users (
        username,
        password,
        role_id,
        is_active,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'admin',
        'admin123',
        (
            SELECT id
            FROM roles
            WHERE role_name = 'ADMIN'
        ),
        TRUE,
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'doctor1',
        'doctor123',
        (
            SELECT id
            FROM roles
            WHERE role_name = 'DOCTOR'
        ),
        TRUE,
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'staff1',
        'staff123',
        (
            SELECT id
            FROM roles
            WHERE role_name = 'STAFF'
        ),
        TRUE,
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'pharmacist1',
        'pharma123',
        (
            SELECT id
            FROM roles
            WHERE role_name = 'PHARMACIST'
        ),
        TRUE,
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO departments (
        department_name,
        description,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'Khoa Nội',
        'Khoa Nội tổng hợp',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Khoa Ngoại',
        'Khoa Ngoại tổng hợp',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Khoa Dược',
        'Khoa Dược phẩm',
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO specializations (
        specialization_name,
        department_id,
        description,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'Tim mạch',
        (
            SELECT id
            FROM departments
            WHERE department_name = 'Khoa Nội'
        ),
        'Bệnh tim mạch',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Thần kinh',
        (
            SELECT id
            FROM departments
            WHERE department_name = 'Khoa Nội'
        ),
        'Bệnh thần kinh',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Ngoại tổng quát',
        (
            SELECT id
            FROM departments
            WHERE department_name = 'Khoa Ngoại'
        ),
        'Phẫu thuật ngoại khoa tổng quát',
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO staffs (
        user_id,
        staff_name,
        phone,
        email,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        (
            SELECT id
            FROM users
            WHERE username = 'staff1'
        ),
        'Nguyen Van Staff',
        '0901111111',
        'staff@example.com',
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO doctors (
        doctor_name,
        specialization_id,
        phone,
        email,
        user_id,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'Dr. Nguyen Van Bac Si',
        (
            SELECT id
            FROM specializations
            WHERE specialization_name = 'Tim mạch'
        ),
        '0902222222',
        'doctor@example.com',
        (
            SELECT id
            FROM users
            WHERE username = 'doctor1'
        ),
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO patients (
        patient_name,
        date_of_birth,
        gender,
        phone,
        address,
        status,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'Nguyen Van A',
        '1995-05-10',
        'MALE',
        '0903333333',
        'HCM',
        'ACTIVE',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Tran Thi B',
        '1998-08-20',
        'FEMALE',
        '0904444444',
        'HCM',
        'ACTIVE',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Le Van C',
        '2000-12-01',
        'MALE',
        '0905555555',
        'HCM',
        'ACTIVE',
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO diseases (
        disease_name,
        description,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'Tăng huyết áp',
        'Huyết áp cao',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Đái tháo đường',
        'Rối loạn đường huyết',
        NOW(),
        NOW(),
        FALSE
    ),
    ('Cúm', 'Bệnh cúm', NOW(), NOW(), FALSE);
INSERT INTO services (
        service_name,
        price,
        description,
        is_active,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'Khám tổng quát',
        200000.00,
        'Khám sức khỏe tổng quát',
        TRUE,
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Xét nghiệm máu',
        150000.00,
        'Phân tích máu',
        TRUE,
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Điện tâm đồ',
        300000.00,
        'Điện tâm đồ',
        TRUE,
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO suppliers (
        supplier_name,
        phone,
        address,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'Nhà cung cấp A',
        '0909999991',
        'TP.HCM',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Nhà cung cấp B',
        '0909999992',
        'TP.HCM',
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO medicines (
        medicine_name,
        unit,
        price,
        expiration_date,
        supplier_id,
        status,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        'Paracetamol',
        'Viên',
        5000.00,
        '2025-12-31',
        (
            SELECT id
            FROM suppliers
            WHERE supplier_name = 'Nhà cung cấp A'
        ),
        'AVAILABLE',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Amoxicillin',
        'Viêm nang',
        15000.00,
        '2025-10-15',
        (
            SELECT id
            FROM suppliers
            WHERE supplier_name = 'Nhà cung cấp B'
        ),
        'AVAILABLE',
        NOW(),
        NOW(),
        FALSE
    ),
    (
        'Vitamin C',
        'Viên',
        3000.00,
        '2026-01-01',
        (
            SELECT id
            FROM suppliers
            WHERE supplier_name = 'Nhà cung cấp A'
        ),
        'AVAILABLE',
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO inventories (
        medicine_id,
        quantity_in_stock,
        last_updated,
        created_at,
        updated_at,
        is_deleted
    )
VALUES (
        (
            SELECT id
            FROM medicines
            WHERE medicine_name = 'Paracetamol'
        ),
        100,
        NOW(),
        NOW(),
        NOW(),
        FALSE
    ),
    (
        (
            SELECT id
            FROM medicines
            WHERE medicine_name = 'Amoxicillin'
        ),
        50,
        NOW(),
        NOW(),
        NOW(),
        FALSE
    );
INSERT INTO appointments (
        patient_id,
        doctor_id,
        requested_time,
        confirmed_time,
        status,
        note,
        created_at
    )
VALUES (
        (
            SELECT id
            FROM patients
            WHERE patient_name = 'Nguyen Van A'
        ),
        (
            SELECT id
            FROM doctors
            WHERE doctor_name = 'Dr. Nguyen Van Bac Si'
        ),
        '2026-01-27 09:00:00',
        '2026-01-27 09:00:00',
        'ACCEPTED',
        'Khám tim mạch định kỳ',
        NOW()
    ),
    (
        (
            SELECT id
            FROM patients
            WHERE patient_name = 'Tran Thi B'
        ),
        (
            SELECT id
            FROM doctors
            WHERE doctor_name = 'Dr. Nguyen Van Bac Si'
        ),
        '2026-01-28 10:00:00',
        NULL,
        'PENDING',
        'Khám sức khỏe tổng quát',
        NOW()
    );
INSERT INTO medical_records (
        patient_id,
        appointment_id,
        doctor_id,
        visit_date,
        symptoms_note,
        diagnosis_note,
        status,
        created_at
    )
VALUES (
        (
            SELECT id
            FROM patients
            WHERE patient_name = 'Nguyen Van A'
        ),
        (
            SELECT id
            FROM appointments
            WHERE note = 'Khám tim mạch định kỳ'
        ),
        (
            SELECT id
            FROM doctors
            WHERE doctor_name = 'Dr. Nguyen Van Bac Si'
        ),
        '2026-01-27 09:00:00',
        'Đau ngực, mệt mỏi',
        'Tăng huyết áp nhẹ',
        'COMPLETED',
        NOW()
    );
INSERT INTO medical_record_diseases (
        record_id,
        disease_id,
        note
    )
VALUES (
        (
            SELECT id
            FROM medical_records
            WHERE diagnosis_note = 'Tăng huyết áp nhẹ'
        ),
        (
            SELECT id
            FROM diseases
            WHERE disease_name = 'Tăng huyết áp'
        ),
        'Cần theo dõi huyết áp hàng tuần'
    );
INSERT INTO prescriptions (
        record_id,
        created_at,
        note,
        is_deleted
    )
VALUES (
        (
            SELECT id
            FROM medical_records
            WHERE diagnosis_note = 'Tăng huyết áp nhẹ'
        ),
        NOW(),
        'Thuốc hạ huyết áp',
        FALSE
    );
INSERT INTO prescription_details (
        prescription_id,
        medicine_id,
        quantity,
        dosage,
        usage_instruction
    )
VALUES (
        (
            SELECT id
            FROM prescriptions
            WHERE note = 'Thuốc hạ huyết áp'
        ),
        (
            SELECT id
            FROM medicines
            WHERE medicine_name = 'Paracetamol'
        ),
        30,
        '1 viên/lần',
        'Uống 2 lần/ngày sau ăn'
    );
INSERT INTO invoices (
        record_id,
        service_total,
        medicine_total,
        total_amount,
        payment_status,
        created_at,
        is_deleted
    )
VALUES (
        (
            SELECT id
            FROM medical_records
            WHERE diagnosis_note = 'Tăng huyết áp nhẹ'
        ),
        200000.00,
        150000.00,
        350000.00,
        'PAID',
        NOW(),
        FALSE
    );
INSERT INTO medical_record_services (
        record_id,
        service_id,
        quantity,
        price
    )
VALUES (
        (
            SELECT id
            FROM medical_records
            WHERE diagnosis_note = 'Tăng huyết áp nhẹ'
        ),
        (
            SELECT id
            FROM services
            WHERE service_name = 'Khám tổng quát'
        ),
        1,
        200000.00
    );