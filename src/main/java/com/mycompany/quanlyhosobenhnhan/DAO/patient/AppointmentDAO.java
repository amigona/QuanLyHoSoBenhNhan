package com.mycompany.quanlyhosobenhnhan.DAO.patient;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AppointmentDAO extends BaseDAO<Appointment> {

    @Override
    protected Appointment mapResultSet(ResultSet rs) throws SQLException {
        Appointment appt = new Appointment();
        appt.setId(rs.getInt("id"));
        appt.setPatientId(rs.getInt("patient_id"));
        appt.setDoctorId(rs.getInt("doctor_id"));
        appt.setAppointmentDate(
                rs.getTimestamp("appointment_date") != null ? rs.getTimestamp("appointment_date").toLocalDateTime()
                        : null);
        appt.setStatus(rs.getString("status"));
        appt.setCreatedBy(rs.getInt("created_by"));
        appt.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        appt.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        appt.setIsDeleted(rs.getBoolean("is_deleted"));
        appt.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return appt;
    }

    public List<Appointment> findAll() {
        String sql = "SELECT * FROM appointments WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Appointment findById(int id) {
        String sql = "SELECT * FROM appointments WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public List<Appointment> findByPatientId(int patientId) {
        String sql = "SELECT * FROM appointments WHERE patient_id = ? AND is_deleted = false";
        return executeQuery(sql, patientId);
    }

    public List<Appointment> findByDoctorId(int doctorId) {
        String sql = "SELECT * FROM appointments WHERE doctor_id = ? AND is_deleted = false";
        return executeQuery(sql, doctorId);
    }

    public List<Appointment> findByStatus(String status) {
        String sql = "SELECT * FROM appointments WHERE status = ? AND is_deleted = false";
        return executeQuery(sql, status);
    }

    public Long insert(Appointment appt) {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date, status, created_by, created_at, is_deleted) "
                +
                "VALUES (?, ?, ?, ?, ?, NOW(), false)";
        return executeInsertAndReturnId(sql, appt.getPatientId(), appt.getDoctorId(),
                appt.getAppointmentDate(), appt.getStatus(), appt.getCreatedBy());
    }

    public boolean update(Appointment appt) {
        String sql = "UPDATE appointments SET patient_id = ?, doctor_id = ?, appointment_date = ?, status = ?, " +
                "created_by = ?, updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, appt.getPatientId(), appt.getDoctorId(), appt.getAppointmentDate(),
                appt.getStatus(), appt.getCreatedBy(), appt.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE appointments SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
