package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RoleDAO extends BaseDAO<Role> {

    @Override
    protected Role mapResultSet(ResultSet rs) throws SQLException {
        Role role = new Role();
        role.setId(rs.getInt("id"));
        role.setRoleName(rs.getString("role_name"));
        role.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        role.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        role.setIsDeleted(rs.getBoolean("is_deleted"));
        role.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return role;
    }

    public List<Role> findAll() {
        String sql = "SELECT * FROM roles WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Role findById(int id) {
        String sql = "SELECT * FROM roles WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Role findByName(String roleName) {
        String sql = "SELECT * FROM roles WHERE role_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, roleName);
    }

    public Long insert(Role role) {
        String sql = "INSERT INTO roles (role_name, created_at, is_deleted) VALUES (?, NOW(), false)";
        return executeInsertAndReturnId(sql, role.getRoleName());
    }

    public boolean update(Role role) {
        String sql = "UPDATE roles SET role_name = ?, updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, role.getRoleName(), role.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE roles SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
