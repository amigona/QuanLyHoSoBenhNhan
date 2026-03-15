package com.mycompany.quanlyhosobenhnhan.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Kết nối tới server (không chỉ định database)
    private static final String SERVER_URL =
            "jdbc:sqlserver://localhost:1433;encrypt=true;trustServerCertificate=true";

    // Kết nối tới database của ứng dụng
    private static final String APP_URL =
            "jdbc:sqlserver://localhost:1433;databaseName=quanlyhosobenhnhan;encrypt=true;trustServerCertificate=true";

    private static final String USER = "sa";
    private static final String PASSWORD = "Admin@123";

    /**
     * Server connection - dùng để tạo database
     */
    public static Connection getServerConnection() throws SQLException {

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQL Server Driver not found", e);
        }

        return DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
    }

    /**
     * Application connection - dùng cho DAO/BUS
     */
    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQL Server Driver not found", e);
        }

        return DriverManager.getConnection(APP_URL, USER, PASSWORD);
    }
}