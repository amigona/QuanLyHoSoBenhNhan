-- =====================================================
-- MODULE AUTH
-- =====================================================

CREATE TABLE roles (
    id INT IDENTITY(1,1) PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME
);

CREATE TABLE permissions (
    id INT IDENTITY(1,1) PRIMARY KEY,
    code VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    component_class VARCHAR(150),
    display_order INT DEFAULT 999,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME
);

CREATE TABLE role_permissions (
    role_id INT NOT NULL,
    permission_id INT NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    FOREIGN KEY (role_id) REFERENCES roles(id),
    FOREIGN KEY (permission_id) REFERENCES permissions(id)
);

CREATE TABLE users (
    id INT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) UNIQUE,
    role_id INT NOT NULL,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME,
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

-- =====================================================
-- MODULE ORGANIZATION
-- =====================================================

CREATE TABLE departments (
    id INT IDENTITY(1,1) PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME
);

CREATE TABLE specializations (
    id INT IDENTITY(1,1) PRIMARY KEY,
    department_id INT NOT NULL,
    code VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME,
    FOREIGN KEY (department_id) REFERENCES departments(id)
);

CREATE TABLE doctors (
    id INT IDENTITY(1,1) PRIMARY KEY,
    user_id INT NOT NULL,
    specialization_id INT NOT NULL,
    license_number VARCHAR(50) UNIQUE,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (specialization_id) REFERENCES specializations(id)
);

-- =====================================================
-- MODULE PATIENT
-- =====================================================

CREATE TABLE patients (
    id INT IDENTITY(1,1) PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    date_of_birth DATE,
    gender TINYINT,
    email VARCHAR(150),
    phone VARCHAR(20),
    address TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME
);

CREATE TABLE appointments (
    id INT IDENTITY(1,1) PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_time DATETIME NOT NULL,
    status INT DEFAULT 1,
    reason TEXT,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME,
    FOREIGN KEY (patient_id) REFERENCES patients(id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

-- =====================================================
-- MODULE MEDICAL RECORD
-- =====================================================

CREATE TABLE medical_records (
    id INT IDENTITY(1,1) PRIMARY KEY,
    appointment_id INT NOT NULL UNIQUE,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    created_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (appointment_id) REFERENCES appointments(id),
    FOREIGN KEY (patient_id) REFERENCES patients(id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

CREATE TABLE medical_record_symptoms (
    id INT IDENTITY(1,1) PRIMARY KEY,
    medical_record_id INT NOT NULL,
    symptom TEXT NOT NULL,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);

CREATE TABLE medical_record_diagnoses (
    id INT IDENTITY(1,1) PRIMARY KEY,
    medical_record_id INT NOT NULL,
    diagnosis TEXT NOT NULL,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);

-- =====================================================
-- MODULE BILLING
-- =====================================================

CREATE TABLE services (
    id INT IDENTITY(1,1) PRIMARY KEY,
    service_name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    description TEXT,
    status INT,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME
);

CREATE TABLE billing_records (
    id INT IDENTITY(1,1) PRIMARY KEY,
    medical_record_id INT UNIQUE NOT NULL,
    total_amount DECIMAL(12,2) DEFAULT 0,
    paid_amount DECIMAL(12,2) DEFAULT 0,
    status INT DEFAULT 0,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);

CREATE TABLE billing_items (
    id INT IDENTITY(1,1) PRIMARY KEY,
    service_id INT NOT NULL,
    billing_record_id INT NOT NULL,
    item_type INT NOT NULL,
    price DECIMAL(12,2) NOT NULL,
    status INT,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    FOREIGN KEY (service_id) REFERENCES services(id),
    FOREIGN KEY (billing_record_id) REFERENCES billing_records(id)
);

-- =====================================================
-- MODULE MEDICINES
-- =====================================================

CREATE TABLE medicines (
    id INT IDENTITY(1,1) PRIMARY KEY,
    medicine_name VARCHAR(100) NOT NULL,
    unit VARCHAR(20) NOT NULL,
    current_price DECIMAL(10,2),
    description TEXT,
    status INT DEFAULT 1,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME
);

CREATE TABLE suppliers (
    id INT IDENTITY(1,1) PRIMARY KEY,
    supplier_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(255),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME,
    deleted_at DATETIME
);

CREATE TABLE import_receipts (
    id INT IDENTITY(1,1) PRIMARY KEY,
    supplier_id INT NOT NULL,
    import_date DATE NOT NULL,
    created_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
);

CREATE TABLE import_receipt_details (
    id INT IDENTITY(1,1) PRIMARY KEY,
    import_receipt_id INT NOT NULL,
    medicine_id INT NOT NULL,
    batch_number VARCHAR(50) NOT NULL,
    expiry_date DATE NOT NULL,
    quantity INT NOT NULL,
    import_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (import_receipt_id) REFERENCES import_receipts(id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);

CREATE TABLE medicine_batches (
    id INT IDENTITY(1,1) PRIMARY KEY,
    medicine_id INT NOT NULL,
    batch_number VARCHAR(50) NOT NULL,
    quantity INT NOT NULL,
    reserved_quantity INT DEFAULT 0,
    import_price DECIMAL(10,2),
    created_at DATETIME DEFAULT GETDATE(),
    expiry_date DATE NOT NULL,
    FOREIGN KEY (medicine_id) REFERENCES medicines(id),
    UNIQUE (medicine_id, batch_number)
);

CREATE TABLE prescriptions (
    id INT IDENTITY(1,1) PRIMARY KEY,
    medical_record_id INT NOT NULL UNIQUE,
    status INT DEFAULT 0,
    created_at DATETIME DEFAULT GETDATE(),
    expires_at DATETIME,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id)
);

CREATE TABLE prescription_details (
    id INT IDENTITY(1,1) PRIMARY KEY,
    prescription_id INT NOT NULL,
    medicine_id INT NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    dosage VARCHAR(100),
    instruction TEXT,
    FOREIGN KEY (prescription_id) REFERENCES prescriptions(id),
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);