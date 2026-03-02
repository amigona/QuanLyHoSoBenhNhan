package com.mycompany.test;

import java.sql.Connection;
import java.sql.Statement;

import com.mycompany.infrastructure.DatabaseInitializer;
import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class TestResetDatabase {

    public static void main(String[] args) {

        System.out.println("=== RESET DATABASE START ===");

        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement()) {

            // 1. Tắt khóa ngoại
            stmt.execute("SET FOREIGN_KEY_CHECKS = 0");

            // ================= AUTH =================
            stmt.executeUpdate("TRUNCATE TABLE role_permissions");
            stmt.executeUpdate("TRUNCATE TABLE users");
            stmt.executeUpdate("TRUNCATE TABLE roles");
            stmt.executeUpdate("TRUNCATE TABLE permissions");

            // ================= CORE / USER =================
            // doctors table only, staffs removed
            stmt.executeUpdate("TRUNCATE TABLE doctors");

            // ================= PATIENT =================
            stmt.executeUpdate("TRUNCATE TABLE appointments");
            stmt.executeUpdate("TRUNCATE TABLE patients");

            // ================= MEDICAL =================
            stmt.executeUpdate("TRUNCATE TABLE medical_record_diseases");
            stmt.executeUpdate("TRUNCATE TABLE medical_record_symptoms");
            stmt.executeUpdate("TRUNCATE TABLE medical_records");
            stmt.executeUpdate("TRUNCATE TABLE diseases");
            stmt.executeUpdate("TRUNCATE TABLE symptoms");

            // ================= PHARMACY =================
            stmt.executeUpdate("TRUNCATE TABLE prescription_items");
            stmt.executeUpdate("TRUNCATE TABLE prescriptions");
            stmt.executeUpdate("TRUNCATE TABLE medicine_batches");
            stmt.executeUpdate("TRUNCATE TABLE medicines");
            stmt.executeUpdate("TRUNCATE TABLE suppliers");

            // ================= BILLING =================
            stmt.executeUpdate("TRUNCATE TABLE invoice_items");
            stmt.executeUpdate("TRUNCATE TABLE invoices");

            // ================= ORGANIZATION =================
            stmt.executeUpdate("TRUNCATE TABLE departments");

            // 2. Bật khóa ngoại
            stmt.execute("SET FOREIGN_KEY_CHECKS = 1");

            // 3. Khởi tạo lại dữ liệu mặc định
            DatabaseInitializer.init();
            // verify seed by counting roles
            try (var rs = stmt.executeQuery("SELECT COUNT(*) FROM roles")) {
                if (rs.next()) {
                    System.out.println("Roles after seed: " + rs.getInt(1));
                }
            }

            System.out.println("=== RESET DATABASE SUCCESS ===");

        } catch (Exception e) {
            System.err.println("=== RESET DATABASE FAILED ===");
            e.printStackTrace();
        }
    }
}
