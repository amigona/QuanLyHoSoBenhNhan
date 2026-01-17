package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.auth.RolePermission;

public class RolePermissionDAO extends BaseDAO<RolePermission> {

    @Override
    protected RolePermission mapResultSet(ResultSet rs) throws SQLException {
        RolePermission rolePermission = new RolePermission();
        rolePermission.setId(rs.getInt("id"));
        rolePermission.setRoleId(rs.getInt("role_id"));
        rolePermission.setPermissionId(rs.getInt("permission_id"));
        return rolePermission;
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

    public boolean update(RolePermission rolePermission) {
        String sql = """
                    UPDATE role_permissions
                    SET role_id=?, permission_id=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                rolePermission.getRoleId(),
                rolePermission.getPermissionId(),
                rolePermission.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE role_permissions SET is_deleted=1 WHERE id=?",
                id);
    }

    public RolePermission findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM role_permissions WHERE id=? AND is_deleted=0",
                id);
    }

    public List<RolePermission> findAll() {
        return executeQuery(
                "SELECT * FROM role_permissions WHERE is_deleted=0");
    }
}