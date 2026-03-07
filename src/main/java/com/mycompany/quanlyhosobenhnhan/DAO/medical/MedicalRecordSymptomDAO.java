package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordSymptom;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MedicalRecordSymptomDAO extends BaseDAO<MedicalRecordSymptom> {

    @Override
    protected MedicalRecordSymptom mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecordSymptom mrs = new MedicalRecordSymptom();
        mrs.setMedicalRecordId(rs.getInt("medical_record_id"));
        mrs.setSymptomId(rs.getInt("symptom_id"));
        return mrs;
    }

    public List<MedicalRecordSymptom> findAll() {
        String sql = "SELECT * FROM medical_record_symptoms";
        return executeQuery(sql);
    }

    public List<MedicalRecordSymptom> findByMedicalRecordId(int medicalRecordId) {
        String sql = "SELECT * FROM medical_record_symptoms WHERE medical_record_id = ?";
        return executeQuery(sql, medicalRecordId);
    }

    public List<MedicalRecordSymptom> findBySymptomId(int symptomId) {
        String sql = "SELECT * FROM medical_record_symptoms WHERE symptom_id = ?";
        return executeQuery(sql, symptomId);
    }

    public MedicalRecordSymptom findById(int medicalRecordId) {
        // For composite key tables, this is placeholder
        return null;
    }

    public Long insert(MedicalRecordSymptom mrs) {
        String sql = "INSERT INTO medical_record_symptoms (medical_record_id, symptom_id) VALUES (?, ?)";
        executeInsertAndReturnId(sql, mrs.getMedicalRecordId(), mrs.getSymptomId());
        return null; // No generated ID for composite keys
    }

    public boolean update(MedicalRecordSymptom mrs) {
        // Cannot update composite key
        return false;
    }

    public boolean softDelete(int medicalRecordId) {
        String sql = "DELETE FROM medical_record_symptoms WHERE medical_record_id = ?";
        return executeUpdate(sql, medicalRecordId);
    }

    public boolean deleteByMedicalRecordAndSymptom(int medicalRecordId, int symptomId) {
        String sql = "DELETE FROM medical_record_symptoms WHERE medical_record_id = ? AND symptom_id = ?";
        return executeUpdate(sql, medicalRecordId, symptomId);
    }
}
