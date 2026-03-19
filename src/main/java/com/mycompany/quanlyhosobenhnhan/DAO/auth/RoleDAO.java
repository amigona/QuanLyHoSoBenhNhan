package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.RoleDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

public class RoleDAO extends BaseDAO<Role> {

    private RoleDTO mapToDTO(ResultSet rs) throws SQLException {
        RoleDTO dto = new RoleDTO();
        dto.setId(rs.getInt("id"));
        dto.setCode(rs.getString("code"));
        dto.setName(rs.getString("name"));
        dto.setDescription(rs.getString("description"));
        return dto;
    }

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

    public List<RoleDTO> findAllDTO() {
        String sql = "SELECT * FROM roles";
        sql = addNotDeletedCondition(sql) + " ORDER BY id ASC";
        return executeQuery(sql, this::mapToDTO);
    }

    public List<RoleDTO> searchDTO(String keyword) {
        StringBuilder sql = new StringBuilder("""
                SELECT *
                FROM roles
                WHERE deleted_at IS NULL
                """);
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (code LIKE ? OR name LIKE ? OR description LIKE ?)");
            String like = "%" + keyword + "%";
            params.add(like);
            params.add(like);
            params.add(like);
        }

        sql.append(" ORDER BY id");

        return executeQuery(sql.toString(), this::mapToDTO, params.toArray());
    }
}
