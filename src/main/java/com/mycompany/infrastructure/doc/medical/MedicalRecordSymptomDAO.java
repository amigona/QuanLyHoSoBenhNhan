package com.mycompany.infrastructure.doc.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordSymptom;

public class MedicalRecordSymptomDAO extends BaseDAO<MedicalRecordSymptom> {

    private static final String TABLE = "medical_record_symptoms";

    @Override
    protected MedicalRecordSymptom mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecordSymptom mrs = new MedicalRecordSymptom();
        mrs.setMedicalRecordId(rs.getInt("medical_record_id"));
        mrs.setSymptomId(rs.getInt("symptom_id"));
        return mrs;
    }

    public List<MedicalRecordSymptom> findByMedicalRecordId(int medicalRecordId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE medical_record_id = ?";
        return executeQuery(sql, medicalRecordId);
    }

    public List<MedicalRecordSymptom> findBySymptomId(int symptomId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE symptom_id = ?";
        return executeQuery(sql, symptomId);
    }

    public List<MedicalRecordSymptom> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;
        return executeQuery(sql);
    }

    public void insert(MedicalRecordSymptom mrs) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (medical_record_id, symptom_id) VALUES (?, ?)";
        executeUpdate(sql, mrs.getMedicalRecordId(), mrs.getSymptomId());
    }

    public void delete(int medicalRecordId, int symptomId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE medical_record_id = ? AND symptom_id = ?";
        executeUpdate(sql, medicalRecordId, symptomId);
    }
}
