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
        ds.setDiseaseId(rs.getInt("disease_id"));
        ds.setSymptomId(rs.getInt("symptom_id"));
        return ds;
    }

    public boolean insert(DiseaseSymptom ds) {
        String sql = "INSERT INTO disease_symptoms (disease_id, symptom_id) VALUES (?, ?)";
        return executeUpdate(sql, ds.getDiseaseId(), ds.getSymptomId());
    }

    public boolean delete(DiseaseSymptom ds) {
        return executeUpdate("DELETE FROM disease_symptoms WHERE disease_id=? AND symptom_id=?",
                ds.getDiseaseId(), ds.getSymptomId());
    }

    public List<DiseaseSymptom> findAll() {
        return executeQuery("SELECT * FROM disease_symptoms");
    }
}
