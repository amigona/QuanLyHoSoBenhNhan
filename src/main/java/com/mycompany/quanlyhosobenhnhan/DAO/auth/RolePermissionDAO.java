package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.RolePermission;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RolePermissionDAO extends BaseDAO<RolePermission> {

    @Override
    protected RolePermission mapResultSet(ResultSet rs) throws SQLException {
        RolePermission rp = new RolePermission();
        rp.setRoleId(rs.getInt("role_id"));
        rp.setPermissionId(rs.getInt("permission_id"));
        return rp;
    }

    public List<RolePermission> findAll() {
        String sql = "SELECT * FROM role_permissions";
        return executeQuery(sql);
    }

    public List<RolePermission> findByRoleId(int roleId) {
        String sql = "SELECT * FROM role_permissions WHERE role_id = ?";
        return executeQuery(sql, roleId);
    }

    public List<RolePermission> findByPermissionId(int permissionId) {
        String sql = "SELECT * FROM role_permissions WHERE permission_id = ?";
        return executeQuery(sql, permissionId);
    }

    public RolePermission findById(int roleId) {
        // For composite key tables, this is placeholder
        return null;
    }

    public Long insert(RolePermission rp) {
        String sql = "INSERT INTO role_permissions (role_id, permission_id) VALUES (?, ?)";
        executeInsertAndReturnId(sql, rp.getRoleId(), rp.getPermissionId());
        return null; // No generated ID for composite keys
    }

    public boolean update(RolePermission rp) {
        // Cannot update composite key
        return false;
    }

    public boolean softDelete(int roleId) {
        String sql = "DELETE FROM role_permissions WHERE role_id = ?";
        return executeUpdate(sql, roleId);
    }

    public boolean deleteByRoleAndPermission(int roleId, int permissionId) {
        String sql = "DELETE FROM role_permissions WHERE role_id = ? AND permission_id = ?";
        return executeUpdate(sql, roleId, permissionId);
    }
}
