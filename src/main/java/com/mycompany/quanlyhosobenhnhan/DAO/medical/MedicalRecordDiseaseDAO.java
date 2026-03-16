package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordDisease;

public class MedicalRecordDiseaseDAO extends BaseDAO<MedicalRecordDisease> {

    @Override
    protected MedicalRecordDisease mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecordDisease mrd = new MedicalRecordDisease();
        mrd.setId(rs.getInt("id"));
        mrd.setMedicalRecordId(rs.getInt("medical_record_id"));
        mrd.setDiseaseId(rs.getInt("disease_id"));
        mrd.setNote(rs.getString("note"));
        return mrd;
    }

    public boolean insert(MedicalRecordDisease mrd) {
        String sql = """
                    INSERT INTO medical_record_disease (medical_record_id, disease_id, note)
                    VALUES (?, ?, ?)
                """;
        return executeUpdate(
                sql,
                mrd.getMedicalRecordId(),
                mrd.getDiseaseId(),
                mrd.getNote());
    }

    public boolean deleteById(int id) {
        // Bảng này không có soft delete, xóa cứng
        return executeUpdate(
                "DELETE FROM medical_record_disease WHERE id=?",
                id);
    }

    public boolean deleteByMedicalRecordId(int medicalRecordId) {
        return executeUpdate(
                "DELETE FROM medical_record_disease WHERE medical_record_id=?",
                medicalRecordId);
    }

    public boolean deleteByRecordAndDiseaseId(int recordId, int diseaseId) {
        return executeUpdate(
                "DELETE FROM medical_record_disease WHERE medical_record_id=? AND disease_id=?",
                recordId, diseaseId);
    }

    public List<MedicalRecordDisease> findByMedicalRecordId(int medicalRecordId) {
        return executeQuery(
                "SELECT * FROM medical_record_disease WHERE medical_record_id=?",
                medicalRecordId);
    }
}