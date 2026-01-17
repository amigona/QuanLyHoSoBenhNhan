package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;

public class PermissionDAO extends BaseDAO<Permission> {

    @Override
    protected Permission mapResultSet(ResultSet rs) throws SQLException {
        Permission permission = new Permission();
        permission.setId(rs.getInt("id"));
        permission.setPermissionName(rs.getString("permission_name"));
        return permission;
    }

    public boolean insert(Permission permission) {
        String sql = """
                    INSERT INTO permissions (permission_name)
                    VALUES (?)
                """;
        return executeUpdate(
                sql,
                permission.getPermissionName());
    }

    public boolean update(Permission permission) {
        String sql = """
                    UPDATE permissions
                    SET permission_name=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                permission.getPermissionName(),
                permission.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE permissions SET is_deleted=1 WHERE id=?",
                id);
    }

    public Permission findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM permissions WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Permission> findAll() {
        return executeQuery(
                "SELECT * FROM permissions WHERE is_deleted=0");
    }
}