package com.mycompany.infrastructure;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.Statement;

import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class DatabaseInitializer {

    public static void init() {
        executeSqlFile("db/schema.sql", false); // schema không rollback toàn bộ
        executeSqlFile("db/seed.sql", true); // seed cần transaction
    }

    private static void executeSqlFile(String resourcePath, boolean useTransaction) {

        try (
                Connection conn = DBConnection.getConnection();
                InputStream is = DatabaseInitializer.class
                        .getClassLoader()
                        .getResourceAsStream(resourcePath);
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(is, StandardCharsets.UTF_8));
                Statement stmt = conn.createStatement()) {

            if (is == null) {
                throw new RuntimeException("Không tìm thấy file: " + resourcePath);
            }

            if (useTransaction) {
                conn.setAutoCommit(false);
            }

            StringBuilder queryBuilder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {

                String trimmed = line.trim();

                // Bỏ qua comment và dòng rỗng
                if (trimmed.startsWith("--") || trimmed.isEmpty()) {
                    continue;
                }

                queryBuilder.append(line).append("\n");

                // Khi gặp dấu ; thì execute
                if (trimmed.endsWith(";")) {

                    String sql = queryBuilder.toString().trim();

                    // Bỏ dấu ;
                    sql = sql.substring(0, sql.lastIndexOf(";"));

                    stmt.execute(sql);
                    queryBuilder.setLength(0);
                }
            }

            if (useTransaction) {
                conn.commit();
            }

            System.out.println("Đã thực thi file: " + resourcePath);

        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi thực thi file SQL: " + resourcePath, e);
        }
    }
}