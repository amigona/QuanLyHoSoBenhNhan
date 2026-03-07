package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;

public class PermissionDAO extends BaseDAO<Permission> {

    private static final String TABLE = "permissions";

    @Override
    protected Permission mapResultSet(ResultSet rs) throws SQLException {
        Permission p = new Permission();
        p.setId(rs.getInt("id"));
        p.setPermissionName(rs.getString("permission_name"));
        return p;
    }

    public Permission findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public Permission findByName(String permissionName) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE permission_name = ?";
        return executeQuerySingle(sql, permissionName);
    }

    public List<Permission> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;
        return executeQuery(sql);
    }

    public int insert(Permission permission) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (permission_name) VALUES (?)";
        return Math.toIntExact(executeInsertAndReturnId(sql, permission.getPermissionName()));
    }

    public List<String> findPermissionNamesByUserId(int userId) throws SQLException {
        String sql = "SELECT p.permission_name " +
                "FROM users u " +
                "JOIN user_roles ur ON u.id = ur.user_id " +
                "JOIN role_permissions rp ON ur.role_id = rp.role_id " +
                "JOIN permissions p ON rp.permission_id = p.id " +
                "WHERE u.id = ? AND u.is_deleted = false";
        return executeQueryForSingleColumn(sql, userId);
    }
}
