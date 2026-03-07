package com.mycompany.infrastructure.doc.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.Disease;

public class DiseaseDAO extends BaseDAO<Disease> {

    private static final String TABLE = "diseases";

    @Override
    protected Disease mapResultSet(ResultSet rs) throws SQLException {
        Disease disease = new Disease();
        disease.setId(rs.getInt("id"));
        disease.setDiseaseName(rs.getString("disease_name"));
        disease.setDescription(rs.getString("description"));
        disease.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            disease.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        disease.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            disease.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return disease;
    }

    public Disease findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Disease findByName(String diseaseName) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE disease_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, diseaseName);
    }

    public List<Disease> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY disease_name";
        return executeQuery(sql);
    }

    public int insert(Disease disease) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (disease_name, description, created_at, is_deleted) " +
                "VALUES (?, ?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                disease.getDiseaseName(),
                disease.getDescription()));
    }

    public void update(Disease disease) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET disease_name = ?, description = ?, updated_at = NOW() WHERE id = ?";
        executeUpdate(sql,
                disease.getDiseaseName(),
                disease.getDescription(),
                disease.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}