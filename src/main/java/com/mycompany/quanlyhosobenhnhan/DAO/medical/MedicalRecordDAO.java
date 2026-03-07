package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class MedicalRecordDAO extends BaseDAO<MedicalRecord> {

    @Override
    protected MedicalRecord mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecord record = new MedicalRecord();
        record.setId(rs.getInt("id"));
        record.setAppointmentId(rs.getInt("appointment_id"));
        record.setPatientId(rs.getInt("patient_id"));
        record.setDoctorId(rs.getInt("doctor_id"));
        record.setSymptoms(rs.getString("symptoms"));
        record.setDiagnosis(rs.getString("diagnosis"));
        record.setNotes(rs.getString("notes"));
        record.setTotalAmount(rs.getBigDecimal("total_amount"));
        record.setPaidAmount(rs.getBigDecimal("paid_amount"));
        record.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        return record;
    }

    public List<MedicalRecord> findAll() {
        String sql = "SELECT * FROM medical_records";
        return executeQuery(sql);
    }

    public MedicalRecord findById(int id) {
        String sql = "SELECT * FROM medical_records WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<MedicalRecord> findByAppointmentId(int appointmentId) {
        String sql = "SELECT * FROM medical_records WHERE appointment_id = ?";
        return executeQuery(sql, appointmentId);
    }

    public List<MedicalRecord> findByPatientId(int patientId) {
        String sql = "SELECT * FROM medical_records WHERE patient_id = ?";
        return executeQuery(sql, patientId);
    }

    public List<MedicalRecord> findByDoctorId(int doctorId) {
        String sql = "SELECT * FROM medical_records WHERE doctor_id = ?";
        return executeQuery(sql, doctorId);
    }

    public Long insert(MedicalRecord record) {
        String sql = "INSERT INTO medical_records (appointment_id, patient_id, doctor_id, symptoms, diagnosis, notes, total_amount, paid_amount, created_at) "
                +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, NOW())";
        return executeInsertAndReturnId(sql, record.getAppointmentId(), record.getPatientId(),
                record.getDoctorId(), record.getSymptoms(), record.getDiagnosis(), record.getNotes(),
                record.getTotalAmount(), record.getPaidAmount());
    }

    public boolean update(MedicalRecord record) {
        // Medical records are immutable - no updates allowed
        return false;
    }

    public boolean softDelete(int id) {
        // Medical records are immutable - no deletes allowed
        return false;
    }
}
