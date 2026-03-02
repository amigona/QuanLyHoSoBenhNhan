package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;

public class PermissionDAO extends BaseDAO<Permission> {

    @Override
    protected Permission mapResultSet(ResultSet rs) throws SQLException {
        Permission p = new Permission();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("permission_code"));
        p.setDescription(rs.getString("description"));
        return p;
    }

    public boolean insert(Permission permission) {
        String sql = """
                    INSERT INTO permissions (permission_code, description)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                permission.getName(),
                permission.getDescription());
    }

    public Permission findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM permissions WHERE id=?",
                id);
    }

    public List<Permission> findAll() {
        return executeQuery(
                "SELECT * FROM permissions");
    }

    public List<String> findPermissionNamesByUserId(int userId) {
        String sql = """
                    SELECT p.permission_code
                    FROM users u
                    JOIN roles r ON u.role_id = r.id
                    JOIN role_permissions rp ON r.id = rp.role_id
                    JOIN permissions p ON rp.permission_id = p.id
                    WHERE u.id = ?
                      AND (u.is_deleted IS NULL OR u.is_deleted = 0)
                      AND (r.is_deleted IS NULL OR r.is_deleted = 0)
                      AND (rp.is_deleted IS NULL OR rp.is_deleted = 0)
                      AND (p.is_deleted IS NULL OR p.is_deleted = 0)
                """;

        return executeQueryForSingleColumn(sql, userId);
    }

}
