package com.mycompany.infrastructure.doc.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;

public class MedicalRecordDAO extends BaseDAO<MedicalRecord> {

    private static final String TABLE = "medical_records";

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
        record.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return record;
    }

    public MedicalRecord findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public MedicalRecord findByAppointmentId(int appointmentId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE appointment_id = ?";
        return executeQuerySingle(sql, appointmentId);
    }

    public List<MedicalRecord> findByPatientId(int patientId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE patient_id = ? ORDER BY created_at DESC";
        return executeQuery(sql, patientId);
    }

    public List<MedicalRecord> findByDoctorId(int doctorId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE doctor_id = ? ORDER BY created_at DESC";
        return executeQuery(sql, doctorId);
    }

    public List<MedicalRecord> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " ORDER BY created_at DESC";
        return executeQuery(sql);
    }

    public int insert(MedicalRecord record) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (appointment_id, patient_id, doctor_id, symptoms, diagnosis, notes, total_amount, paid_amount, created_at) "
                +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, NOW())";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                record.getAppointmentId(),
                record.getPatientId(),
                record.getDoctorId(),
                record.getSymptoms(),
                record.getDiagnosis(),
                record.getNotes(),
                record.getTotalAmount(),
                record.getPaidAmount()));
    }

    public void updatePaymentInfo(int id, java.math.BigDecimal totalAmount, java.math.BigDecimal paidAmount)
            throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET total_amount = ?, paid_amount = ? WHERE id = ?";
        executeUpdate(sql, totalAmount, paidAmount, id);
    }

    // MedicalRecord is immutable - NO DELETE operations
}