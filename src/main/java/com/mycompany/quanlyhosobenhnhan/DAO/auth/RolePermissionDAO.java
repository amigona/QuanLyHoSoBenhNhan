package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.RolePermission;

public class RolePermissionDAO extends BaseDAO<RolePermission> {

    private static final String TABLE = "role_permissions";

    @Override
    protected RolePermission mapResultSet(ResultSet rs) throws SQLException {
        RolePermission rp = new RolePermission();
        rp.setRoleId(rs.getInt("role_id"));
        rp.setPermissionId(rs.getInt("permission_id"));
        return rp;
    }

    public List<RolePermission> findByRoleId(int roleId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE role_id = ?";
        return executeQuery(sql, roleId);
    }

    public List<RolePermission> findByPermissionId(int permissionId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE permission_id = ?";
        return executeQuery(sql, permissionId);
    }

    public List<RolePermission> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;
        return executeQuery(sql);
    }

    public int insert(RolePermission rp) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (role_id, permission_id) VALUES (?, ?)";
        return Math.toIntExact(executeInsertAndReturnId(sql, rp.getRoleId(), rp.getPermissionId()));
    }

    public void delete(int roleId, int permissionId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE role_id = ? AND permission_id = ?";
        executeUpdate(sql, roleId, permissionId);
    }
}
