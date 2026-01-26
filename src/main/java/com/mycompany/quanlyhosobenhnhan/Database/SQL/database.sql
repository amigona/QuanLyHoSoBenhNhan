CREATE TABLE roles (
  id INT PRIMARY KEY AUTO_INCREMENT,
  role_name VARCHAR(50) UNIQUE NOT NULL,
  description VARCHAR(255),
  is_system BOOLEAN DEFAULT FALSE,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL
);
CREATE TABLE permissions (
  id INT PRIMARY KEY AUTO_INCREMENT,
  permission_code VARCHAR(100) UNIQUE NOT NULL,
  description VARCHAR(255),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL
);
CREATE TABLE role_permissions (
  role_id INT NOT NULL,
  permission_id INT NOT NULL,
  PRIMARY KEY (role_id, permission_id),
  FOREIGN KEY (role_id) REFERENCES roles (id),
  FOREIGN KEY (permission_id) REFERENCES permissions (id)
);
CREATE TABLE users (
  id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(100) UNIQUE NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  role_id INT NOT NULL,
  active BOOLEAN DEFAULT TRUE,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (role_id) REFERENCES roles (id)
);
CREATE TABLE departments (
  id INT PRIMARY KEY AUTO_INCREMENT,
  department_name VARCHAR(255) NOT NULL,
  description TEXT,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL
);
CREATE TABLE specializations (
  id INT PRIMARY KEY AUTO_INCREMENT,
  specialization_name VARCHAR(255) NOT NULL,
  department_id INT NOT NULL,
  description TEXT,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (department_id) REFERENCES departments (id)
);
CREATE TABLE staffs (
  id INT PRIMARY KEY AUTO_INCREMENT,
  user_id INT UNIQUE NOT NULL,
  staff_name VARCHAR(255) NOT NULL,
  phone VARCHAR(50),
  email VARCHAR(100),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (user_id) REFERENCES users (id)
);
CREATE TABLE doctors (
  id INT PRIMARY KEY AUTO_INCREMENT,
  doctor_name VARCHAR(255) NOT NULL,
  specialization_id INT NOT NULL,
  phone VARCHAR(50),
  email VARCHAR(100),
  user_id INT UNIQUE NOT NULL,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (specialization_id) REFERENCES specializations (id),
  FOREIGN KEY (user_id) REFERENCES users (id)
);
CREATE TABLE patients (
  id INT PRIMARY KEY AUTO_INCREMENT,
  patient_name VARCHAR(255) NOT NULL,
  date_of_birth DATE,
  gender VARCHAR(20),
  phone VARCHAR(50),
  address VARCHAR(255),
  status VARCHAR(50),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL
);
CREATE TABLE appointments (
  id INT PRIMARY KEY AUTO_INCREMENT,
  patient_id INT NOT NULL,
  doctor_id INT NOT NULL,
  requested_time DATETIME NOT NULL,
  confirmed_time DATETIME NULL,
  status VARCHAR(50) NOT NULL,
  note TEXT,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (patient_id) REFERENCES patients (id),
  FOREIGN KEY (doctor_id) REFERENCES doctors (id)
);
CREATE TABLE medical_records (
  id INT PRIMARY KEY AUTO_INCREMENT,
  appointment_id INT UNIQUE NOT NULL,
  patient_id INT NOT NULL,
  doctor_id INT NOT NULL,
  visit_date DATETIME,
  symptoms_note TEXT,
  diagnosis_note TEXT,
  status VARCHAR(50),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (appointment_id) REFERENCES appointments (id),
  FOREIGN KEY (patient_id) REFERENCES patients (id),
  FOREIGN KEY (doctor_id) REFERENCES doctors (id)
);
CREATE TABLE diseases (
  id INT PRIMARY KEY AUTO_INCREMENT,
  disease_name VARCHAR(255) NOT NULL,
  description TEXT,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL
);
CREATE TABLE medical_record_diseases (
  record_id INT NOT NULL,
  disease_id INT NOT NULL,
  note TEXT,
  PRIMARY KEY (record_id, disease_id),
  FOREIGN KEY (record_id) REFERENCES medical_records (id),
  FOREIGN KEY (disease_id) REFERENCES diseases (id)
);
CREATE TABLE suppliers (
  id INT PRIMARY KEY AUTO_INCREMENT,
  supplier_name VARCHAR(255) NOT NULL,
  phone VARCHAR(50),
  address VARCHAR(255),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL
);
CREATE TABLE medicines (
  id INT PRIMARY KEY AUTO_INCREMENT,
  medicine_name VARCHAR(255) NOT NULL,
  unit VARCHAR(50),
  price DECIMAL(10, 2),
  expiration_date DATE,
  supplier_id INT,
  status VARCHAR(50),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (supplier_id) REFERENCES suppliers (id)
);
CREATE TABLE inventories (
  id INT PRIMARY KEY AUTO_INCREMENT,
  medicine_id INT UNIQUE NOT NULL,
  quantity_in_stock INT,
  last_updated DATETIME,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (medicine_id) REFERENCES medicines (id)
);
CREATE TABLE prescriptions (
  id INT PRIMARY KEY AUTO_INCREMENT,
  record_id INT UNIQUE NOT NULL,
  note TEXT,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (record_id) REFERENCES medical_records (id)
);
CREATE TABLE prescription_details (
  prescription_id INT NOT NULL,
  medicine_id INT NOT NULL,
  quantity INT,
  dosage VARCHAR(100),
  usage_instruction VARCHAR(255),
  price DECIMAL(10, 2),
  PRIMARY KEY (prescription_id, medicine_id),
  FOREIGN KEY (prescription_id) REFERENCES prescriptions (id),
  FOREIGN KEY (medicine_id) REFERENCES medicines (id)
);
CREATE TABLE services (
  id INT PRIMARY KEY AUTO_INCREMENT,
  service_name VARCHAR(255) NOT NULL,
  price DECIMAL(10, 2) NOT NULL,
  description TEXT,
  is_active BOOLEAN DEFAULT TRUE,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL
);
CREATE TABLE invoices (
  id INT PRIMARY KEY AUTO_INCREMENT,
  record_id INT UNIQUE NOT NULL,
  service_total DECIMAL(10, 2),
  medicine_total DECIMAL(10, 2),
  total_amount DECIMAL(10, 2),
  payment_status VARCHAR(50),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NULL,
  is_deleted BOOLEAN DEFAULT FALSE,
  deleted_at DATETIME NULL,
  FOREIGN KEY (record_id) REFERENCES medical_records (id)
);
CREATE TABLE medical_record_services (
  record_id INT NOT NULL,
  service_id INT NOT NULL,
  quantity INT DEFAULT 1,
  price DECIMAL(10, 2),
  PRIMARY KEY (record_id, service_id),
  FOREIGN KEY (record_id) REFERENCES medical_records (id),
  FOREIGN KEY (service_id) REFERENCES services (id)
);