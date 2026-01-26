package com.mycompany.infrastructure;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class DatabaseInitializer {

    public static void init() {
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement()) {
            /*
             * =======================
             * CREATE TABLES
             * =======================
             */

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS departments (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            department_name VARCHAR(100) NOT NULL,
                            description VARCHAR(255),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME
                        )
                    """);

            stmt.executeUpdate("""
                        INSERT IGNORE INTO roles (role_name, description)
                        VALUES
                        ('ADMIN', 'Quản trị hệ thống'),
                        ('DOCTOR', 'Bác sĩ'),
                        ('STAFF', 'Nhân viên'),
                        ('PHARMACIST', 'Dược sĩ')
                    """);

            stmt.executeUpdate("""
                        INSERT IGNORE INTO permissions (permission_code, description)
                        VALUES
                        ('PATIENT_VIEW', 'Xem thông tin bệnh nhân'),
                        ('PATIENT_CREATE', 'Tạo bệnh nhân mới'),
                        ('PATIENT_UPDATE', 'Cập nhật thông tin bệnh nhân'),
                        ('PATIENT_DELETE', 'Xóa bệnh nhân'),

                        ('MEDICAL_RECORD_VIEW', 'Xem hồ sơ bệnh án'),
                        ('MEDICAL_RECORD_CREATE', 'Tạo hồ sơ bệnh án'),
                        ('MEDICAL_RECORD_UPDATE', 'Cập nhật hồ sơ bệnh án'),
                        ('MEDICAL_RECORD_CLOSE', 'Đóng hồ sơ bệnh án'),

                        ('MEDICINE_VIEW', 'Xem thông tin thuốc'),
                        ('MEDICINE_MANAGE', 'Quản lý thuốc'),
                        ('PRESCRIPTION_VIEW', 'Xem đơn thuốc'),
                        ('PRESCRIPTION_CREATE', 'Tạo đơn thuốc'),
                        ('PRESCRIPTION_DISPENSE', 'Phát thuốc'),

                        ('INVOICE_VIEW', 'Xem hóa đơn'),
                        ('INVOICE_CREATE', 'Tạo hóa đơn'),
                        ('INVOICE_PAY', 'Thanh toán hóa đơn'),

                        ('USER_MANAGE', 'Quản lý người dùng'),
                        ('ROLE_MANAGE', 'Quản lý vai trò'),
                        ('PERMISSION_MANAGE', 'Quản lý quyền')
                    """);

            // ADMIN: ALL permissions
            stmt.executeUpdate("""
                        INSERT IGNORE INTO role_permissions (role_id, permission_id)
                        SELECT r.id, p.id
                        FROM roles r
                        CROSS JOIN permissions p
                        WHERE r.role_name = 'ADMIN'
                    """);

            // DOCTOR: Patient + Medical Record + Prescription Create
            stmt.executeUpdate(
                    """
                                INSERT IGNORE INTO role_permissions (role_id, permission_id)
                                SELECT r.id, p.id
                                FROM roles r
                                CROSS JOIN permissions p
                                WHERE r.role_name = 'DOCTOR'
                                AND p.permission_code IN ('PATIENT_VIEW', 'PATIENT_CREATE', 'PATIENT_UPDATE',
                                                          'MEDICAL_RECORD_VIEW', 'MEDICAL_RECORD_CREATE', 'MEDICAL_RECORD_UPDATE', 'MEDICAL_RECORD_CLOSE',
                                                          'PRESCRIPTION_CREATE')
                            """);

            // STAFF: Patient View/Create + Invoice
            stmt.executeUpdate("""
                        INSERT IGNORE INTO role_permissions (role_id, permission_id)
                        SELECT r.id, p.id
                        FROM roles r
                        CROSS JOIN permissions p
                        WHERE r.role_name = 'STAFF'
                        AND p.permission_code IN ('PATIENT_VIEW', 'PATIENT_CREATE',
                                                  'INVOICE_VIEW', 'INVOICE_CREATE', 'INVOICE_PAY')
                    """);

            // PHARMACIST: Medicine + Prescription
            stmt.executeUpdate("""
                        INSERT IGNORE INTO role_permissions (role_id, permission_id)
                        SELECT r.id, p.id
                        FROM roles r
                        CROSS JOIN permissions p
                        WHERE r.role_name = 'PHARMACIST'
                        AND p.permission_code IN ('MEDICINE_VIEW', 'MEDICINE_MANAGE',
                                                  'PRESCRIPTION_VIEW', 'PRESCRIPTION_DISPENSE')
                    """);

            // Create default ADMIN user
            stmt.executeUpdate(
                    """
                                INSERT IGNORE INTO users (username, password_hash, role_id, is_active, created_at)
                                SELECT 'admin', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92', r.id, TRUE, NOW()
                                FROM roles r
                                WHERE r.role_name = 'ADMIN'
                            """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS users (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            username VARCHAR(50) NOT NULL UNIQUE,
                            password_hash VARCHAR(255) NOT NULL,
                            role_id INT NOT NULL,
                            active BOOLEAN DEFAULT TRUE,
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            CONSTRAINT fk_user_role
                                FOREIGN KEY (role_id)
                                REFERENCES roles(id)
                                ON DELETE RESTRICT
                                ON UPDATE CASCADE
                        );
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS patients (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            patient_name VARCHAR(100) NOT NULL,
                            date_of_birth DATE,
                            gender VARCHAR(10),
                            phone VARCHAR(20),
                            address VARCHAR(255),
                            status VARCHAR(20),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS specializations (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            specialization_name VARCHAR(100) NOT NULL,
                            department_id INT NOT NULL,
                            description VARCHAR(255),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (department_id) REFERENCES departments(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS doctors (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            doctor_name VARCHAR(100) NOT NULL,
                            specialization_id INT NOT NULL,
                            phone VARCHAR(20),
                            email VARCHAR(100),
                            user_id INT,
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (specialization_id) REFERENCES specializations(id),
                            FOREIGN KEY (user_id) REFERENCES users(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS staffs (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            user_id INT NOT NULL,
                            staff_name VARCHAR(100) NOT NULL,
                            phone VARCHAR(20),
                            email VARCHAR(100),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (user_id) REFERENCES users(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS appointments (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            patient_id INT NOT NULL,
                            doctor_id INT NOT NULL,
                            requested_time DATETIME,
                            confirmed_time DATETIME,
                            status VARCHAR(20),
                            note VARCHAR(255),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (patient_id) REFERENCES patients(id),
                            FOREIGN KEY (doctor_id) REFERENCES doctors(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS diseases (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            disease_name VARCHAR(100) NOT NULL,
                            description VARCHAR(255),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS medical_records (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            appointment_id INT,
                            patient_id INT NOT NULL,
                            doctor_id INT NOT NULL,
                            visit_date DATETIME,
                            symptoms_note TEXT,
                            diagnosis_note TEXT,
                            status VARCHAR(20),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (appointment_id) REFERENCES appointments(id),
                            FOREIGN KEY (patient_id) REFERENCES patients(id),
                            FOREIGN KEY (doctor_id) REFERENCES doctors(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS medical_record_diseases (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            record_id INT NOT NULL,
                            disease_id INT NOT NULL,
                            note VARCHAR(255),
                            FOREIGN KEY (record_id) REFERENCES medical_records(id),
                            FOREIGN KEY (disease_id) REFERENCES diseases(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS services (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            service_name VARCHAR(100) NOT NULL,
                            price DECIMAL(10,2),
                            description VARCHAR(255),
                            is_active BOOLEAN DEFAULT TRUE,
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS medical_record_services (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            record_id INT NOT NULL,
                            service_id INT NOT NULL,
                            quantity INT DEFAULT 1,
                            price DECIMAL(10,2),
                            FOREIGN KEY (record_id) REFERENCES medical_records(id),
                            FOREIGN KEY (service_id) REFERENCES services(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS suppliers (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            supplier_name VARCHAR(100) NOT NULL,
                            phone VARCHAR(20),
                            address VARCHAR(255),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS medicines (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            medicine_name VARCHAR(100) NOT NULL,
                            unit VARCHAR(20),
                            price DECIMAL(10,2),
                            expiration_date DATE,
                            supplier_id INT,
                            status VARCHAR(20),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS inventories (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            medicine_id INT NOT NULL,
                            quantity_in_stock INT DEFAULT 0,
                            last_updated DATETIME,
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (medicine_id) REFERENCES medicines(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS prescriptions (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            record_id INT NOT NULL,
                            note VARCHAR(255),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (record_id) REFERENCES medical_records(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS prescription_details (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            prescription_id INT NOT NULL,
                            medicine_id INT NOT NULL,
                            quantity INT DEFAULT 1,
                            dosage VARCHAR(50),
                            usage_instruction VARCHAR(255),
                            price DECIMAL(10,2),
                            FOREIGN KEY (prescription_id) REFERENCES prescriptions(id),
                            FOREIGN KEY (medicine_id) REFERENCES medicines(id)
                        )
                    """);

            stmt.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS invoices (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            record_id INT NOT NULL,
                            service_total DECIMAL(10,2) DEFAULT 0,
                            medicine_total DECIMAL(10,2) DEFAULT 0,
                            total_amount DECIMAL(10,2) DEFAULT 0,
                            payment_status VARCHAR(20),
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            deleted_at DATETIME,
                            FOREIGN KEY (record_id) REFERENCES medical_records(id)
                        )
                    """);

        } catch (SQLException e) {
            throw new RuntimeException("Khởi tạo database thất bại", e);
        }
    }
}
