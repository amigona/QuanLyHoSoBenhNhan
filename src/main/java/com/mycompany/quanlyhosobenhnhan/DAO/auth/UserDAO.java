package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserDAO extends BaseDAO<User> {

    @Override
    protected User mapResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPhone(rs.getString("phone"));
        user.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        user.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        user.setIsDeleted(rs.getBoolean("is_deleted"));
        user.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return user;
    }

    public List<User> findAll() {
        String sql = "SELECT * FROM users WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public User findById(int id) {
        String sql = "SELECT * FROM users WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ? AND is_deleted = false";
        return executeQuerySingle(sql, username);
    }

    public Long insert(User user) {
        String sql = "INSERT INTO users (username, password_hash, full_name, email, phone, created_at, is_deleted) " +
                "VALUES (?, ?, ?, ?, ?, NOW(), false)";
        return executeInsertAndReturnId(sql, user.getUsername(), user.getPasswordHash(), user.getFullName(),
                user.getEmail(), user.getPhone());
    }

    public boolean update(User user) {
        String sql = "UPDATE users SET username = ?, password_hash = ?, full_name = ?, email = ?, phone = ?, " +
                "updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, user.getUsername(), user.getPasswordHash(), user.getFullName(),
                user.getEmail(), user.getPhone(), user.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE users SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
