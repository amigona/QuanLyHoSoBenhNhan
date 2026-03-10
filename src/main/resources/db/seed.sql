-- =====================================================
-- SEED DATA FOR QUAN LY HO SO BENH NHAN
-- =====================================================
USE quanlyhosobenhnhan;
-- =====================================================
-- MODULE AUTH - ROLES, PERMISSIONS, USERS
-- =====================================================
-- Roles
INSERT INTO roles (code, name, description)
VALUES (
        'ADMIN',
        'Quản trị viên',
        'Quản lý toàn bộ hệ thống'
    ),
    ('DOCTOR', 'Bác sĩ', 'Khám và điều trị bệnh nhân'),
    (
        'NURSE',
        'Y tá',
        'Hỗ trợ bác sĩ và chăm sóc bệnh nhân'
    ),
    (
        'RECEPTIONIST',
        'Lễ tân',
        'Tiếp nhận bệnh nhân và quản lý lịch hẹn'
    ),
    (
        'PHARMACIST',
        'Dược sĩ',
        'Quản lý thuốc và phát thuốc'
    );
-- Permissions
INSERT INTO permissions (code, name, description)
VALUES (
        'USER_VIEW',
        'Xem người dùng',
        'Xem danh sách người dùng'
    ),
    (
        'USER_CREATE',
        'Tạo người dùng',
        'Tạo mới người dùng'
    ),
    (
        'USER_EDIT',
        'Sửa người dùng',
        'Chỉnh sửa thông tin người dùng'
    ),
    (
        'USER_DELETE',
        'Xóa người dùng',
        'Xóa người dùng'
    ),
    (
        'ROLE_VIEW',
        'Xem vai trò',
        'Xem danh sách vai trò'
    ),
    (
        'ROLE_MANAGE',
        'Quản lý vai trò',
        'Quản lý vai trò và phân quyền'
    ),
    (
        'PATIENT_VIEW',
        'Xem bệnh nhân',
        'Xem thông tin bệnh nhân'
    ),
    (
        'PATIENT_CREATE',
        'Tạo bệnh nhân',
        'Tạo mới bệnh nhân'
    ),
    (
        'PATIENT_EDIT',
        'Sửa bệnh nhân',
        'Chỉnh sửa thông tin bệnh nhân'
    ),
    (
        'PATIENT_DELETE',
        'Xóa bệnh nhân',
        'Xóa thông tin bệnh nhân'
    ),
    (
        'APPOINTMENT_VIEW',
        'Xem lịch hẹn',
        'Xem danh sách lịch hẹn'
    ),
    (
        'APPOINTMENT_CREATE',
        'Tạo lịch hẹn',
        'Tạo mới lịch hẹn'
    ),
    (
        'APPOINTMENT_EDIT',
        'Sửa lịch hẹn',
        'Chỉnh sửa lịch hẹn'
    ),
    (
        'APPOINTMENT_CANCEL',
        'Hủy lịch hẹn',
        'Hủy lịch hẹn'
    ),
    (
        'MEDICAL_RECORD_VIEW',
        'Xem hồ sơ bệnh án',
        'Xem hồ sơ bệnh án'
    ),
    (
        'MEDICAL_RECORD_CREATE',
        'Tạo hồ sơ bệnh án',
        'Tạo mới hồ sơ bệnh án'
    ),
    (
        'MEDICAL_RECORD_EDIT',
        'Sửa hồ sơ bệnh án',
        'Chỉnh sửa hồ sơ bệnh án'
    ),
    (
        'BILLING_VIEW',
        'Xem hóa đơn',
        'Xem thông tin hóa đơn'
    ),
    (
        'BILLING_CREATE',
        'Tạo hóa đơn',
        'Tạo mới hóa đơn'
    ),
    (
        'BILLING_PAY',
        'Thanh toán',
        'Thực hiện thanh toán'
    ),
    (
        'MEDICINE_VIEW',
        'Xem thuốc',
        'Xem danh sách thuốc'
    ),
    ('MEDICINE_CREATE', 'Tạo thuốc', 'Tạo mới thuốc'),
    (
        'MEDICINE_EDIT',
        'Sửa thuốc',
        'Chỉnh sửa thông tin thuốc'
    ),
    ('MEDICINE_DELETE', 'Xóa thuốc', 'Xóa thuốc'),
    (
        'MEDICINE_IMPORT',
        'Nhập thuốc',
        'Nhập thuốc từ nhà cung cấp'
    ),
    (
        'PRESCRIPTION_VIEW',
        'Xem đơn thuốc',
        'Xem đơn thuốc'
    ),
    (
        'PRESCRIPTION_CREATE',
        'Tạo đơn thuốc',
        'Tạo mới đơn thuốc'
    ),
    (
        'PRESCRIPTION_DISPENSE',
        'Phát thuốc',
        'Phát thuốc cho bệnh nhân'
    ),
    (
        'DEPARTMENT_VIEW',
        'Xem khoa',
        'Xem danh sách khoa'
    ),
    ('DEPARTMENT_CREATE', 'Tạo khoa', 'Tạo mới khoa'),
    (
        'DEPARTMENT_EDIT',
        'Sửa khoa',
        'Chỉnh sửa thông tin khoa'
    ),
    (
        'DOCTOR_VIEW',
        'Xem bác sĩ',
        'Xem danh sách bác sĩ'
    ),
    (
        'DOCTOR_MANAGE',
        'Quản lý bác sĩ',
        'Quản lý thông tin bác sĩ'
    ),
    (
        'REPORT_VIEW',
        'Xem báo cáo',
        'Xem các báo cáo thống kê'
    ),
    (
        'SETTINGS_MANAGE',
        'Quản lý cài đặt',
        'Quản lý cấu hình hệ thống'
    );
-- Role-Permission mappings
-- ADMIN gets all permissions
INSERT INTO role_permissions (role_id, permission_id)
SELECT 1,
    id
FROM permissions;
-- DOCTOR permissions
INSERT INTO role_permissions (role_id, permission_id)
VALUES (2, 6),
    (2, 7),
    (2, 9),
    (2, 10),
    (2, 11),
    (2, 13),
    (2, 14),
    (2, 15),
    (2, 16),
    (2, 17),
    (2, 18),
    (2, 19),
    (2, 26),
    (2, 27),
    (2, 29),
    (2, 32);
-- NURSE permissions
INSERT INTO role_permissions (role_id, permission_id)
VALUES (3, 7),
    (3, 11),
    (3, 15),
    (3, 16),
    (3, 18),
    (3, 19),
    (3, 20),
    (3, 26),
    (3, 29);
-- RECEPTIONIST permissions
INSERT INTO role_permissions (role_id, permission_id)
VALUES (4, 1),
    (4, 6),
    (4, 7),
    (4, 8),
    (4, 9),
    (4, 11),
    (4, 12),
    (4, 13),
    (4, 14),
    (4, 18),
    (4, 19),
    (4, 20),
    (4, 30),
    (4, 33);
-- PHARMACIST permissions
INSERT INTO role_permissions (role_id, permission_id)
VALUES (5, 21),
    (5, 22),
    (5, 23),
    (5, 25),
    (5, 26),
    (5, 29);
-- Users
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
        -- (password: admin123)
        'Nguyễn Văn A',
        'admin@hospital.com',
        1,
        1
    ),
    (
        'doctor1',
        '5e884898da28047151d0e56f8dc6292773603d0d6aabbdd62a11ef721d1542d8',
        -- (password: password)
        'Trần Thị B',
        'doctor1@hospital.com',
        2,
        1
    ),
    (
        'doctor2',
        '03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4',
        -- (password: 123)
        'Lê Văn C',
        'doctor2@hospital.com',
        2,
        1
    ),
    (
        'doctor3',
        'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3',
        -- (password: 123456789)
        'Phạm Thị D',
        'doctor3@hospital.com',
        2,
        1
    ),
    (
        'nurse1',
        '6dcd4ce23d88e2ee9568ba546c007c63d9131c1b',
        -- (password: hello)
        'Ngô Văn E',
        'nurse1@hospital.com',
        3,
        1
    ),
    (
        'receptionist1',
        '9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08',
        -- (password: test)
        'Vũ Thị F',
        'receptionist1@hospital.com',
        4,
        1
    ),
    (
        'pharmacist1',
        'ecd71870d1963316a97e3ac3408c9835ad8cf0f3c1bc703527c30265534f75ae',
        -- (password: pharma123)
        'Đặng Văn G',
        'pharmacist1@hospital.com',
        5,
        1
    );
-- =====================================================
-- MODULE ORGANIZATION - DEPARTMENTS, SPECIALIZATIONS, DOCTORS
-- =====================================================
-- Departments
INSERT INTO departments (code, name, description, status)
VALUES (
        'KTDT',
        'Khoa Tiêu hóa',
        'Khoa chuyên điều bệnh về tiêu hóa',
        1
    ),
    (
        'KTMH',
        'Khoa Tim mạch',
        'Khoa chuyên điều trị các bệnh về tim mạch',
        1
    ),
    (
        'KHOA',
        'Khoa Nội khoa',
        'Khoa điều trị các bệnh nội khoa tổng quát',
        1
    ),
    (
        'KHOE',
        'Khoa Ngoại khoa',
        'Khoa phẫu thuật và điều trị ngoại khoa',
        1
    ),
    (
        'KTHO',
        'Khoa Thần kinh',
        'Khoa chuyên điều trị các bệnh về thần kinh',
        1
    ),
    (
        'KDAL',
        'Khoa Da liễu',
        'Khoa điều trị các bệnh về da',
        1
    ),
    (
        'KNOI',
        'Khoa Nhi',
        'Khoa điều trị bệnh cho trẻ em',
        1
    ),
    (
        'KSAN',
        'Khoa Sản',
        'Khoa chuyên sản phụ khoa',
        1
    ),
    (
        'KCQ1',
        'Khoa Cấp cứu',
        'Khoa cấp cứu và hồi sức',
        1
    ),
    (
        'KXNY',
        'Khoa Xét nghiệm',
        'Khoa xét nghiệm chẩn đoán',
        1
    );
-- Specializations
INSERT INTO specializations (department_id, code, name, description, status)
VALUES (
        1,
        'TDT-001',
        'Tiêu hóa tổng quát',
        'Khám và điều trị các bệnh tiêu hóa',
        1
    ),
    (
        1,
        'TDT-002',
        'Gan mật',
        'Chuyên về bệnh gan và mật',
        1
    ),
    (
        2,
        'TMH-001',
        'Tim mạch tổng quát',
        'Khám và điều trị bệnh tim mạch',
        1
    ),
    (
        2,
        'TMH-002',
        'Huyết áp',
        'Chuyên về huyết áp cao',
        1
    ),
    (
        3,
        'NKH-001',
        'Nội tổng quát',
        'Khám nội khoa tổng quát',
        1
    ),
    (
        3,
        'NKH-002',
        'Hô hấp',
        'Chuyên về bệnh hô hấp',
        1
    ),
    (
        4,
        'NKH-003',
        'Ngoại tổng quát',
        'Phẫu thuật tổng quát',
        1
    ),
    (
        4,
        'NKH-004',
        'Ortoped',
        'Chuyên về xương khớp',
        1
    ),
    (
        5,
        'THK-001',
        'Thần kinh tổng quát',
        'Khám và điều trị thần kinh',
        1
    ),
    (
        6,
        'DLB-001',
        'Da liễu tổng quát',
        'Khám và điều trị bệnh da',
        1
    ),
    (
        7,
        'NHI-001',
        'Nhi tổng quát',
        'Khám và điều trị bệnh cho trẻ',
        1
    ),
    (
        8,
        'SANK-001',
        'Sản khoa',
        'Chuyên về sản phụ khoa',
        1
    ),
    (
        9,
        'CCDU-001',
        'Cấp cứu',
        'Cấp cứu và hồi sức',
        1
    ),
    (
        10,
        'XNGH-001',
        'Xét nghiệm tổng quát',
        'Xét nghiệm chẩn đoán',
        1
    );
-- Doctors
INSERT INTO doctors (
        user_id,
        specialization_id,
        license_number,
        status
    )
VALUES (2, 1, 'BS-00001', 1),
    (3, 3, 'BS-00002', 1),
    (4, 5, 'BS-00003', 1);
-- =====================================================
-- MODULE PATIENT - PATIENTS, APPOINTMENTS
-- =====================================================
-- Patients
INSERT INTO patients (
        full_name,
        date_of_birth,
        gender,
        email,
        address,
        status
    )
VALUES (
        'Nguyễn Thị Mai',
        '1985-03-15',
        0,
        'nguyenthimai@email.com',
        '123 Đường Nguyễn Trãi, Quận 1, TP.HCM',
        1
    ),
    (
        'Trần Văn B',
        '1978-07-22',
        1,
        'tranvanb@email.com',
        '456 Đường Lê Lợi, Quận 3, TP.HCM',
        1
    ),
    (
        'Lê Thị C',
        '1990-12-01',
        0,
        'lethic@email.com',
        '789 Đường Pasteur, Quận 5, TP.HCM',
        1
    ),
    (
        'Phạm Văn D',
        '1982-05-30',
        1,
        'phamvand@email.com',
        '321 Đường Điện Biên Phủ, Quận Bình Thạnh, TP.HCM',
        1
    ),
    (
        'Vũ Thị E',
        '1995-09-10',
        0,
        'vuthie@email.com',
        '654 Đường Nguyễn Đình Chiểu, Quận 3, TP.HCM',
        1
    ),
    (
        'Đặng Văn F',
        '1970-02-14',
        1,
        'dangvanf@email.com',
        '987 Đường Lý Thường Kiệt, Quận Tân Bình, TP.HCM',
        1
    ),
    (
        'Ngô Thị G',
        '1988-11-25',
        0,
        'ngothig@email.com',
        '147 Đường Võ Văn Tần, Quận 3, TP.HCM',
        1
    ),
    (
        'Hoàng Văn H',
        '1992-06-18',
        1,
        'hoangvanh@email.com',
        '258 Đường Nguyễn Thị Minh Khai, Quận 1, TP.HCM',
        1
    ),
    (
        'Trương Thị I',
        '1980-04-05',
        0,
        'truongthii@email.com',
        '369 Đường Phạm Hùng, Quận 8, TP.HCM',
        1
    ),
    (
        'Bùi Văn J',
        '1975-08-20',
        1,
        'buivanj@email.com',
        '741 Đường Trần Hưng Đạo, Quận 5, TP.HCM',
        1
    );
-- Appointments
INSERT INTO appointments (
        patient_id,
        doctor_id,
        appointment_time,
        status,
        reason
    )
VALUES (
        1,
        1,
        '2024-12-20 09:00:00',
        1,
        'Đau bụng kinh niên'
    ),
    (2, 2, '2024-12-20 10:00:00', 1, 'Đau ngực trái'),
    (3, 3, '2024-12-20 14:00:00', 1, 'Ho kéo dài'),
    (
        4,
        1,
        '2024-12-21 09:00:00',
        1,
        'Viêm loét dạ dày tá tràng'
    ),
    (5, 2, '2024-12-21 10:30:00', 1, 'Tăng huyết áp'),
    (6, 3, '2024-12-21 15:00:00', 1, 'Viêm phổi'),
    (1, 1, '2024-12-15 09:00:00', 2, 'Tái khám'),
    (2, 2, '2024-12-16 10:00:00', 2, 'Tái khám tim');
-- =====================================================
-- MODULE MEDICAL RECORD
-- =====================================================
-- Medical Records
INSERT INTO medical_records (
        appointment_id,
        patient_id,
        doctor_id,
        created_at
    )
VALUES (7, 1, 1, '2024-12-15 09:30:00'),
    (8, 2, 2, '2024-12-16 10:30:00'),
    (1, 1, 1, '2024-12-20 09:15:00'),
    (2, 2, 2, '2024-12-20 10:15:00'),
    (3, 3, 3, '2024-12-20 14:30:00'),
    (4, 4, 1, '2024-12-21 09:30:00'),
    (5, 5, 2, '2024-12-21 10:45:00'),
    (6, 6, 3, '2024-12-21 15:30:00');
-- Medical Record Symptoms
INSERT INTO medical_record_symptoms (medical_record_id, symptom)
VALUES (1, 'Đau bụng vùng thượng vị'),
    (1, 'Buồn nôn'),
    (1, 'Đầy hơi'),
    (2, 'Đau ngực trái'),
    (2, 'Khó thở'),
    (2, 'Hồi hộp'),
    (3, 'Ho khan'),
    (3, 'Sốt nhẹ'),
    (3, 'Mệt mỏi'),
    (4, 'Đau dạ dày sau ăn'),
    (4, 'Ợ chua'),
    (5, 'Đau đầu'),
    (5, 'Chóng mặt'),
    (6, 'Ho có đờm'),
    (6, 'Sốt cao');
-- Medical Record Diagnoses
INSERT INTO medical_record_diagnoses (medical_record_id, diagnosis)
VALUES (1, 'Viêm dạ dày mạn tính'),
    (2, 'Bệnh mạch vành'),
    (3, 'Viêm phế quản cấp'),
    (4, 'Loét dạ dày tá tràng'),
    (5, 'Tăng huyết áp giai đoạn 2'),
    (6, 'Viêm phổi cấp');
-- =====================================================
-- MODULE BILLING
-- =====================================================
-- Services
INSERT INTO services (service_name, price, description, status)
VALUES (
        'Khám tổng quát',
        50000,
        'Khám sức khỏe tổng quát',
        1
    ),
    (
        'Khám chuyên khoa',
        100000,
        'Khám chuyên khoa theo yêu cầu',
        1
    ),
    (
        'Xét nghiệm máu',
        150000,
        'Xét nghiệm công thức máu',
        1
    ),
    (
        'Xét nghiệm sinh hóa',
        200000,
        'Xét nghiệm sinh hóa máu',
        1
    ),
    ('Siêu âm bụng', 250000, 'Siêu âm ổ bụng', 1),
    ('Siêu âm tim', 300000, 'Siêu âm Doppler tim', 1),
    (
        'Điện tâm đồ (ECG)',
        150000,
        'Ghi điện tim đồ',
        1
    ),
    (
        'Chụp X-quang ngực',
        200000,
        'Chụp X-quang phổi',
        1
    ),
    ('Nội soi dạ dày', 500000, 'Nội soi tiêu hóa', 1),
    ('Tiêm chủng', 100000, 'Tiêm vaccine', 1),
    ('Pha thuốc', 20000, 'Pha thuốc theo đơn', 1),
    ('Băng bó', 50000, 'Băng bó vết thương', 1),
    (
        'Điều trị nội trú/ngày',
        500000,
        'Điều trị nội trú một ngày',
        1
    ),
    ('Tái khám', 30000, 'Khám lại theo yêu cầu', 1);
-- Billing Records
INSERT INTO billing_records (
        medical_record_id,
        total_amount,
        paid_amount,
        status,
        created_at
    )
VALUES (1, 350000, 350000, 1, '2024-12-15 10:00:00'),
    (2, 450000, 0, 0, '2024-12-16 11:00:00'),
    (3, 550000, 0, 0, '2024-12-20 15:00:00'),
    (4, 750000, 0, 0, '2024-12-20 11:00:00'),
    (5, 200000, 0, 0, '2024-12-21 11:00:00'),
    (6, 650000, 0, 0, '2024-12-21 16:00:00'),
    (7, 300000, 0, 0, '2024-12-21 10:00:00'),
    (8, 550000, 0, 0, '2024-12-21 16:30:00');
-- Billing Items
INSERT INTO billing_items (
        service_id,
        billing_record_id,
        item_type,
        item_name,
        price,
        status
    )
VALUES (1, 1, 1, 'Khám chuyên khoa', 100000, 1),
    (3, 1, 3, 'Xét nghiệm máu', 150000, 1),
    (4, 1, 4, 'Xét nghiệm sinh hóa', 100000, 1),
    (1, 2, 1, 'Khám chuyên khoa', 100000, 1),
    (6, 2, 6, 'Siêu âm tim', 300000, 0),
    (7, 2, 7, 'Điện tâm đồ (ECG)', 50000, 1),
    (1, 3, 1, 'Khám chuyên khoa', 100000, 1),
    (3, 3, 3, 'Xét nghiệm máu', 150000, 1),
    (8, 3, 8, 'Chụp X-quang ngực', 200000, 0),
    (11, 3, 11, 'Pha thuốc', 20000, 0),
    (12, 3, 12, 'Băng bó', 50000, 0),
    (1, 4, 1, 'Khám chuyên khoa', 100000, 1),
    (5, 4, 5, 'Siêu âm bụng', 250000, 1),
    (9, 4, 9, 'Nội soi dạ dày', 400000, 0);
-- =====================================================
-- MODULE PHARMACY
-- =====================================================
-- Medicines
INSERT INTO medicines (
        medicine_name,
        unit,
        current_price,
        description,
        status
    )
VALUES (
        'Paracetamol 500mg',
        'Viên',
        500,
        'Thuốc giảm đau, hạ sốt',
        1
    ),
    (
        'Amoxicillin 500mg',
        'Viên',
        1200,
        'Kháng sinh điều trị nhiễm khuẩn',
        1
    ),
    (
        'Ibuprofen 400mg',
        'Viên',
        800,
        'Thuốc giảm đau, kháng viêm',
        1
    ),
    (
        'Metformin 500mg',
        'Viên',
        600,
        'Thuốc điều trị đái tháo đường type 2',
        1
    ),
    (
        'Amlodipin 5mg',
        'Viên',
        1000,
        'Thuốc điều trị tăng huyết áp',
        1
    ),
    (
        'Omeprazole 20mg',
        'Viên',
        1500,
        'Thuốc ức chế bơm proton',
        1
    ),
    (
        'Cetirizine 10mg',
        'Viên',
        700,
        'Thuốc kháng histamin',
        1
    ),
    (
        'Vitamin B-complex',
        'Viên',
        400,
        'Vitamin tổng hợp nhóm B',
        1
    ),
    (
        'Aspirin 81mg',
        'Viên',
        300,
        'Thuốc chống ngưng tập tiểu cầu',
        1
    ),
    (
        'Losartan 50mg',
        'Viên',
        1800,
        'Thuốc điều trị tăng huyết áp',
        1
    ),
    (
        'Gliclazide 80mg',
        'Viên',
        2200,
        'Thuốc điều trị đái tháo đường',
        1
    ),
    (
        'Panadol Extra',
        'Viên',
        1000,
        'Thuốc giảm đau, hạ sốt',
        1
    ),
    (
        'Augmentin 625mg',
        'Viên',
        14000,
        'Kháng sinh phổ rộng',
        1
    ),
    (
        'Mebendazole 100mg',
        'Viên',
        500,
        'Thuốc tẩy giun',
        1
    ),
    (
        'ORS',
        'Gói',
        3000,
        'Dung dịch bù nước điện giải',
        1
    );
-- Diseases
INSERT INTO diseases (code, name, description)
VALUES (
        'J06',
        'Nhiễm khuẩn đường hô hấp cấp',
        'Nhiễm trùng đường hô hấp trên'
    ),
    ('J18', 'Viêm phổi', 'Nhiễm trùng phổi'),
    ('K29', 'Viêm dạ dày', 'Viêm niêm mạc dạ dày'),
    ('K25', 'Loét dạ dày', 'Loét niêm mạc dạ dày'),
    ('I10', 'Tăng huyết áp', 'Huyết áp cao'),
    ('I25', 'Bệnh mạch vành', 'Bệnh tim mạch vành'),
    (
        'J45',
        'Hen suyễn',
        'Bệnh phổi tắc nghẽn mãn tính'
    ),
    (
        'E11',
        'Đái tháo đường type 2',
        'Bệnh tiểu đường type 2'
    ),
    ('L30', 'Viêm da', 'Viêm da dị ứng'),
    ('B01', 'Thủy đậu', 'Bệnh thủy đậu');
-- Disease-Medicines mapping
INSERT INTO disease_medicines (disease_id, medicine_id)
VALUES (1, 2),
    (1, 1),
    (1, 7),
    (2, 2),
    (2, 1),
    (3, 6),
    (3, 1),
    (4, 6),
    (4, 2),
    (5, 5),
    (5, 10),
    (5, 1),
    (6, 9),
    (6, 5),
    (6, 10),
    (8, 4),
    (8, 11),
    (9, 3),
    (9, 7);
-- Suppliers
INSERT INTO suppliers (supplier_name, phone, address)
VALUES (
        'Công ty Dược Phẩm Việt Nam',
        '028-38251234',
        '123 Đường Lê Duẩn, Quận 1, TP.HCM'
    ),
    (
        'Công ty TNHH Dược Phẩm Phúc Minh',
        '028-39451234',
        '456 Đường Nguyễn Trãi, Quận 5, TP.HCM'
    ),
    (
        'Công ty Dược Phẩm Trung ương 2',
        '028-38551234',
        '789 Đường Điện Biên Phủ, Quận Bình Thạnh, TP.HCM'
    ),
    (
        'Công ty CP Dược Phẩm Hà Nội',
        '024-36251234',
        '123 Đường Láng, Đống Đa, Hà Nội'
    ),
    (
        'Công ty Dược Phẩm Sài Gòn',
        '028-38351234',
        '321 Đường Nguyễn Thị Minh Khai, Quận 1, TP.HCM'
    );
-- Import Receipts
INSERT INTO import_receipts (supplier_id, import_date, created_at)
VALUES (1, '2024-11-01', '2024-11-01 09:00:00'),
    (2, '2024-11-15', '2024-11-15 10:30:00'),
    (3, '2024-12-01', '2024-12-01 14:00:00'),
    (1, '2024-12-10', '2024-12-10 08:30:00'),
    (2, '2024-12-15', '2024-12-15 11:00:00');
-- Import Receipt Details
INSERT INTO import_receipt_details (
        import_receipt_id,
        medicine_id,
        batch_number,
        expiry_date,
        quantity,
        import_price
    )
VALUES (1, 1, 'BATCH001', '2026-11-01', 10000, 300),
    (1, 2, 'BATCH001', '2026-11-01', 5000, 800),
    (1, 3, 'BATCH001', '2026-11-01', 8000, 500),
    (1, 4, 'BATCH001', '2026-11-01', 3000, 400),
    (2, 5, 'BATCH002', '2026-11-15', 2000, 700),
    (2, 6, 'BATCH002', '2026-11-15', 4000, 1000),
    (2, 7, 'BATCH002', '2026-11-15', 5000, 400),
    (3, 8, 'BATCH003', '2026-12-01', 6000, 250),
    (3, 9, 'BATCH003', '2026-12-01', 4000, 200),
    (3, 10, 'BATCH003', '2026-12-01', 3000, 1200),
    (3, 11, 'BATCH003', '2026-12-01', 2000, 1500),
    (4, 1, 'BATCH004', '2026-12-10', 15000, 300),
    (4, 2, 'BATCH004', '2026-12-10', 8000, 800),
    (4, 3, 'BATCH004', '2026-12-10', 10000, 500),
    (5, 12, 'BATCH005', '2026-12-15', 5000, 600),
    (5, 13, 'BATCH005', '2026-12-15', 2000, 10000),
    (5, 14, 'BATCH005', '2026-12-15', 10000, 300),
    (5, 15, 'BATCH005', '2026-12-15', 20000, 2000);
-- Medicine Batches
INSERT INTO medicine_batches (
        medicine_id,
        batch_number,
        expiry_date,
        quantity,
        reserved_quantity,
        import_price
    )
VALUES (1, 'BATCH001', '2026-11-01', 10000, 100, 300),
    (2, 'BATCH001', '2026-11-01', 5000, 50, 800),
    (3, 'BATCH001', '2026-11-01', 8000, 20, 500),
    (4, 'BATCH001', '2026-11-01', 3000, 30, 400),
    (5, 'BATCH002', '2026-11-15', 2000, 10, 700),
    (6, 'BATCH002', '2026-11-15', 4000, 40, 1000),
    (7, 'BATCH002', '2026-11-15', 5000, 15, 400),
    (8, 'BATCH003', '2026-12-01', 6000, 0, 250),
    (9, 'BATCH003', '2026-12-01', 4000, 5, 200),
    (10, 'BATCH003', '2026-12-01', 3000, 20, 1200),
    (11, 'BATCH003', '2026-12-01', 2000, 15, 1500),
    (1, 'BATCH004', '2026-12-10', 15000, 0, 300),
    (2, 'BATCH004', '2026-12-10', 8000, 0, 800),
    (3, 'BATCH004', '2026-12-10', 10000, 0, 500),
    (12, 'BATCH005', '2026-12-15', 5000, 0, 600),
    (13, 'BATCH005', '2026-12-15', 2000, 0, 10000),
    (14, 'BATCH005', '2026-12-15', 10000, 0, 300),
    (15, 'BATCH005', '2026-12-15', 20000, 0, 2000);
-- Prescriptions
INSERT INTO prescriptions (
        medical_record_id,
        status,
        created_at,
        expires_at
    )
VALUES (
        1,
        2,
        '2024-12-15 10:30:00',
        '2024-12-18 10:30:00'
    ),
    (
        3,
        1,
        '2024-12-20 15:30:00',
        '2024-12-23 15:30:00'
    ),
    (
        4,
        1,
        '2024-12-20 11:30:00',
        '2024-12-23 11:30:00'
    ),
    (
        5,
        0,
        '2024-12-21 11:00:00',
        '2024-12-24 11:00:00'
    ),
    (
        6,
        1,
        '2024-12-21 16:00:00',
        '2024-12-24 16:00:00'
    );
-- Prescription Details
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
        30,
        500,
        '2 viên/lần, 3 lần/ngày sau ăn',
        'Uống sau khi ăn 30 phút'
    ),
    (
        1,
        6,
        20,
        1500,
        '1 viên/ngày vào buổi sáng',
        'Uống trước ăn 30 phút'
    ),
    (
        2,
        2,
        30,
        1200,
        '1 viên/lần, 3 lần/ngày',
        'Uống sau ăn'
    ),
    (
        2,
        1,
        20,
        500,
        '1 viên/lần khi sốt',
        'Uống khi sốt trên 38.5 độ'
    ),
    (
        3,
        6,
        30,
        1500,
        '1 viên/ngày vào buổi sáng',
        'Uống trước ăn 30 phút'
    ),
    (
        3,
        2,
        21,
        1200,
        '1 viên/lần, 3 lần/ngày',
        'Uống sau ăn'
    ),
    (
        4,
        5,
        30,
        1000,
        '1 viên/ngày vào buổi sáng',
        'Uống vào buổi sáng'
    ),
    (
        4,
        1,
        20,
        500,
        '1 viên/lần khi đau đầu',
        'Uống khi đau đầu'
    ),
    (
        5,
        2,
        30,
        1200,
        '1 viên/lần, 3 lần/ngày',
        'Uống sau ăn'
    ),
    (
        5,
        3,
        20,
        800,
        '1 viên/lần, 2 lần/ngày',
        'Uống sau ăn'
    );
-- =====================================================
-- END OF SEED DATA
-- =====================================================