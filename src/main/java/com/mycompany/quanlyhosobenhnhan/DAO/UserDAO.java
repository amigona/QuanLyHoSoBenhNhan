/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author HOANG DUY
 */

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.user.User;

public class UserDAO extends BaseDAO<User> {

    @Override
    protected User mapResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setRoleId(rs.getInt("role_id"));
        user.setActive(rs.getBoolean("is_active"));
        return user;
    }

    public boolean insert(User user) {
        String sql = """
                    INSERT INTO users (username, password_hash, role_id, is_active)
                    VALUES (?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                user.getUsername(),
                user.getPasswordHash(),
                user.getRoleId(),
                user.isActive());
    }

    public boolean update(User user) {
        String sql = """
                    UPDATE users
                    SET username=?, password_hash=?, role_id=?, active=?
                    WHERE id=? AND (is_deleted=0 OR is_deleted IS NULL)
                """;
        return executeUpdate(
                sql,
                user.getUsername(),
                user.getPasswordHash(),
                user.getRoleId(),
                user.isActive(),
                user.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE users SET is_deleted=1 WHERE id=?",
                id);
    }

    public User findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM users WHERE id=? AND (is_deleted=0 OR is_deleted IS NULL)",
                id);
    }

    public List<User> findAll() {
        return executeQuery(
                "SELECT * FROM users WHERE (is_deleted=0 OR is_deleted IS NULL)");
    }

    public User findByUsername(String username) {
        String sql = """
                    SELECT * FROM users
                    WHERE username = ?
                      AND (is_deleted IS NULL OR is_deleted = 0)
                """;
        return executeQuerySingle(sql, username);
    }

}
