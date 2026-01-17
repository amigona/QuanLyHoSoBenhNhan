package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public abstract class BaseDAO {

    // ===============================
    // EXECUTE INSERT / UPDATE / DELETE
    // ===============================
    protected boolean executeUpdate(String sql, Object... params) {
        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            setParameters(stmt, params);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            logError(e);
            return false;
        }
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

    // ===============================
    // LOG ERROR
    // ===============================
    protected void logError(Exception e) {
        Logger.getLogger(getClass().getName())
                .log(Level.SEVERE, "Lỗi thao tác DB", e);
    }
}
