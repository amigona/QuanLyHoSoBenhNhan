package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.RolePermission;

public class RolePermissionDAO extends BaseDAO<RolePermission> {

    @Override
    protected RolePermission mapResultSet(ResultSet rs) throws SQLException {
        RolePermission rp = new RolePermission();
        rp.setRoleId(rs.getInt("role_id"));
        rp.setPermissionId(rs.getInt("permission_id"));
        return rp;
    }

    public boolean insert(RolePermission rolePermission) {
        String sql = """
                    INSERT INTO role_permissions (role_id, permission_id)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                rolePermission.getRoleId(),
                rolePermission.getPermissionId());
    }

    public boolean deleteByRoleId(int roleId) {
        return executeUpdate(
                "DELETE FROM role_permissions WHERE role_id=?",
                roleId);
    }

    public boolean deleteByPermissionId(int permissionId) {
        return executeUpdate(
                "DELETE FROM role_permissions WHERE permission_id=?",
                permissionId);
    }

    public boolean exists(int roleId, int permissionId) {
        String sql = """
                    SELECT 1 FROM role_permissions
                    WHERE role_id=? AND permission_id=?
                """;
        List<RolePermission> result = executeQuery(sql, roleId, permissionId);
        return !result.isEmpty();
    }

    public List<RolePermission> findByRoleId(int roleId) {
        return executeQuery(
                "SELECT * FROM role_permissions WHERE role_id=?",
                roleId);
    }

    public List<RolePermission> findByPermissionId(int permissionId) {
        return executeQuery(
                "SELECT * FROM role_permissions WHERE permission_id=?",
                permissionId);
    }

    public boolean grantPermission(int roleId, int permissionId) {
        if (exists(roleId, permissionId)) {
            return true;
        }
        return insert(new RolePermission(roleId, permissionId));
    }

    public boolean revokePermission(int roleId, int permissionId) {
        String sql = """
                    DELETE FROM role_permissions
                    WHERE role_id=? AND permission_id=?
                """;
        return executeUpdate(sql, roleId, permissionId);
    }
}
