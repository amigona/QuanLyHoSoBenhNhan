package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.Disease;

public class DiseaseDAO extends BaseDAO<Disease> {

    @Override
    protected Disease mapResultSet(ResultSet rs) throws SQLException {
        Disease disease = new Disease();
        disease.setId(rs.getInt("id"));
        disease.setCode(rs.getString("code"));
        disease.setName(rs.getString("name"));
        disease.setDescription(rs.getString("description"));
        disease.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            disease.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            disease.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return disease;
    }

    public boolean insert(Disease disease) {
        String sql = """
                    INSERT INTO diseases (code, name, description)
                    VALUES (?, ?, ?)
                """;
        return executeUpdate(
                sql,
                disease.getCode(),
                disease.getName(),
                disease.getDescription());
    }

    public boolean update(Disease disease) {
        String sql = """
                    UPDATE diseases
                    SET code=?, name=?, description=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                disease.getCode(),
                disease.getName(),
                disease.getDescription(),
                disease.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE diseases SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Disease findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM diseases WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Disease findByCode(String code) {
        return executeQuerySingle(
                "SELECT * FROM diseases WHERE code=? AND deleted_at IS NULL",
                code);
    }

    public List<Disease> findAll() {
        return executeQuery(
                "SELECT * FROM diseases WHERE deleted_at IS NULL ORDER BY name");
    }

    public List<Disease> searchByName(String name) {
        return executeQuery(
                "SELECT * FROM diseases WHERE (name LIKE ? OR code LIKE ?) AND deleted_at IS NULL ORDER BY name",
                "%" + name + "%", "%" + name + "%");
    }
}
