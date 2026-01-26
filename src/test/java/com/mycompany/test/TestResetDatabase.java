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
            stmt.executeUpdate("TRUNCATE TABLE staffs");
            stmt.executeUpdate("TRUNCATE TABLE doctors");

            // ================= PATIENT =================
            stmt.executeUpdate("TRUNCATE TABLE appointments");
            stmt.executeUpdate("TRUNCATE TABLE patients");

            // ================= MEDICAL =================
            stmt.executeUpdate("TRUNCATE TABLE medical_record_services");
            stmt.executeUpdate("TRUNCATE TABLE medical_record_diseases");
            stmt.executeUpdate("TRUNCATE TABLE medical_records");
            stmt.executeUpdate("TRUNCATE TABLE diseases");

            // ================= PHARMACY =================
            stmt.executeUpdate("TRUNCATE TABLE prescription_details");
            stmt.executeUpdate("TRUNCATE TABLE prescriptions");
            stmt.executeUpdate("TRUNCATE TABLE inventories");
            stmt.executeUpdate("TRUNCATE TABLE medicines");
            stmt.executeUpdate("TRUNCATE TABLE suppliers");

            // ================= BILLING =================
            stmt.executeUpdate("TRUNCATE TABLE invoices");
            stmt.executeUpdate("TRUNCATE TABLE services");

            // ================= ORGANIZATION =================
            stmt.executeUpdate("TRUNCATE TABLE specializations");
            stmt.executeUpdate("TRUNCATE TABLE departments");

            // 2. Bật khóa ngoại
            stmt.execute("SET FOREIGN_KEY_CHECKS = 1");

            // 3. Khởi tạo lại dữ liệu mặc định
            DatabaseInitializer.init();

            System.out.println("=== RESET DATABASE SUCCESS ===");

        } catch (Exception e) {
            System.err.println("=== RESET DATABASE FAILED ===");
            e.printStackTrace();
        }
    }
}
