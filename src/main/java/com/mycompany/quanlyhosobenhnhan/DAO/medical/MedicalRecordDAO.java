package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;
import com.mycompany.quanlyhosobenhnhan.enums.MedicalRecordStatus;

public class MedicalRecordDAO extends BaseDAO<MedicalRecord> {

    @Override
    protected MedicalRecord mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setId(rs.getInt("id"));
        medicalRecord.setAppointmentId(rs.getInt("appointment_id"));
        medicalRecord.setPatientId(rs.getInt("patient_id"));
        medicalRecord.setDoctorId(rs.getInt("doctor_id"));
        medicalRecord.setVisitDate(rs.getTimestamp("visit_date").toLocalDateTime());
        medicalRecord.setSymptomsNote(rs.getString("symptoms_note"));
        medicalRecord.setDiagnosisNote(rs.getString("diagnosis_note"));
        medicalRecord.setStatus(MedicalRecordStatus.valueOf(rs.getString("status")));
        return medicalRecord;
    }

    public boolean insert(MedicalRecord medicalRecord) {
        String sql = """
                    INSERT INTO medical_records (appointment_id, patient_id, doctor_id, visit_date, symptoms_note, diagnosis_note, status)
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                medicalRecord.getAppointmentId(),
                medicalRecord.getPatientId(),
                medicalRecord.getDoctorId(),
                medicalRecord.getVisitDate(),
                medicalRecord.getSymptomsNote(),
                medicalRecord.getDiagnosisNote(),
                medicalRecord.getStatus().name());
    }

    public boolean update(MedicalRecord medicalRecord) {
        String sql = """
                    UPDATE medical_records
                    SET appointment_id=?, patient_id=?, doctor_id=?, visit_date=?, symptoms_note=?, diagnosis_note=?, status=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                medicalRecord.getAppointmentId(),
                medicalRecord.getPatientId(),
                medicalRecord.getDoctorId(),
                medicalRecord.getVisitDate(),
                medicalRecord.getSymptomsNote(),
                medicalRecord.getDiagnosisNote(),
                medicalRecord.getStatus().name(),
                medicalRecord.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE medical_records SET is_deleted=1 WHERE id=?",
                id);
    }

    public MedicalRecord findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM medical_records WHERE id=? AND is_deleted=0",
                id);
    }

    public List<MedicalRecord> findAll() {
        return executeQuery(
                "SELECT * FROM medical_records WHERE is_deleted=0");
    }
}