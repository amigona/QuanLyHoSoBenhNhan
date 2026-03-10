package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;

public class MedicalRecordDAO extends BaseDAO<MedicalRecord> {

    @Override
    protected MedicalRecord mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setId(rs.getInt("id"));
        medicalRecord.setPatientId(rs.getInt("patient_id"));
        medicalRecord.setDoctorId(rs.getInt("doctor_id"));
        medicalRecord.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return medicalRecord;
    }

    public boolean insert(MedicalRecord medicalRecord) {
        String sql = """
                    INSERT INTO medical_records (patient_id, doctor_id)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                medicalRecord.getPatientId(),
                medicalRecord.getDoctorId());
    }

    public boolean update(MedicalRecord medicalRecord) {
        String sql = """
                    UPDATE medical_records
                    SET patient_id=?, doctor_id=?
                    WHERE id=?
                """;
        return executeUpdate(
                sql,
                medicalRecord.getPatientId(),
                medicalRecord.getDoctorId(),
                medicalRecord.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "DELETE FROM medical_records WHERE id=?",
                id);
    }

    public MedicalRecord findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM medical_records WHERE id=?",
                id);
    }

    public List<MedicalRecord> findAll() {
        return executeQuery(
                "SELECT * FROM medical_records ORDER BY created_at DESC");
    }

    public List<MedicalRecord> findByPatientId(int patientId) {
        return executeQuery(
                "SELECT * FROM medical_records WHERE patient_id=? ORDER BY created_at DESC",
                patientId);
    }

    public List<MedicalRecord> findByDoctorId(int doctorId) {
        return executeQuery(
                "SELECT * FROM medical_records WHERE doctor_id=? ORDER BY created_at DESC",
                doctorId);
    }

    public MedicalRecord findLatestByPatientId(int patientId) {
        return executeQuerySingle(
                "SELECT * FROM medical_records WHERE patient_id=? ORDER BY created_at DESC LIMIT 1",
                patientId);
    }
}
