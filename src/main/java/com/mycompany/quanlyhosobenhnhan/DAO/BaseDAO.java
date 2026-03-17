package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public abstract class BaseDAO<T> {
    public interface ResultSetMapper<T> {
        T map(ResultSet rs) throws SQLException;
    }

    protected abstract T mapResultSet(ResultSet rs) throws SQLException;

    /*
     * =====================================================
     * QUERY - MULTIPLE
     * =====================================================
     */

    protected List<T> executeQuery(String sql, Object... params) {
        List<T> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            setParameters(stmt, params);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSet(rs));
                }
            }

        } catch (SQLException e) {
            logError(e, sql, params);
        }

        return list;
    }

    protected <R> List<R> executeQuery(
            String sql,
            ResultSetMapper<R> mapper,
            Object... params) {

        List<R> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            setParameters(ps, params);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapper.map(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    /*
     * =====================================================
     * QUERY - SINGLE
     * =====================================================
     */

    protected T executeQuerySingle(String sql, Object... params) {
        List<T> list = executeQuery(sql, params);
        return list.isEmpty() ? null : list.get(0);
    }

    /*
     * =====================================================
     * UPDATE / DELETE / SOFT DELETE
     * =====================================================
     */

    protected boolean executeUpdate(String sql, Object... params) {
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            setParameters(stmt, params);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            logError(e, sql, params);
            return false;
        }
    }

    /*
     * =====================================================
     * INSERT WITH GENERATED KEY
     * =====================================================
     */

    protected <T> T executeScalar(String sql, Object... params) {
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            setParameters(stmt, params);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return (T) rs.getObject(1);
                }
            }
        } catch (SQLException e) {
            logError(e, sql, params);
        }
        return null;
    }

    protected Long executeInsertAndReturnId(String sql, Object... params) {
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            setParameters(stmt, params);
            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Insert failed, no rows affected.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getLong(1);
                } else {
                    throw new SQLException("Insert failed, no ID obtained.");
                }
            }

        } catch (SQLException e) {
            logError(e, sql, params);
            return null;
        }
    }

    /*
     * =====================================================
     * SINGLE COLUMN QUERY (FOR JOIN TABLE)
     * =====================================================
     */

    protected List<String> executeQueryForSingleColumn(String sql, Object... params) {
        List<String> result = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            if (params != null) {
                setParameters(ps, params);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(rs.getString(1));
                }
            }

        } catch (SQLException e) {
            logError(e, sql, params);
        }

        return result;
    }

    /*
     * =====================================================
     * TRANSACTION SUPPORT
     * =====================================================
     */

    protected interface TransactionOperation {
        void execute(Connection conn) throws SQLException;
    }

    protected boolean executeTransaction(TransactionOperation operation) {
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            operation.execute(conn);

            conn.commit();
            return true;

        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    logError(ex, "ROLLBACK", null);
                }
            }
            logError(e, "TRANSACTION", null);
            return false;

        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    logError(e, "CLOSE CONNECTION", null);
                }
            }
        }
    }

    /*
     * =====================================================
     * UTIL METHODS
     * =====================================================
     */

    private void setParameters(PreparedStatement stmt, Object... params)
            throws SQLException {

        if (params == null)
            return;

        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
    }

    protected void logError(Exception e, String sql, Object... params) {
        Logger logger = Logger.getLogger(getClass().getName());

        logger.log(Level.SEVERE, "Database error");
        logger.log(Level.SEVERE, "SQL: " + sql);

        if (params != null) {
            StringBuilder sb = new StringBuilder("Params: ");
            for (Object param : params) {
                sb.append(param).append(", ");
            }
            logger.log(Level.SEVERE, sb.toString());
        }

        logger.log(Level.SEVERE, "Exception:", e);
    }

    // Helper
    protected String addNotDeletedCondition(String sql, String alias) {
        String condition = (alias != null && !alias.isEmpty())
                ? alias + ".deleted_at IS NULL"
                : "deleted_at IS NULL";

        if (sql.toLowerCase().contains("where")) {
            return sql + " AND " + condition;
        } else {
            return sql + " WHERE " + condition;
        }
    }

    protected String addNotDeletedCondition(String sql) {
        if (sql.toLowerCase().contains("where")) {
            return sql + " AND deleted_at IS NULL";
        } else {
            return sql + " WHERE deleted_at IS NULL";
        }
    }
}