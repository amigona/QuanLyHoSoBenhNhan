package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public abstract class BaseDAO<T> {

    protected abstract T mapResultSet(ResultSet rs) throws SQLException;

    protected List<T> executeQuery(String sql, Object... params) {
        List<T> list = new ArrayList<>();

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            setParameters(stmt, params);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSet(rs));
                }
            }

        } catch (SQLException e) {
            logError(e);
        }

        return list;
    }

    protected T executeQuerySingle(String sql, Object... params) {
        List<T> list = executeQuery(sql, params);
        return list.isEmpty() ? null : list.get(0);
    }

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

    private void setParameters(PreparedStatement stmt, Object... params)
            throws SQLException {
        if (params == null)
            return;
        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
    }

    protected List<String> executeQueryForSingleColumn(String sql, Object... params) {
        List<String> result = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                result.add(rs.getString(1)); // cột đầu tiên
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    protected void logError(Exception e) {
        Logger.getLogger(getClass().getName())
                .log(Level.SEVERE, "Database error", e);
    }
}
