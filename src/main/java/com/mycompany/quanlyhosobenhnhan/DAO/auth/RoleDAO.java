package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

public class RoleDAO extends BaseDAO<Role> {

    private static final String TABLE = "roles";

    @Override
    protected Role mapResultSet(ResultSet rs) throws SQLException {
        Role role = new Role();
        role.setId(rs.getInt("id"));
        role.setRoleName(rs.getString("role_name"));
        role.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            role.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        role.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            role.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return role;
    }

    public Role findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Role findByName(String roleName) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE role_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, roleName);
    }

    public List<Role> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY role_name";
        return executeQuery(sql);
    }

    public int insert(Role role) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (role_name, created_at, is_deleted) " +
                "VALUES (?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql, role.getRoleName()));
    }

    public void update(Role role) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET role_name = ?, updated_at = NOW() WHERE id = ?";
        executeUpdate(sql, role.getRoleName(), role.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}