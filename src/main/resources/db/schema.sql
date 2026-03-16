CREATE DATABASE IF NOT EXISTS quanlyhosobenhnhan;
USE quanlyhosobenhnhan;
-- =====================================================
-- MODULE AUTH
-- =====================================================
CREATE TABLE roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME
);
CREATE TABLE permissions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME
);
CREATE TABLE role_permissions (
    role_id INT NOT NULL,
    permission_id INT NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_role_permissions_role FOREIGN KEY (role_id) REFERENCES roles(id),
    CONSTRAINT fk_role_permissions_permission FOREIGN KEY (permission_id) REFERENCES permissions(id)
);
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) UNIQUE,
    role_id INT NOT NULL,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME,
    CONSTRAINT fk_user_role FOREIGN KEY (role_id) REFERENCES roles(id)
);
CREATE INDEX idx_role_permissions_permission ON role_permissions(permission_id);
CREATE INDEX idx_user_role ON users(role_id);
CREATE INDEX idx_user_deleted ON users(deleted_at);
-- =====================================================
-- MODULE ORGANIZATION
-- =====================================================
CREATE TABLE departments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME
);
CREATE INDEX idx_department_deleted ON departments(deleted_at);
CREATE TABLE specializations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    department_id INT NOT NULL,
    code VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME,
    CONSTRAINT fk_specialization_department FOREIGN KEY (department_id) REFERENCES departments(id)
);
CREATE INDEX idx_specialization_department ON specializations(department_id);
CREATE TABLE doctors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    specialization_id INT NOT NULL,
    license_number VARCHAR(50) UNIQUE,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME,
    CONSTRAINT fk_doctor_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_doctor_specialization FOREIGN KEY (specialization_id) REFERENCES specializations(id)
);
CREATE INDEX idx_doctor_user ON doctors(user_id);
CREATE INDEX idx_doctor_specialization ON doctors(specialization_id);
-- =====================================================
-- MODULE PATIENT
-- =====================================================
CREATE TABLE patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    date_of_birth DATE,
    gender TINYINT,
    email VARCHAR(150),
    phone VARCHAR(20),
    address TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME
);
CREATE INDEX idx_patient_deleted ON patients(deleted_at);
CREATE TABLE appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_time DATETIME NOT NULL,
    status INT DEFAULT 1,
    reason TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME,
    CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id) REFERENCES patients(id),
    CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);
CREATE INDEX idx_appointment_patient ON appointments(patient_id);
CREATE INDEX idx_appointment_doctor ON appointments(doctor_id);
CREATE INDEX idx_appointment_time ON appointments(appointment_time);
CREATE INDEX idx_appointment_doctor_time ON appointments(doctor_id, appointment_time);
-- =====================================================
-- MODULE MEDICAL RECORD
-- =====================================================
CREATE TABLE medical_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    appointment_id INT NOT NULL UNIQUE,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    visit_date DATETIME,
    symptoms_note TEXT,
    diagnosis_note TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME,
    FOREIGN KEY (appointment_id) REFERENCES appointments(id),
    FOREIGN KEY (patient_id) REFERENCES patients(id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);
CREATE TABLE medical_record_symptoms (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medical_record_id INT NOT NULL,
    symptom TEXT NOT NULL,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);
CREATE TABLE medical_record_diagnoses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medical_record_id INT NOT NULL,
    diagnosis TEXT NOT NULL,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);
CREATE INDEX idx_medical_record_appointment ON medical_records(appointment_id);
CREATE INDEX idx_medical_record_patient ON medical_records(patient_id);
CREATE INDEX idx_medical_record_doctor ON medical_records(doctor_id);
CREATE INDEX idx_symptom_record ON medical_record_symptoms(medical_record_id);
CREATE INDEX idx_diagnosis_record ON medical_record_diagnoses(medical_record_id);
-- =====================================================
-- MODULE BILLING
-- =====================================================
CREATE TABLE services (
    id INT AUTO_INCREMENT PRIMARY KEY,
    service_name VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    description TEXT,
    status INT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME
);
CREATE TABLE billing_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medical_record_id INT UNIQUE NOT NULL,
    total_amount DECIMAL(12, 2) DEFAULT 0,
    paid_amount DECIMAL(12, 2) DEFAULT 0,
    status INT DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);
CREATE TABLE billing_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    service_id INT NOT NULL,
    billing_record_id INT NOT NULL,
    item_type INT NOT NULL,
    item_name VARCHAR(150) NOT NULL,
    price DECIMAL(12, 2) NOT NULL,
    status INT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    FOREIGN KEY (service_id) REFERENCES services(id),
    FOREIGN KEY (billing_record_id) REFERENCES billing_records(id)
);
CREATE INDEX idx_billing_items_service ON billing_items(service_id);
CREATE INDEX idx_billing_record_medical ON billing_records(medical_record_id);
CREATE INDEX idx_billing_items_record ON billing_items(billing_record_id);
-- =====================================================
-- MODULE MEDICINES
-- =====================================================
CREATE TABLE medicines (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medicine_name VARCHAR(100) NOT NULL,
    unit VARCHAR(20) NOT NULL,
    current_price DECIMAL(10, 2),
    description TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME
);
CREATE TABLE diseases (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(20) UNIQUE,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME
);
CREATE TABLE disease_medicines (
    disease_id INT NOT NULL,
    medicine_id INT NOT NULL,
    PRIMARY KEY (disease_id, medicine_id),
    FOREIGN KEY (disease_id) REFERENCES diseases(id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);
CREATE TABLE suppliers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(255),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    deleted_at DATETIME
);
CREATE TABLE import_receipts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_id INT NOT NULL,
    import_date DATE NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
);
CREATE INDEX idx_import_supplier ON import_receipts(supplier_id);
CREATE TABLE import_receipt_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    import_receipt_id INT NOT NULL,
    medicine_id INT NOT NULL,
    batch_number VARCHAR(50) NOT NULL,
    expiry_date DATE NOT NULL,
    quantity INT NOT NULL CHECK (quantity >= 0),
    import_price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (import_receipt_id) REFERENCES import_receipts(id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);
CREATE TABLE medicine_batches (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medicine_id INT NOT NULL,
    batch_number VARCHAR(50) NOT NULL,
    expiry_date DATE NOT NULL,
    quantity INT NOT NULL CHECK (quantity >= 0),
    reserved_quantity INT DEFAULT 0,
    import_price DECIMAL(10, 2),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (medicine_id) REFERENCES medicines(id),
    UNIQUE (medicine_id, batch_number)
);
CREATE INDEX idx_batch_expiry ON medicine_batches(expiry_date);
CREATE INDEX idx_batch_medicine ON medicine_batches(medicine_id);
CREATE TABLE prescriptions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medical_record_id INT NOT NULL UNIQUE,
    status INT DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    expires_at DATETIME,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);
CREATE INDEX idx_prescription_record ON prescriptions(medical_record_id);
CREATE TABLE prescription_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    prescription_id INT NOT NULL,
    medicine_id INT NOT NULL,
    quantity INT NOT NULL CHECK (quantity >= 0),
    price DECIMAL(10, 2) NOT NULL,
    dosage VARCHAR(100),
    instruction TEXT,
    FOREIGN KEY (prescription_id) REFERENCES prescriptions(id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);
CREATE TABLE medical_record_disease (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medical_record_id INT NOT NULL,
    disease_id INT NOT NULL,
    note TEXT,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id),
    FOREIGN KEY (disease_id) REFERENCES diseases(id)
);
CREATE INDEX idx_disease_medicine_medicine ON disease_medicines(medicine_id);
CREATE INDEX idx_import_detail_receipt ON import_receipt_details(import_receipt_id);
CREATE INDEX idx_import_detail_medicine ON import_receipt_details(medicine_id);
CREATE INDEX idx_prescription_detail_prescription ON prescription_details(prescription_id);
CREATE INDEX idx_prescription_detail_medicine ON prescription_details(medicine_id);