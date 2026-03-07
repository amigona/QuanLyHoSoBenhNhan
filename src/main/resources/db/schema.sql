CREATE DATABASE quanlyhosobenhnhan;
USE quanlyhosobenhnhan;
-- ==============================
-- BASE USER SYSTEM
-- ==============================
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE,
    password_hash VARCHAR(255),
    full_name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(20),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME
);
CREATE TABLE roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(50) UNIQUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME
);
CREATE TABLE permissions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    permission_name VARCHAR(100) UNIQUE
);
CREATE TABLE role_permissions (
    role_id INT,
    permission_id INT,
    PRIMARY KEY (role_id, permission_id),
    FOREIGN KEY (role_id) REFERENCES roles(id),
    FOREIGN KEY (permission_id) REFERENCES permissions(id)
);
CREATE TABLE user_roles (
    user_id INT,
    role_id INT,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);
-- ==============================
-- ORGANIZATION
-- ==============================
CREATE TABLE departments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME
);
CREATE TABLE doctors (
    id INT PRIMARY KEY,
    department_id INT,
    license_number VARCHAR(100),
    FOREIGN KEY (id) REFERENCES users(id),
    FOREIGN KEY (department_id) REFERENCES departments(id)
);
-- ==============================
-- PATIENT
-- ==============================
CREATE TABLE patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100),
    gender VARCHAR(10),
    date_of_birth DATE,
    phone VARCHAR(20),
    address VARCHAR(255),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME
);
-- ==============================
-- APPOINTMENT
-- ==============================
CREATE TABLE appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT,
    doctor_id INT,
    appointment_date DATE,
    status VARCHAR(30),
    created_by INT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME,
    FOREIGN KEY (patient_id) REFERENCES patients(id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(id),
    FOREIGN KEY (created_by) REFERENCES users(id)
);
-- ==============================
-- MEDICAL RECORD
-- ==============================
CREATE TABLE medical_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    appointment_id INT UNIQUE,
    patient_id INT,
    doctor_id INT,
    symptoms TEXT,
    diagnosis TEXT,
    notes TEXT,
    total_amount DECIMAL(10, 2) DEFAULT 0,
    paid_amount DECIMAL(10, 2) DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (appointment_id) REFERENCES appointments(id),
    FOREIGN KEY (patient_id) REFERENCES patients(id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);
-- ==============================
-- SERVICES
-- ==============================
CREATE TABLE services (
    id INT AUTO_INCREMENT PRIMARY KEY,
    service_name VARCHAR(100),
    price DECIMAL(10, 2),
    description TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME
);
CREATE TABLE service_orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medical_record_id INT,
    status VARCHAR(30),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);
CREATE TABLE service_order_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    service_order_id INT,
    service_id INT,
    price DECIMAL(10, 2),
    status VARCHAR(20),
    FOREIGN KEY (service_order_id) REFERENCES service_orders(id),
    FOREIGN KEY (service_id) REFERENCES services(id)
);
-- ==============================
-- PHARMACY
-- ==============================
CREATE TABLE medicines (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medicine_name VARCHAR(100),
    unit VARCHAR(20),
    current_price DECIMAL(10, 2),
    description TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME
);
CREATE TABLE disease_medicines (
    disease_name VARCHAR(100),
    medicine_id INT,
    PRIMARY KEY (disease_name, medicine_id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);
-- ==============================
-- SUPPLIER
-- ==============================
CREATE TABLE suppliers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_name VARCHAR(100),
    phone VARCHAR(20),
    address VARCHAR(255),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME
);
CREATE TABLE import_receipts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_id INT,
    import_date DATE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
);
CREATE TABLE import_receipt_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    import_receipt_id INT,
    medicine_id INT,
    batch_number VARCHAR(50),
    expiry_date DATE,
    quantity INT,
    import_price DECIMAL(10, 2),
    FOREIGN KEY (import_receipt_id) REFERENCES import_receipts(id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);
-- ==============================
-- MEDICINE BATCHES
-- ==============================
CREATE TABLE medicine_batches (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medicine_id INT,
    batch_number VARCHAR(50),
    expiry_date DATE,
    quantity INT,
    import_price DECIMAL(10, 2),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);
-- ==============================
-- PRESCRIPTION
-- ==============================
CREATE TABLE prescriptions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medical_record_id INT,
    status VARCHAR(30),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);
CREATE TABLE prescription_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    prescription_id INT,
    medicine_id INT,
    quantity INT,
    price DECIMAL(10, 2),
    dosage VARCHAR(100),
    instruction TEXT,
    FOREIGN KEY (prescription_id) REFERENCES prescriptions(id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);