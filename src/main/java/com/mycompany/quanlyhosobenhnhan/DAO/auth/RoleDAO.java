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
        role.setCode(rs.getString("code"));
        role.setName(rs.getString("name"));
        role.setDescription(rs.getString("description"));

        if (rs.getTimestamp("created_at") != null)
            role.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

        if (rs.getTimestamp("updated_at") != null)
            role.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());

        if (rs.getTimestamp("deleted_at") != null)
            role.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());

        return role;
    }

    public boolean insert(Role role) {

        String sql = """
                INSERT INTO roles (code, name, description)
                VALUES (?, ?, ?)
                """;

        return executeUpdate(
                sql,
                role.getCode(),
                role.getName(),
                role.getDescription());
    }

    public boolean update(Role role) {

        String sql = """
                UPDATE roles
                SET code=?, name=?, description=?, updated_at=CURRENT_TIMESTAMP
                WHERE id=? AND deleted_at IS NULL
                """;

        return executeUpdate(
                sql,
                role.getCode(),
                role.getName(),
                role.getDescription(),
                role.getId());
    }

    public boolean deleteById(int id) {

        return executeUpdate(
                "UPDATE roles SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Role findById(int id) {

        return executeQuerySingle(
                addNotDeletedCondition("SELECT * FROM roles WHERE id=?"),
                id);
    }

    public Role findByCode(String code) {

        return executeQuerySingle(
                addNotDeletedCondition("SELECT * FROM roles WHERE code=?"),
                code);
    }

    public List<Role> findAll() {
        String sql = "SELECT * FROM roles";
        sql = addNotDeletedCondition(sql);
        sql += " ORDER BY id";

        return executeQuery(sql);
    }
}