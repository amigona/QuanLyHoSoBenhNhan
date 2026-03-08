package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Specialization;
import com.mycompany.quanlyhosobenhnhan.enums.SpecializationStatus;

public class SpecializationDAO extends BaseDAO<Specialization> {

    @Override
    protected Specialization mapResultSet(ResultSet rs) throws SQLException {
        Specialization specialization = new Specialization();
        specialization.setId(rs.getInt("id"));
        specialization.setDepartmentId(rs.getInt("department_id"));
        specialization.setCode(rs.getString("code"));
        specialization.setName(rs.getString("name"));
        specialization.setDescription(rs.getString("description"));
        specialization.setStatus(SpecializationStatus.fromValue(rs.getInt("status")));
        specialization.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            specialization.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            specialization.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return specialization;
    }

    public boolean insert(Specialization specialization) {
        String sql = """
                    INSERT INTO specializations (department_id, code, name, description, status)
                    VALUES (?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                specialization.getDepartmentId(),
                specialization.getCode(),
                specialization.getName(),
                specialization.getDescription(),
                specialization.getStatus().getValue());
    }

    public boolean update(Specialization specialization) {
        String sql = """
                    UPDATE specializations
                    SET department_id=?, code=?, name=?, description=?, status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                specialization.getDepartmentId(),
                specialization.getCode(),
                specialization.getName(),
                specialization.getDescription(),
                specialization.getStatus().getValue(),
                specialization.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE specializations SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Specialization findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM specializations WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Specialization findByCode(String code) {
        return executeQuerySingle(
                "SELECT * FROM specializations WHERE code=? AND deleted_at IS NULL",
                code);
    }

    public List<Specialization> findAll() {
        return executeQuery(
                "SELECT * FROM specializations WHERE deleted_at IS NULL ORDER BY id");
    }

    public List<Specialization> findByDepartmentId(int departmentId) {
        return executeQuery(
                "SELECT * FROM specializations WHERE department_id=? AND deleted_at IS NULL ORDER BY id",
                departmentId);
    }

    public List<Specialization> findByStatus(SpecializationStatus status) {
        return executeQuery(
                "SELECT * FROM specializations WHERE status=? AND deleted_at IS NULL ORDER BY id",
                status.getValue());
    }
}
