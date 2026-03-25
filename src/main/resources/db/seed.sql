USE quanlyhosobenhnhan;
SET FOREIGN_KEY_CHECKS = 0;
DELETE FROM invoice_items;
DELETE FROM invoices;
DELETE FROM prescription_details;
DELETE FROM prescriptions;
DELETE FROM medical_record_diagnoses;
DELETE FROM medical_record_symptoms;
DELETE FROM medical_records;
DELETE FROM appointments;
DELETE FROM doctor_work_schedules;
DELETE FROM doctors;
DELETE FROM import_receipt_details;
DELETE FROM import_receipts;
DELETE FROM medicine_batches;
DELETE FROM suppliers;
DELETE FROM medicines;
DELETE FROM patients;
DELETE FROM specializations;
DELETE FROM departments;
DELETE FROM users;
DELETE FROM role_permissions;
DELETE FROM permissions;
DELETE FROM roles;
DELETE FROM services;
ALTER TABLE roles AUTO_INCREMENT = 1;
ALTER TABLE permissions AUTO_INCREMENT = 1;
ALTER TABLE users AUTO_INCREMENT = 1;
ALTER TABLE departments AUTO_INCREMENT = 1;
ALTER TABLE specializations AUTO_INCREMENT = 1;
ALTER TABLE doctors AUTO_INCREMENT = 1;
ALTER TABLE doctor_work_schedules AUTO_INCREMENT = 1;
ALTER TABLE patients AUTO_INCREMENT = 1;
ALTER TABLE appointments AUTO_INCREMENT = 1;
ALTER TABLE medical_records AUTO_INCREMENT = 1;
ALTER TABLE medical_record_symptoms AUTO_INCREMENT = 1;
ALTER TABLE medical_record_diagnoses AUTO_INCREMENT = 1;
ALTER TABLE services AUTO_INCREMENT = 1;
ALTER TABLE invoices AUTO_INCREMENT = 1;
ALTER TABLE invoice_items AUTO_INCREMENT = 1;
ALTER TABLE medicines AUTO_INCREMENT = 1;
ALTER TABLE suppliers AUTO_INCREMENT = 1;
ALTER TABLE import_receipts AUTO_INCREMENT = 1;
ALTER TABLE import_receipt_details AUTO_INCREMENT = 1;
ALTER TABLE medicine_batches AUTO_INCREMENT = 1;
ALTER TABLE prescriptions AUTO_INCREMENT = 1;
ALTER TABLE prescription_details AUTO_INCREMENT = 1;
SET FOREIGN_KEY_CHECKS = 1;
INSERT INTO roles (id, code, name, description)
VALUES (
        1,
        'ADMIN',
        'Quản trị viên',
        'Toàn quyền hệ thống'
    ),
    (
        2,
        'DOCTOR',
        'Bác sĩ',
        'Khám bệnh và lập hồ sơ bệnh án'
    ),
    (
        3,
        'RECEPTIONIST',
        'Lễ tân',
        'Tiếp nhận bệnh nhân và đặt lịch'
    ),
    (
        4,
        'PHARMACIST',
        'Dược sĩ',
        'Quản lý thuốc và phát thuốc'
    );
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
        'Quản lý người dùng',
        'Thêm, sửa, khóa tài khoản',
        'UserGUI',
        1
    ),
    (
        2,
        'ROLE_MANAGE',
        'Quản lý vai trò',
        'Phân quyền và gán quyền',
        'RoleGUI',
        2
    ),
    (
        3,
        'DEPARTMENT_MANAGE',
        'Quản lý khoa',
        'Quản lý khoa phòng',
        'DepartmentGUI',
        3
    ),
    (
        4,
        'DOCTOR_MANAGE',
        'Quản lý bác sĩ',
        'Quản lý hồ sơ bác sĩ',
        'DoctorGUI',
        4
    ),
    (
        5,
        'PATIENT_MANAGE',
        'Quản lý bệnh nhân',
        'Quản lý thông tin bệnh nhân',
        'PatientGUI',
        5
    ),
    (
        6,
        'APPOINTMENT_MANAGE',
        'Quản lý lịch hẹn',
        'Đặt và cập nhật lịch hẹn',
        'AppointmentGUI',
        6
    ),
    (
        7,
        'MEDICAL_RECORD_MANAGE',
        'Quản lý hồ sơ bệnh án',
        'Tạo và cập nhật hồ sơ khám',
        'MedicalRecordGUI',
        7
    ),
    (
        8,
        'SERVICE_MANAGE',
        'Quản lý dịch vụ',
        'Quản lý danh mục dịch vụ',
        'ServiceGUI',
        8
    ),
    (
        9,
        'INVOICE_MANAGE',
        'Quản lý hóa đơn',
        'Tạo và cập nhật thanh toán',
        'InvoiceGUI',
        9
    ),
    (
        10,
        'MEDICINE_MANAGE',
        'Quản lý thuốc',
        'Quản lý danh mục thuốc',
        'MedicineGUI',
        10
    ),
    (
        11,
        'INVENTORY_MANAGE',
        'Quản lý nhập kho',
        'Quản lý phiếu nhập và lô thuốc',
        'InventoryGUI',
        11
    ),
    (
        12,
        'PRESCRIPTION_MANAGE',
        'Quản lý toa thuốc',
        'Tạo và phát thuốc theo toa',
        'PrescriptionGUI',
        12
    ),
    (
        13,
        'DOCTORSCHEDULE_MANAGE',
        'Quản lý lịch làm việc',
        'Quản lý lịch làm việc của bác sĩ',
        'DoctorScheduleGUI',
        13
    );
INSERT INTO role_permissions (role_id, permission_id)
VALUES (1, 1),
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
    (1, 13),
    (2, 6),
    (2, 7),
    (2, 12),
    (2, 13),
    (3, 5),
    (3, 6),
    (3, 9),
    (4, 10),
    (4, 11),
    (4, 12),
    (4, 13);
-- Raw password for seeded users: admin123
-- admin / doctor.minh / doctor.ha / doctor.phuc / doctor.linh / doctor.son / doctor.trang / reception.lan / pharmacy.hung
INSERT INTO users (
        id,
        username,
        password_hash,
        full_name,
        email,
        role_id,
        status
    )
VALUES (
        1,
        'admin',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'Nguyễn Quản Trị',
        'admin@hospital.vn',
        1,
        1
    ),
    (
        2,
        'doctor.minh',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'BS. Trần Minh',
        'minh.tran@hospital.vn',
        2,
        1
    ),
    (
        3,
        'doctor.ha',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'BS. Lê Thu Hà',
        'ha.le@hospital.vn',
        2,
        1
    ),
    (
        4,
        'doctor.phuc',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'BS. Nguyễn Đức Phúc',
        'phuc.nguyen@hospital.vn',
        2,
        1
    ),
    (
        5,
        'doctor.linh',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'BS. Phạm Khánh Linh',
        'linh.pham@hospital.vn',
        2,
        1
    ),
    (
        6,
        'doctor.son',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'BS. Vũ Hoàng Sơn',
        'son.vu@hospital.vn',
        2,
        1
    ),
    (
        7,
        'doctor.trang',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'BS. Đặng Hải Trang',
        'trang.dang@hospital.vn',
        2,
        1
    ),
    (
        8,
        'reception.lan',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'Lễ tân Nguyễn Lan',
        'lan.nguyen@hospital.vn',
        3,
        1
    ),
    (
        9,
        'pharmacy.hung',
        '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        'Dược sĩ Phạm Hùng',
        'hung.pham@hospital.vn',
        4,
        1
    );
INSERT INTO departments (id, code, name, description, status)
VALUES (
        1,
        'NOI',
        'Nội khoa',
        'Khám và điều trị các bệnh nội khoa',
        1
    ),
    (
        2,
        'TM',
        'Tim mạch',
        'Khám chuyên sâu bệnh lý tim mạch',
        1
    ),
    (
        3,
        'TH',
        'Tiêu hóa',
        'Khám và điều trị bệnh lý tiêu hóa',
        1
    ),
    (
        4,
        'NHI',
        'Nhi khoa',
        'Chăm sóc sức khỏe trẻ em',
        1
    ),
    (
        5,
        'DL',
        'Da liễu',
        'Khám và điều trị bệnh lý da liễu',
        1
    ),
    (
        6,
        'XN',
        'Xét nghiệm',
        'Cận lâm sàng và xét nghiệm',
        1
    );
INSERT INTO specializations (
        id,
        department_id,
        code,
        name,
        description,
        status
    )
VALUES (
        1,
        1,
        'NOI-TQ',
        'Nội tổng quát',
        'Khám nội tổng quát cho người lớn',
        1
    ),
    (
        2,
        2,
        'TM-CM',
        'Tim mạch can thiệp',
        'Theo dõi và điều trị bệnh tim mạch',
        1
    ),
    (
        3,
        3,
        'TH-DD',
        'Tiêu hóa dạ dày',
        'Bệnh lý dạ dày và thực quản',
        1
    ),
    (
        4,
        4,
        'NHI-HH',
        'Nhi hô hấp',
        'Bệnh hô hấp ở trẻ em',
        1
    ),
    (
        5,
        5,
        'DL-TQ',
        'Da liễu tổng quát',
        'Khám da liễu tổng quát',
        1
    ),
    (
        6,
        1,
        'NOI-HH',
        'Nội hô hấp',
        'Khám bệnh lý phổi và hô hấp',
        1
    );
INSERT INTO doctors (
        id,
        user_id,
        specialization_id,
        license_number,
        status
    )
VALUES (1, 2, 1, 'VN-BS-0001', 1),
    (2, 3, 2, 'VN-BS-0002', 1),
    (3, 4, 3, 'VN-BS-0003', 1),
    (4, 5, 4, 'VN-BS-0004', 1),
    (5, 6, 5, 'VN-BS-0005', 1),
    (6, 7, 6, 'VN-BS-0006', 1);
INSERT INTO doctor_work_schedules (id, doctor_id, work_date, shift, is_available)
VALUES (1, 1, CURDATE(), 'MORNING', 1),
    (2, 1, CURDATE(), 'AFTERNOON', 1),
    (3, 1, DATE_ADD(CURDATE(), INTERVAL 1 DAY), 'MORNING', 1),
    (4, 2, CURDATE(), 'MORNING', 1),
    (5, 2, DATE_ADD(CURDATE(), INTERVAL 1 DAY), 'AFTERNOON', 1),
    (6, 3, DATE_ADD(CURDATE(), INTERVAL 2 DAY), 'AFTERNOON', 1),
    (7, 4, CURDATE(), 'MORNING', 1),
    (8, 5, CURDATE(), 'AFTERNOON', 1),
    (9, 6, DATE_ADD(CURDATE(), INTERVAL 1 DAY), 'MORNING', 1);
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
        'Nguyễn Văn An',
        '1992-03-12',
        0,
        'an.nguyen@gmail.com',
        '0901000001',
        '12 Lê Lợi, Quận 1, TP.HCM',
        1
    ),
    (
        2,
        'Trần Thị Bình',
        '1987-07-22',
        1,
        'binh.tran@gmail.com',
        '0901000002',
        '45 Võ Thị Sáu, Quận 3, TP.HCM',
        1
    ),
    (
        3,
        'Lê Minh Châu',
        '2001-11-05',
        1,
        'chau.le@gmail.com',
        '0901000003',
        '89 Điện Biên Phủ, Bình Thạnh, TP.HCM',
        1
    ),
    (
        4,
        'Phạm Quốc Dũng',
        '1979-01-18',
        0,
        'dung.pham@gmail.com',
        '0901000004',
        '102 Nguyễn Trãi, Quận 5, TP.HCM',
        1
    ),
    (
        5,
        'Võ Ngọc Em',
        '1995-09-30',
        1,
        'em.vo@gmail.com',
        '0901000005',
        '15 Phan Xích Long, Phú Nhuận, TP.HCM',
        1
    ),
    (
        6,
        'Bùi Gia Hân',
        '2016-12-14',
        1,
        'han.bui@gmail.com',
        '0901000006',
        '77 Lạc Long Quân, Tân Bình, TP.HCM',
        1
    ),
    (
        7,
        'Đặng Hữu Khang',
        '1984-05-09',
        0,
        'khang.dang@gmail.com',
        '0901000007',
        '39 Phạm Văn Đồng, Gò Vấp, TP.HCM',
        1
    ),
    (
        8,
        'Ngô Thảo Ly',
        '1998-04-17',
        1,
        'ly.ngo@gmail.com',
        '0901000008',
        '8 Hoàng Sa, Quận 1, TP.HCM',
        1
    ),
    (
        9,
        'Trương Hoài Nam',
        '1968-08-25',
        0,
        'nam.truong@gmail.com',
        '0901000009',
        '220 Cộng Hòa, Tân Bình, TP.HCM',
        1
    ),
    (
        10,
        'Phan Khánh Vy',
        '1990-02-11',
        1,
        'vy.phan@gmail.com',
        '0901000010',
        '56 Nguyễn Oanh, Gò Vấp, TP.HCM',
        1
    );
INSERT INTO appointments (
        id,
        patient_id,
        doctor_id,
        appointment_date,
        shift,
        slot_number,
        appointment_time,
        status,
        reason
    )
VALUES (
        1,
        1,
        1,
        '2026-03-10',
        'MORNING',
        1,
        '2026-03-10 08:00:00',
        2,
        'Khám đau đầu và mệt mỏi kéo dài'
    ),
    (
        2,
        2,
        2,
        '2026-03-10',
        'MORNING',
        3,
        '2026-03-10 09:30:00',
        2,
        'Tái khám tăng huyết áp'
    ),
    (
        3,
        3,
        3,
        '2026-03-11',
        'MORNING',
        4,
        '2026-03-11 10:00:00',
        2,
        'Đau dạ dày, đầy hơi'
    ),
    (
        4,
        4,
        6,
        '2026-03-11',
        'AFTERNOON',
        1,
        '2026-03-11 14:00:00',
        2,
        'Ho kéo dài hơn 1 tuần'
    ),
    (
        5,
        5,
        5,
        '2026-03-12',
        'MORNING',
        2,
        '2026-03-12 08:30:00',
        2,
        'Nổi mẩn đỏ, ngứa da'
    ),
    (
        6,
        6,
        4,
        '2026-03-18',
        'MORNING',
        2,
        '2026-03-18 08:45:00',
        1,
        'Khám viêm họng cho trẻ'
    ),
    (
        7,
        7,
        1,
        '2026-03-19',
        'MORNING',
        4,
        '2026-03-19 10:15:00',
        1,
        'Khám sức khỏe tổng quát'
    ),
    (
        8,
        8,
        2,
        '2026-03-15',
        'AFTERNOON',
        3,
        '2026-03-15 15:00:00',
        3,
        'Bệnh nhân bận, xin hủy lịch'
    ),
    (
        9,
        9,
        2,
        '2026-03-14',
        'MORNING',
        2,
        '2026-03-14 08:45:00',
        4,
        'Không đến khám theo lịch'
    ),
    (
        10,
        10,
        3,
        '2026-03-20',
        'AFTERNOON',
        1,
        '2026-03-20 13:30:00',
        1,
        'Đau bụng âm ỉ sau ăn'
    );
INSERT INTO medical_records (
        id,
        appointment_id,
        patient_id,
        doctor_id,
        created_at
    )
VALUES (1, 1, 1, 1, '2026-03-10 08:35:00'),
    (2, 2, 2, 2, '2026-03-10 10:05:00'),
    (3, 3, 3, 3, '2026-03-11 10:40:00'),
    (4, 4, 4, 6, '2026-03-11 14:30:00'),
    (5, 5, 5, 5, '2026-03-12 09:05:00');
INSERT INTO medical_record_symptoms (medical_record_id, symptom)
VALUES (1, 'Đau đầu âm ỉ vùng trán'),
    (1, 'Mệt mỏi, khó tập trung'),
    (2, 'Hồi hộp và đau đầu nhẹ'),
    (2, 'Huyết áp đo tại nhà tăng cao'),
    (3, 'Đau thượng vị sau ăn'),
    (3, 'Ợ hơi và đầy bụng'),
    (4, 'Ho khan về đêm'),
    (4, 'Khó thở nhẹ khi gắng sức'),
    (5, 'Nổi mẩn đỏ vùng cánh tay'),
    (5, 'Ngứa tăng về chiều');
INSERT INTO medical_record_diagnoses (medical_record_id, diagnosis)
VALUES (1, 'Rối loạn tiền đình mức độ nhẹ'),
    (2, 'Tăng huyết áp độ 1'),
    (3, 'Viêm dạ dày cấp'),
    (4, 'Viêm phế quản cấp'),
    (5, 'Viêm da dị ứng');
INSERT INTO services (id, service_name, price, description, status)
VALUES (
        1,
        'Khám nội tổng quát',
        150000.00,
        'Khám lâm sàng tổng quát cho người lớn',
        1
    ),
    (
        2,
        'Khám tim mạch',
        250000.00,
        'Khám chuyên khoa tim mạch',
        1
    ),
    (
        3,
        'Khám tiêu hóa',
        220000.00,
        'Khám chuyên khoa tiêu hóa',
        1
    ),
    (
        4,
        'Khám nhi',
        180000.00,
        'Khám chuyên khoa nhi',
        1
    ),
    (
        5,
        'Khám da liễu',
        200000.00,
        'Khám chuyên khoa da liễu',
        1
    ),
    (
        6,
        'Xét nghiệm máu cơ bản',
        120000.00,
        'Công thức máu và sinh hóa cơ bản',
        1
    ),
    (
        7,
        'Điện tim ECG',
        180000.00,
        'Ghi điện tim 12 chuyển đạo',
        1
    ),
    (
        8,
        'Nội soi dạ dày',
        850000.00,
        'Nội soi chẩn đoán dạ dày',
        1
    );
INSERT INTO invoices (
        id,
        medical_record_id,
        total_amount,
        paid_amount,
        status,
        created_at
    )
VALUES (
        1,
        1,
        270000.00,
        270000.00,
        1,
        '2026-03-10 08:50:00'
    ),
    (
        2,
        2,
        430000.00,
        430000.00,
        1,
        '2026-03-10 10:20:00'
    ),
    (
        3,
        3,
        1070000.00,
        500000.00,
        0,
        '2026-03-11 11:00:00'
    ),
    (4, 4, 270000.00, 0.00, 0, '2026-03-11 14:45:00'),
    (
        5,
        5,
        320000.00,
        320000.00,
        1,
        '2026-03-12 09:20:00'
    );
INSERT INTO invoice_items (
        service_id,
        invoice_id,
        item_type,
        item_name,
        price,
        status
    )
VALUES (1, 1, 1, 'Khám nội tổng quát', 150000.00, 1),
    (6, 1, 2, 'Xét nghiệm máu cơ bản', 120000.00, 1),
    (2, 2, 1, 'Khám tim mạch', 250000.00, 1),
    (7, 2, 2, 'Điện tim ECG', 180000.00, 1),
    (3, 3, 1, 'Khám tiêu hóa', 220000.00, 1),
    (8, 3, 2, 'Nội soi dạ dày', 850000.00, 0),
    (1, 4, 1, 'Khám nội tổng quát', 150000.00, 1),
    (6, 4, 2, 'Xét nghiệm máu cơ bản', 120000.00, 0),
    (5, 5, 1, 'Khám da liễu', 200000.00, 1),
    (6, 5, 2, 'Xét nghiệm máu cơ bản', 120000.00, 1);
INSERT INTO medicines (
        id,
        medicine_name,
        unit,
        current_price,
        description,
        status
    )
VALUES (
        1,
        'Paracetamol 500mg',
        'Viên',
        1500.00,
        'Giảm đau, hạ sốt',
        1
    ),
    (
        2,
        'Omeprazole 20mg',
        'Viên',
        2500.00,
        'Giảm tiết acid dạ dày',
        1
    ),
    (
        3,
        'Amoxicillin 500mg',
        'Viên',
        3500.00,
        'Kháng sinh nhóm penicillin',
        1
    ),
    (
        4,
        'Cetirizine 10mg',
        'Viên',
        2000.00,
        'Chống dị ứng',
        1
    ),
    (
        5,
        'Salbutamol 2mg',
        'Viên',
        1800.00,
        'Giãn phế quản',
        1
    ),
    (
        6,
        'Amlodipine 5mg',
        'Viên',
        2200.00,
        'Điều trị tăng huyết áp',
        1
    ),
    (
        7,
        'Vitamin C 500mg',
        'Viên',
        1200.00,
        'Bổ sung vitamin C',
        1
    ),
    (
        8,
        'Clorpheniramine 4mg',
        'Viên',
        1000.00,
        'Kháng histamine',
        1
    ),
    (
        9,
        'Kem bôi Hydrocortisone',
        'Tuýp',
        28000.00,
        'Giảm viêm và ngứa da',
        1
    ),
    (
        10,
        'Men tiêu hóa',
        'Gói',
        3000.00,
        'Hỗ trợ tiêu hóa',
        1
    ),
    (
        11,
        'Ibuprofen 400mg',
        'Viên',
        2200.00,
        'Giảm đau, kháng viêm',
        1
    ),
    (
        12,
        'Metformin 500mg',
        'Viên',
        1800.00,
        'Hỗ trợ điều trị đái tháo đường type 2',
        1
    ),
    (
        13,
        'Losartan 50mg',
        'Viên',
        2600.00,
        'Điều trị tăng huyết áp',
        1
    ),
    (
        14,
        'Natri Clorid 0.9%',
        'Chai',
        12000.00,
        'Dung dịch rửa và bù dịch',
        1
    ),
    (
        15,
        'Diclofenac gel',
        'Tuýp',
        45000.00,
        'Gel bôi giảm đau cơ xương khớp',
        1
    );
INSERT INTO suppliers (id, supplier_name, phone, address)
VALUES (
        1,
        'Công ty Dược phẩm An Khang',
        '02873000001',
        '120 Nguyễn Đình Chiểu, Quận 3, TP.HCM'
    ),
    (
        2,
        'Phân phối Y tế Minh Tâm',
        '02873000002',
        '58 Trần Hưng Đạo, Quận 1, TP.HCM'
    ),
    (
        3,
        'Nhà thuốc Sài Gòn Pharma',
        '02873000003',
        '240 Lý Thường Kiệt, Quận 10, TP.HCM'
    ),
    (
        4,
        'Công ty Thiết bị và Dược Việt',
        '02873000004',
        '15 Quang Trung, Gò Vấp, TP.HCM'
    );
INSERT INTO import_receipts (id, supplier_id, import_date, created_at)
VALUES (1, 1, '2026-03-01', '2026-03-01 09:00:00'),
    (2, 2, '2026-03-05', '2026-03-05 10:15:00'),
    (3, 3, '2026-03-08', '2026-03-08 14:30:00'),
    (4, 4, '2026-03-12', '2026-03-12 11:00:00');
INSERT INTO import_receipt_details (
        import_receipt_id,
        medicine_id,
        batch_number,
        expiry_date,
        quantity,
        import_price
    )
VALUES (1, 1, 'PARA-260301', '2028-03-01', 1000, 900.00),
    (1, 2, 'OME-260301', '2028-03-01', 600, 1600.00),
    (1, 6, 'AMLO-260301', '2028-03-01', 500, 1400.00),
    (1, 11, 'IBU-260301', '2028-02-28', 750, 1500.00),
    (2, 3, 'AMOX-260305', '2027-12-31', 700, 2400.00),
    (2, 5, 'SALB-260305', '2027-11-30', 400, 1100.00),
    (2, 7, 'VITC-260305', '2028-01-31', 800, 700.00),
    (2, 12, 'MET-260305', '2028-01-31', 900, 1200.00),
    (3, 4, 'CETI-260308', '2027-10-15', 650, 1200.00),
    (3, 8, 'CLOR-260308', '2027-10-15', 500, 650.00),
    (3, 10, 'MEN-260308', '2027-12-15', 450, 1800.00),
    (3, 13, 'LOS-260308', '2028-03-31', 650, 1700.00),
    (
        4,
        9,
        'HYDRO-260312',
        '2027-09-30',
        300,
        18000.00
    ),
    (4, 1, 'PARA-260312', '2028-04-30', 800, 950.00),
    (4, 2, 'OME-260312', '2028-05-31', 500, 1650.00),
    (4, 14, 'NACL-260312', '2027-12-31', 200, 8000.00),
    (
        4,
        15,
        'DICLO-260312',
        '2028-06-30',
        280,
        32000.00
    );
INSERT INTO medicine_batches (
        medicine_id,
        batch_number,
        quantity,
        reserved_quantity,
        import_price,
        created_at,
        expiry_date
    )
VALUES (
        1,
        'PARA-260301',
        1000,
        0,
        900.00,
        '2026-03-01 09:15:00',
        '2028-03-01'
    ),
    (
        2,
        'OME-260301',
        600,
        90,
        1600.00,
        '2026-03-01 09:15:00',
        '2028-03-01'
    ),
    (
        6,
        'AMLO-260301',
        500,
        30,
        1400.00,
        '2026-03-01 09:15:00',
        '2028-03-01'
    ),
    (
        11,
        'IBU-260301',
        750,
        0,
        1500.00,
        '2026-03-01 09:15:00',
        '2028-02-28'
    ),
    (
        3,
        'AMOX-260305',
        700,
        0,
        2400.00,
        '2026-03-05 10:30:00',
        '2027-12-31'
    ),
    (
        5,
        'SALB-260305',
        400,
        20,
        1100.00,
        '2026-03-05 10:30:00',
        '2027-11-30'
    ),
    (
        7,
        'VITC-260305',
        800,
        0,
        700.00,
        '2026-03-05 10:30:00',
        '2028-01-31'
    ),
    (
        12,
        'MET-260305',
        900,
        60,
        1200.00,
        '2026-03-05 10:30:00',
        '2028-01-31'
    ),
    (
        4,
        'CETI-260308',
        650,
        10,
        1200.00,
        '2026-03-08 14:45:00',
        '2027-10-15'
    ),
    (
        8,
        'CLOR-260308',
        500,
        0,
        650.00,
        '2026-03-08 14:45:00',
        '2027-10-15'
    ),
    (
        10,
        'MEN-260308',
        450,
        15,
        1800.00,
        '2026-03-08 14:45:00',
        '2027-12-15'
    ),
    (
        13,
        'LOS-260308',
        650,
        45,
        1700.00,
        '2026-03-08 14:45:00',
        '2028-03-31'
    ),
    (
        9,
        'HYDRO-260312',
        300,
        12,
        18000.00,
        '2026-03-12 11:15:00',
        '2027-09-30'
    ),
    (
        1,
        'PARA-260312',
        800,
        40,
        950.00,
        '2026-03-12 11:15:00',
        '2028-04-30'
    ),
    (
        2,
        'OME-260312',
        500,
        40,
        1650.00,
        '2026-03-12 11:15:00',
        '2028-05-31'
    ),
    (
        14,
        'NACL-260312',
        200,
        5,
        8000.00,
        '2026-03-12 11:15:00',
        '2027-12-31'
    ),
    (
        15,
        'DICLO-260312',
        280,
        8,
        32000.00,
        '2026-03-12 11:15:00',
        '2028-06-30'
    );
INSERT INTO prescriptions (
        id,
        medical_record_id,
        status,
        created_at,
        expires_at
    )
VALUES (
        1,
        1,
        2,
        '2026-03-10 08:40:00',
        '2026-03-13 08:40:00'
    ),
    (
        2,
        2,
        1,
        '2026-03-10 10:10:00',
        '2026-03-13 10:10:00'
    ),
    (
        3,
        3,
        1,
        '2026-03-11 10:45:00',
        '2026-03-14 10:45:00'
    ),
    (
        4,
        4,
        0,
        '2026-03-11 14:35:00',
        '2026-03-14 14:35:00'
    ),
    (
        5,
        5,
        2,
        '2026-03-12 09:10:00',
        '2026-03-15 09:10:00'
    );
INSERT INTO prescription_details (
        prescription_id,
        medicine_id,
        quantity,
        price,
        dosage,
        instruction
    )
VALUES (
        1,
        1,
        10,
        1500.00,
        '1 viên/lần, ngày 2 lần',
        'Uống sau ăn sáng và tối'
    ),
    (
        1,
        7,
        10,
        1200.00,
        '1 viên/lần, ngày 1 lần',
        'Uống sau bữa sáng'
    ),
    (
        2,
        6,
        30,
        2200.00,
        '1 viên/lần, ngày 1 lần',
        'Uống vào buổi sáng, tái khám sau 2 tuần'
    ),
    (
        3,
        2,
        14,
        2500.00,
        '1 viên/lần, ngày 2 lần',
        'Uống trước ăn 30 phút'
    ),
    (
        3,
        10,
        10,
        3000.00,
        '1 gói/lần, ngày 2 lần',
        'Pha với nước ấm sau ăn'
    ),
    (
        4,
        3,
        14,
        3500.00,
        '1 viên/lần, ngày 2 lần',
        'Uống sau ăn, dùng đủ liều'
    ),
    (
        4,
        5,
        10,
        1800.00,
        '1 viên/lần, ngày 2 lần',
        'Dùng khi ho hoặc khò khè'
    ),
    (
        5,
        4,
        10,
        2000.00,
        '1 viên/lần, ngày 1 lần',
        'Uống buổi tối'
    ),
    (
        5,
        9,
        1,
        28000.00,
        'Bôi 2 lần/ngày',
        'Bôi lớp mỏng vào vùng da tổn thương'
    );
