package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.UserRole;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserRoleDAO extends BaseDAO<UserRole> {

    @Override
    protected UserRole mapResultSet(ResultSet rs) throws SQLException {
        UserRole ur = new UserRole();
        ur.setUserId(rs.getInt("user_id"));
        ur.setRoleId(rs.getInt("role_id"));
        return ur;
    }

    public List<UserRole> findAll() {
        String sql = "SELECT * FROM user_roles";
        return executeQuery(sql);
    }

    public List<UserRole> findByUserId(int userId) {
        String sql = "SELECT * FROM user_roles WHERE user_id = ?";
        return executeQuery(sql, userId);
    }

    public List<UserRole> findByRoleId(int roleId) {
        String sql = "SELECT * FROM user_roles WHERE role_id = ?";
        return executeQuery(sql, roleId);
    }

    public UserRole findById(int userId) {
        // For composite key tables, this is placeholder
        return null;
    }

    public Long insert(UserRole ur) {
        String sql = "INSERT INTO user_roles (user_id, role_id) VALUES (?, ?)";
        executeInsertAndReturnId(sql, ur.getUserId(), ur.getRoleId());
        return null; // No generated ID for composite keys
    }

    public boolean update(UserRole ur) {
        // Cannot update composite key
        return false;
    }

    public boolean softDelete(int userId) {
        String sql = "DELETE FROM user_roles WHERE user_id = ?";
        return executeUpdate(sql, userId);
    }

    public boolean deleteByUserAndRole(int userId, int roleId) {
        String sql = "DELETE FROM user_roles WHERE user_id = ? AND role_id = ?";
        return executeUpdate(sql, userId, roleId);
    }
}
