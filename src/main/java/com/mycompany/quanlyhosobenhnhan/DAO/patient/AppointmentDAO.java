package com.mycompany.quanlyhosobenhnhan.DAO.patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;

public class AppointmentDAO extends BaseDAO<Appointment> {

    private static final String TABLE = "appointments";

    @Override
    protected Appointment mapResultSet(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setId(rs.getInt("id"));
        appointment.setPatientId(rs.getInt("patient_id"));
        appointment.setDoctorId(rs.getInt("doctor_id"));
        appointment.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
        appointment.setStatus(rs.getString("status"));
        appointment.setCreatedBy(rs.getInt("created_by"));
        appointment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            appointment.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        appointment.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            appointment.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return appointment;
    }

    public Appointment findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public List<Appointment> findByPatientId(int patientId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE
                + " WHERE patient_id = ? AND is_deleted = false ORDER BY appointment_date DESC";
        return executeQuery(sql, patientId);
    }

    public List<Appointment> findByDoctorId(int doctorId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE
                + " WHERE doctor_id = ? AND is_deleted = false ORDER BY appointment_date DESC";
        return executeQuery(sql, doctorId);
    }

    public List<Appointment> findByStatus(String status) throws SQLException {
        String sql = "SELECT * FROM " + TABLE
                + " WHERE status = ? AND is_deleted = false ORDER BY appointment_date DESC";
        return executeQuery(sql, status);
    }

    public List<Appointment> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY appointment_date DESC";
        return executeQuery(sql);
    }

    public int insert(Appointment appointment) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (patient_id, doctor_id, appointment_date, status, created_by, created_at, is_deleted) " +
                "VALUES (?, ?, ?, ?, ?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getAppointmentDate(),
                appointment.getStatus(),
                appointment.getCreatedBy()));
    }

    public void update(Appointment appointment) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET status = ?, updated_at = NOW() WHERE id = ?";
        executeUpdate(sql, appointment.getStatus(), appointment.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}