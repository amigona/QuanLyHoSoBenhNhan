package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PermissionDAO extends BaseDAO<Permission> {

    @Override
    protected Permission mapResultSet(ResultSet rs) throws SQLException {
        Permission permission = new Permission();
        permission.setId(rs.getInt("id"));
        permission.setPermissionName(rs.getString("permission_name"));
        return permission;
    }

    public List<Permission> findAll() {
        String sql = "SELECT * FROM permissions";
        return executeQuery(sql);
    }

    public Permission findById(int id) {
        String sql = "SELECT * FROM permissions WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public Permission findByName(String permissionName) {
        String sql = "SELECT * FROM permissions WHERE permission_name = ?";
        return executeQuerySingle(sql, permissionName);
    }

    public Long insert(Permission permission) {
        String sql = "INSERT INTO permissions (permission_name) VALUES (?)";
        return executeInsertAndReturnId(sql, permission.getPermissionName());
    }

    public boolean update(Permission permission) {
        String sql = "UPDATE permissions SET permission_name = ? WHERE id = ?";
        return executeUpdate(sql, permission.getPermissionName(), permission.getId());
    }

    public boolean softDelete(int id) {
        // Permissions table has no soft delete columns, so we do hard delete
        String sql = "DELETE FROM permissions WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
