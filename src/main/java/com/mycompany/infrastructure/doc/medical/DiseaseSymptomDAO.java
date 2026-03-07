package com.mycompany.infrastructure.doc.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.DiseaseSymptom;

public class DiseaseSymptomDAO extends BaseDAO<DiseaseSymptom> {

    private static final String TABLE = "disease_symptoms";

    @Override
    protected DiseaseSymptom mapResultSet(ResultSet rs) throws SQLException {
        DiseaseSymptom ds = new DiseaseSymptom();
        ds.setDiseaseId(rs.getInt("disease_id"));
        ds.setSymptomId(rs.getInt("symptom_id"));
        return ds;
    }

    public List<DiseaseSymptom> findByDiseaseId(int diseaseId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE disease_id = ?";
        return executeQuery(sql, diseaseId);
    }

    public List<DiseaseSymptom> findBySymptomId(int symptomId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE symptom_id = ?";
        return executeQuery(sql, symptomId);
    }

    public List<DiseaseSymptom> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;
        return executeQuery(sql);
    }

    public void insert(DiseaseSymptom ds) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (disease_id, symptom_id) VALUES (?, ?)";
        executeUpdate(sql, ds.getDiseaseId(), ds.getSymptomId());
    }

    public void delete(int diseaseId, int symptomId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE disease_id = ? AND symptom_id = ?";
        executeUpdate(sql, diseaseId, symptomId);
    }
}
