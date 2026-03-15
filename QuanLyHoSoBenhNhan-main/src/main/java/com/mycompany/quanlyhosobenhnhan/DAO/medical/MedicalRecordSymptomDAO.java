package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordSymptom;

public class MedicalRecordSymptomDAO extends BaseDAO<MedicalRecordSymptom> {

    @Override
    protected MedicalRecordSymptom mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecordSymptom symptom = new MedicalRecordSymptom();
        symptom.setId(rs.getInt("id"));
        symptom.setMedicalRecordId(rs.getInt("medical_record_id"));
        symptom.setSymptom(rs.getString("symptom"));
        return symptom;
    }

    public boolean insert(MedicalRecordSymptom symptom) {
        String sql = """
                    INSERT INTO medical_record_symptoms (medical_record_id, symptom)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                symptom.getMedicalRecordId(),
                symptom.getSymptom());
    }

    public boolean update(MedicalRecordSymptom symptom) {
        String sql = """
                    UPDATE medical_record_symptoms
                    SET symptom=?
                    WHERE id=?
                """;
        return executeUpdate(
                sql,
                symptom.getSymptom(),
                symptom.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "DELETE FROM medical_record_symptoms WHERE id=?",
                id);
    }

    public boolean deleteByMedicalRecordId(int medicalRecordId) {
        return executeUpdate(
                "DELETE FROM medical_record_symptoms WHERE medical_record_id=?",
                medicalRecordId);
    }

    public MedicalRecordSymptom findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM medical_record_symptoms WHERE id=?",
                id);
    }

    public List<MedicalRecordSymptom> findAll() {
        return executeQuery(
                "SELECT * FROM medical_record_symptoms");
    }

    public List<MedicalRecordSymptom> findByMedicalRecordId(int medicalRecordId) {
        return executeQuery(
                "SELECT * FROM medical_record_symptoms WHERE medical_record_id=?",
                medicalRecordId);
    }

    public boolean insertBatch(int medicalRecordId, List<String> symptoms) {
        boolean success = true;
        for (String symptom : symptoms) {
            MedicalRecordSymptom s = new MedicalRecordSymptom(medicalRecordId, symptom);
            if (!insert(s)) {
                success = false;
            }
        }
        return success;
    }
}
