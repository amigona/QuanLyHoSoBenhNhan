package com.mycompany.infrastructure;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class DatabaseInit {

    public static void init() {
        executeSqlFile("db/schema.sql");
        executeSqlFile("db/seed.sql");
    }

    private static void executeSqlFile(String resourcePath) {

        try (
                Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement()
        ) {

            InputStream is = DatabaseInit.class
                    .getClassLoader()
                    .getResourceAsStream(resourcePath);

            if (is == null) {
                throw new RuntimeException("Không tìm thấy file: " + resourcePath);
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(is, StandardCharsets.UTF_8));

            StringBuilder query = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {

                String trimmed = line.trim();

                if (trimmed.startsWith("--") || trimmed.isEmpty()) {
                    continue;
                }

                query.append(line).append("\n");

                if (trimmed.endsWith(";")) {

                    String sql = query.toString();
                    sql = sql.substring(0, sql.lastIndexOf(";"));

                    stmt.execute(sql);
                    query.setLength(0);
                }
            }

            // chạy phần SQL còn lại nếu không có dấu ;
            if (query.length() > 0) {
                stmt.execute(query.toString());
            }

            System.out.println("Đã thực thi: " + resourcePath);

        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi chạy file SQL: " + resourcePath, e);
        }
    }

    private static void ensureDatabase() {

        String dbName = "quanlyhosobenhnhan";

        try (
                Connection conn = DBConnection.getServerConnection();
                Statement stmt = conn.createStatement()
        ) {

            stmt.execute(
                    "IF DB_ID('" + dbName + "') IS NOT NULL " +
                    "BEGIN " +
                    "ALTER DATABASE " + dbName + " SET SINGLE_USER WITH ROLLBACK IMMEDIATE; " +
                    "DROP DATABASE " + dbName + "; " +
                    "END"
            );

            stmt.execute("CREATE DATABASE " + dbName);

            System.out.println("Database đã được reset: " + dbName);

        } catch (Exception e) {
            throw new RuntimeException("Không thể tạo database", e);
        }
    }

    public static void main(String[] args) {

        ensureDatabase();
        init();

        try {

            System.out.println(DBConnection.getConnection());
            System.out.println("Kết nối DB thành công!");

        } catch (SQLException e) {

            System.out.println("Lỗi kết nối: " + e);
        }
    }
}