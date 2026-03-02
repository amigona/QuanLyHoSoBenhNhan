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

    public boolean insert(RolePermission rp) {
        String sql = """
                    INSERT INTO role_permissions (role_id, permission_id)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                rp.getRoleId(),
                rp.getPermissionId());
    }

    public boolean delete(int roleId, int permissionId) {
        String sql = """
                    DELETE FROM role_permissions
                    WHERE role_id=? AND permission_id=?
                """;
        return executeUpdate(sql, roleId, permissionId);
    }

    public List<RolePermission> findByRoleId(int roleId) {
        return executeQuery(
                "SELECT * FROM role_permissions WHERE role_id=?",
                roleId);
    }
}
