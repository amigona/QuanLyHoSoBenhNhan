package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.UserRole;

public class UserRoleDAO extends BaseDAO<UserRole> {

    private static final String TABLE = "user_roles";

    @Override
    protected UserRole mapResultSet(ResultSet rs) throws SQLException {
        UserRole user = new UserRole();
        user.setUserId(rs.getInt("user_id"));
        user.setRoleId(rs.getInt("role_id"));
        return user;
    }

    public List<UserRole> findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE user_id = ?";
        return executeQuery(sql, userId);
    }

    public List<UserRole> findByRoleId(int roleId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE role_id = ?";
        return executeQuery(sql, roleId);
    }

    public List<UserRole> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;
        return executeQuery(sql);
    }

    public int insert(UserRole user) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (user_id, role_id) VALUES (?, ?)";
        return Math.toIntExact(executeInsertAndReturnId(sql, user.getUserId(), user.getRoleId()));
    }

    public void delete(int userId, int roleId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE user_id = ? AND role_id = ?";
        executeUpdate(sql, userId, roleId);
    }
}
