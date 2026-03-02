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

    public boolean insert(MedicalRecordSymptom mrs) {
        String sql = "INSERT INTO medical_record_symptoms (medical_record_id, symptom_id) VALUES (?, ?)";
        return executeUpdate(sql, mrs.getMedicalRecordId(), mrs.getSymptomId());
    }

    public boolean delete(MedicalRecordSymptom mrs) {
        return executeUpdate("DELETE FROM medical_record_symptoms WHERE medical_record_id=? AND symptom_id=?",
                mrs.getMedicalRecordId(), mrs.getSymptomId());
    }

    public List<MedicalRecordSymptom> findAll() {
        return executeQuery("SELECT * FROM medical_record_symptoms");
    }
}
