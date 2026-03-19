package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.DepartmentDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;

public class DepartmentDAO extends BaseDAO<Department> {

    private DepartmentDTO mapToDTO(ResultSet rs) throws SQLException {
        DepartmentDTO dto = new DepartmentDTO();
        dto.setId(rs.getInt("id"));
        dto.setCode(rs.getString("code"));
        dto.setName(rs.getString("name"));
        dto.setDescription(rs.getString("description"));
        dto.setStatus(DepartmentStatus.fromValue(rs.getInt("status")));
        return dto;
    }

    @Override
    protected Department mapResultSet(ResultSet rs) throws SQLException {
        Department department = new Department();
        department.setId(rs.getInt("id"));
        department.setCode(rs.getString("code"));
        department.setName(rs.getString("name"));
        department.setDescription(rs.getString("description"));
        department.setStatus(DepartmentStatus.fromValue(rs.getInt("status")));
        department.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            department.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            department.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return department;
    }

    public List<Department> findAll() {
        String sql = "SELECT * FROM departments";
        sql = addNotDeletedCondition(sql) + " ORDER BY id ASC";
        return executeQuery(sql);
    }

    public List<DepartmentDTO> findAllDTO() {
        String sql = "SELECT * FROM departments";
        sql = addNotDeletedCondition(sql) + " ORDER BY id ASC";
        return executeQuery(sql, this::mapToDTO);
    }

    public boolean insert(Department department) {
        String sql = """
                    INSERT INTO departments (code, name, description, status)
                    VALUES (?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                department.getCode(),
                department.getName(),
                department.getDescription(),
                department.getStatus().getValue());
    }

    public boolean update(Department department) {
        String sql = """
                    UPDATE departments
                    SET code=?, name=?, description=?, status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                department.getCode(),
                department.getName(),
                department.getDescription(),
                department.getStatus().getValue(),
                department.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE departments SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Department findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM departments WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Department findByCode(String code) {
        return executeQuerySingle(
                "SELECT * FROM departments WHERE code=? AND deleted_at IS NULL",
                code);
    }

    public List<Department> findByStatus(DepartmentStatus status) {
        return executeQuery(
                "SELECT * FROM departments WHERE status=? AND deleted_at IS NULL ORDER BY id",
                status.getValue());
    }

    public boolean existsByCode(String code, Integer excludeId) {
        String sql = "SELECT COUNT(*) FROM departments WHERE code = ? AND deleted_at IS NULL";
        List<Object> params = new ArrayList<>();
        params.add(code.trim());
        if (excludeId != null) {
            sql += " AND id != ?";
            params.add(excludeId);
        }
        Long count = executeScalar(sql, params.toArray());
        return count != null && count > 0;
    }

    public List<Department> search(String keyword, String codeFilter, DepartmentStatus status) {
        StringBuilder sql = new StringBuilder("""
                    SELECT *
                    FROM departments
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

        if (codeFilter != null && !codeFilter.isEmpty()) {
            sql.append(" AND code = ?");
            params.add(codeFilter);
        }

        if (status != null) {
            sql.append(" AND status = ?");
            params.add(status.getValue());
        }

        sql.append(" ORDER BY id");

        return executeQuery(sql.toString(), this::mapResultSet, params.toArray());
    }

    public List<DepartmentDTO> searchDTO(String keyword, String codeFilter, DepartmentStatus status) {
        StringBuilder sql = new StringBuilder("""
                    SELECT *
                    FROM departments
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

        if (codeFilter != null && !codeFilter.isEmpty()) {
            sql.append(" AND code = ?");
            params.add(codeFilter);
        }

        if (status != null) {
            sql.append(" AND status = ?");
            params.add(status.getValue());
        }

        sql.append(" ORDER BY id");

        return executeQuery(sql.toString(), this::mapToDTO, params.toArray());
    }
}
