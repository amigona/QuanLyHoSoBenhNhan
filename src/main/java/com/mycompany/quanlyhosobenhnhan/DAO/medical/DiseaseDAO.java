package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.Disease;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DiseaseDAO extends BaseDAO<Disease> {

    @Override
    protected Disease mapResultSet(ResultSet rs) throws SQLException {
        Disease disease = new Disease();
        disease.setId(rs.getInt("id"));
        disease.setDiseaseName(rs.getString("disease_name"));
        disease.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        disease.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        disease.setIsDeleted(rs.getBoolean("is_deleted"));
        disease.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return disease;
    }

    public List<Disease> findAll() {
        String sql = "SELECT * FROM diseases WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Disease findById(int id) {
        String sql = "SELECT * FROM diseases WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Disease findByName(String diseaseName) {
        String sql = "SELECT * FROM diseases WHERE disease_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, diseaseName);
    }

    public Long insert(Disease disease) {
        String sql = "INSERT INTO diseases (disease_name, created_at, is_deleted) VALUES (?, NOW(), false)";
        return executeInsertAndReturnId(sql, disease.getDiseaseName());
    }

    public boolean update(Disease disease) {
        String sql = "UPDATE diseases SET disease_name = ?, updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, disease.getDiseaseName(), disease.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE diseases SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
