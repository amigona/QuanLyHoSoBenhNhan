package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.enums.MedicalRecordStatus;
import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;

public class MedicalRecordDAO extends BaseDAO<MedicalRecord> {

    private final String ALL_COLUMNS = "id, patient_id, doctor_id, appointment_id, visit_date, symptoms_note, diagnosis_note, status, created_at, updated_at, deleted_at";

    @Override
    protected MedicalRecord mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setId(rs.getInt("id"));
        medicalRecord.setPatientId(rs.getInt("patient_id"));
        medicalRecord.setDoctorId(rs.getInt("doctor_id"));
        medicalRecord.setAppointmentId(rs.getInt("appointment_id"));
        medicalRecord.setVisitDate(rs.getObject("visit_date", LocalDateTime.class));
        medicalRecord.setSymptomsNote(rs.getString("symptoms_note"));
        medicalRecord.setDiagnosisNote(rs.getString("diagnosis_note"));
        medicalRecord.setStatus(MedicalRecordStatus.fromValue(rs.getInt("status")));
        medicalRecord.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            medicalRecord.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            medicalRecord.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return medicalRecord;
    }

    public boolean insert(MedicalRecord medicalRecord) {
        String sql = """
                    INSERT INTO medical_records (patient_id, doctor_id, appointment_id, visit_date, symptoms_note, diagnosis_note, status)
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                medicalRecord.getPatientId(),
                medicalRecord.getDoctorId(),
                medicalRecord.getAppointmentId(),
                medicalRecord.getVisitDate(),
                medicalRecord.getSymptomsNote(),
                medicalRecord.getDiagnosisNote(),
                medicalRecord.getStatus().getValue());
    }

    public Long insertAndReturnId(MedicalRecord medicalRecord) {
        String sql = """
                    INSERT INTO medical_records (patient_id, doctor_id, appointment_id, visit_date, symptoms_note, diagnosis_note, status)
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        return executeInsertAndReturnId(
                sql,
                medicalRecord.getPatientId(),
                medicalRecord.getDoctorId(),
                medicalRecord.getAppointmentId(),
                medicalRecord.getVisitDate(),
                medicalRecord.getSymptomsNote(),
                medicalRecord.getDiagnosisNote(),
                medicalRecord.getStatus().getValue());
    }

    public boolean update(MedicalRecord medicalRecord) {
        String sql = """
                    UPDATE medical_records
                    SET patient_id=?, doctor_id=?, appointment_id=?, visit_date=?, symptoms_note=?, diagnosis_note=?, status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                medicalRecord.getPatientId(),
                medicalRecord.getDoctorId(),
                medicalRecord.getAppointmentId(),
                medicalRecord.getVisitDate(),
                medicalRecord.getSymptomsNote(),
                medicalRecord.getDiagnosisNote(),
                medicalRecord.getStatus().getValue(),
                medicalRecord.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE medical_records SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public MedicalRecord findById(int id) {
        return executeQuerySingle(
                "SELECT " + ALL_COLUMNS + " FROM medical_records WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public List<MedicalRecord> findAll() {
        return executeQuery(
                "SELECT " + ALL_COLUMNS + " FROM medical_records WHERE deleted_at IS NULL ORDER BY created_at DESC");
    }

    public List<MedicalRecord> findByPatientId(int patientId) {
        return executeQuery(
                "SELECT " + ALL_COLUMNS + " FROM medical_records WHERE patient_id=? AND deleted_at IS NULL ORDER BY created_at DESC",
                patientId);
    }

    public List<MedicalRecord> findByDoctorId(int doctorId) {
        return executeQuery(
                "SELECT " + ALL_COLUMNS + " FROM medical_records WHERE doctor_id=? AND deleted_at IS NULL ORDER BY created_at DESC",
                doctorId);
    }

    public MedicalRecord findByAppointmentId(int appointmentId) {
        return executeQuerySingle(
                "SELECT " + ALL_COLUMNS + " FROM medical_records WHERE appointment_id=? AND deleted_at IS NULL",
                appointmentId);
    }

    public MedicalRecord findLatestByPatientId(int patientId) {
        return executeQuerySingle(
                "SELECT " + ALL_COLUMNS + " FROM medical_records WHERE patient_id=? AND deleted_at IS NULL ORDER BY created_at DESC LIMIT 1",
                patientId);
    }

    public boolean updateStatus(int recordId, com.mycompany.quanlyhosobenhnhan.enums.MedicalRecordStatus completed) {
        String sql = """
                    UPDATE medical_records
                    SET status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                completed.getValue(),
                recordId);
    }
}
