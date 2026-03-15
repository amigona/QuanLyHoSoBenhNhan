package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;

public class PermissionDAO extends BaseDAO<Permission> {

    @Override
    protected Permission mapResultSet(ResultSet rs) throws SQLException {
        Permission permission = new Permission();
        permission.setId(rs.getInt("id"));
        permission.setCode(rs.getString("code"));
        permission.setName(rs.getString("name"));
        permission.setDescription(rs.getString("description"));
        permission.setComponentClass(rs.getString("component_class"));
        permission.setDisplayOrder(rs.getInt("display_order"));
        permission.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            permission.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            permission.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return permission;
    }

    public boolean insert(Permission permission) {
        String sql = """
                    INSERT INTO permissions (code, name, description)
                    VALUES (?, ?, ?)
                """;
        return executeUpdate(
                sql,
                permission.getCode(),
                permission.getName(),
                permission.getDescription());
    }

    public boolean update(Permission permission) {
        String sql = """
                    UPDATE permissions
                    SET code=?, name=?, description=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                permission.getCode(),
                permission.getName(),
                permission.getDescription(),
                permission.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE permissions SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Permission findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM permissions WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Permission findByCode(String code) {
        return executeQuerySingle(
                "SELECT * FROM permissions WHERE code=? AND deleted_at IS NULL",
                code);
    }

    public List<Permission> findAll() {
        return executeQuery(
                "SELECT * FROM permissions WHERE deleted_at IS NULL ORDER BY id");
    }
}
