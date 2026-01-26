package com.mycompany.infrastructure;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class DatabaseReset {

    public static void resetAllTables() {
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement()) {

            // 1. Disable FK
            stmt.execute("SET FOREIGN_KEY_CHECKS = 0");

            // 2. Drop tables (to recreate with new schema)
            String[] tables = {
                    "invoices",
                    "prescription_details",
                    "prescriptions",
                    "inventories",
                    "medicines",
                    "suppliers",
                    "medical_record_services",
                    "medical_record_diseases",
                    "medical_records",
                    "appointments",
                    "diseases",
                    "services",
                    "staffs",
                    "doctors",
                    "specializations",
                    "departments",
                    "patients",
                    "users",
                    "role_permissions",
                    "permissions",
                    "roles"
            };

            for (String table : tables) {
                stmt.executeUpdate("TRUNCATE TABLE " + table);
            }

            // 3. Enable FK
            stmt.execute("SET FOREIGN_KEY_CHECKS = 1");

            System.out.println("Truncated all tables.");

            // 4. Execute seed SQL file to insert default data
            executeSqlFile("src/main/java/com/mycompany/quanlyhosobenhnhan/Database/SQL/seed.sql");

            System.out.println("Reset database thành công.");

        } catch (SQLException e) {
            throw new RuntimeException("Reset database thất bại", e);
        }
    }

    private static void executeSqlFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath));
                Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement()) {

            StringBuilder sql = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                // bỏ dòng trống & comment
                if (line.isEmpty() || line.startsWith("--") || line.startsWith("/*")) {
                    continue;
                }

                sql.append(line).append(" ");

                if (line.endsWith(";")) {
                    stmt.execute(sql.toString());
                    sql.setLength(0);
                }
            }

        } catch (IOException | SQLException e) {
            throw new RuntimeException("Failed to execute SQL file", e);
        }
    }

    // dùng để test nhanh
    public static void main(String[] args) {
        resetAllTables();
    }
}
