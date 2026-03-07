package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.Symptom;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class SymptomDAO extends BaseDAO<Symptom> {

    @Override
    protected Symptom mapResultSet(ResultSet rs) throws SQLException {
        Symptom symptom = new Symptom();
        symptom.setId(rs.getInt("id"));
        symptom.setSymptomName(rs.getString("symptom_name"));
        symptom.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        symptom.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        symptom.setIsDeleted(rs.getBoolean("is_deleted"));
        symptom.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return symptom;
    }

    public List<Symptom> findAll() {
        String sql = "SELECT * FROM symptoms WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Symptom findById(int id) {
        String sql = "SELECT * FROM symptoms WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Symptom findByName(String symptomName) {
        String sql = "SELECT * FROM symptoms WHERE symptom_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, symptomName);
    }

    public Long insert(Symptom symptom) {
        String sql = "INSERT INTO symptoms (symptom_name, created_at, is_deleted) VALUES (?, NOW(), false)";
        return executeInsertAndReturnId(sql, symptom.getSymptomName());
    }

    public boolean update(Symptom symptom) {
        String sql = "UPDATE symptoms SET symptom_name = ?, updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, symptom.getSymptomName(), symptom.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE symptoms SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
