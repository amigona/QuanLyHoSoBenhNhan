package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public abstract class BaseDAO {

    // ===============================
    // CẤU HÌNH KẾT NỐI DATABASE
    // ===============================
    protected static final String DB_URL = "YourConnect";
    protected static final String DB_USER = "YourConnect";
    protected static final String DB_PASSWORD = "YourConnect";

    // ===============================
    // LẤY KẾT NỐI
    // ===============================
    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    // ===============================
    // EXECUTE INSERT / UPDATE / DELETE
    // ===============================
    protected boolean executeUpdate(String sql, Object... params) {
        try (
                Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            setParameters(stmt, params);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===============================
    // EXECUTE SELECT
    // ===============================
    protected ResultSet executeQuery(Connection conn, String sql, Object... params)
            throws SQLException {

        PreparedStatement stmt = conn.prepareStatement(sql);
        setParameters(stmt, params);
        return stmt.executeQuery();
    }

    // ===============================
    // SET PARAMETER CHO PREPARED STATEMENT
    // ===============================
    private void setParameters(PreparedStatement stmt, Object... params)
            throws SQLException {

        if (params == null)
            return;

        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
    }
}
