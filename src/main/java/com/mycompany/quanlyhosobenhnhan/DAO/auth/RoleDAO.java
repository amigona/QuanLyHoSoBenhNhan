package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

public class RoleDAO extends BaseDAO<Role> {

    @Override
    protected Role mapResultSet(ResultSet rs) throws SQLException {
        Role role = new Role();
        role.setId(rs.getInt("id"));
        role.setRoleName(rs.getString("role_name"));
        role.setDescription(rs.getString("description"));
        return role;
    }

    public boolean insert(Role role) {
        String sql = """
                    INSERT INTO roles (role_name, description)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                role.getRoleName(),
                role.getDescription());
    }

    public boolean update(Role role) {
        String sql = """
                    UPDATE roles
                    SET role_name=?, description=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                role.getRoleName(),
                role.getDescription(),
                role.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE roles SET is_deleted=1 WHERE id=?",
                id);
    }

    public Role findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM roles WHERE id=? AND (is_deleted IS NULL OR is_deleted=0)",
                id);
    }

    public List<Role> findAll() {
        return executeQuery(
                "SELECT * FROM roles WHERE (is_deleted IS NULL OR is_deleted=0)");
    }
}