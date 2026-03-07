package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.DiseaseSymptom;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DiseaseSymptomDAO extends BaseDAO<DiseaseSymptom> {

    @Override
    protected DiseaseSymptom mapResultSet(ResultSet rs) throws SQLException {
        DiseaseSymptom ds = new DiseaseSymptom();
        ds.setdiseaseId(rs.getInt("disease_id"));
        ds.setSymptomId(rs.getInt("symptom_id"));
        return ds;
    }

    public List<DiseaseSymptom> findAll() {
        String sql = "SELECT * FROM disease_symptoms";
        return executeQuery(sql);
    }

    public List<DiseaseSymptom> findByDiseaseId(int diseaseId) {
        String sql = "SELECT * FROM disease_symptoms WHERE disease_id = ?";
        return executeQuery(sql, diseaseId);
    }

    public List<DiseaseSymptom> findBySymptomId(int symptomId) {
        String sql = "SELECT * FROM disease_symptoms WHERE symptom_id = ?";
        return executeQuery(sql, symptomId);
    }

    public DiseaseSymptom findById(int diseaseId) {
        // For composite key tables, this is placeholder
        return null;
    }

    public Long insert(DiseaseSymptom ds) {
        String sql = "INSERT INTO disease_symptoms (disease_id, symptom_id) VALUES (?, ?)";
        executeInsertAndReturnId(sql, ds.getdiseaseId(), ds.getSymptomId());
        return null; // No generated ID for composite keys
    }

    public boolean update(DiseaseSymptom ds) {
        // Cannot update composite key
        return false;
    }

    public boolean softDelete(int diseaseId) {
        String sql = "DELETE FROM disease_symptoms WHERE disease_id = ?";
        return executeUpdate(sql, diseaseId);
    }

    public boolean deleteByDiseaseAndSymptom(int diseaseId, int symptomId) {
        String sql = "DELETE FROM disease_symptoms WHERE disease_id = ? AND symptom_id = ?";
        return executeUpdate(sql, diseaseId, symptomId);
    }
}
