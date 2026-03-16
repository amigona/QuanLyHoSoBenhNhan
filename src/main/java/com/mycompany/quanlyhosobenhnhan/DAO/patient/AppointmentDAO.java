package com.mycompany.quanlyhosobenhnhan.DAO.patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;

public class AppointmentDAO extends BaseDAO<Appointment> {

    @Override
    protected Appointment mapResultSet(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setId(rs.getInt("id"));
        appointment.setPatientId(rs.getInt("patient_id"));
        appointment.setDoctorId(rs.getInt("doctor_id"));
        appointment.setAppointmentTime(rs.getTimestamp("appointment_time").toLocalDateTime());
        appointment.setStatus(AppointmentStatus.fromValue(rs.getInt("status")));
        appointment.setReason(rs.getString("reason"));
        appointment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            appointment.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            appointment.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return appointment;
    }

    public boolean insert(Appointment appointment) {
        String sql = """
                    INSERT INTO appointments (patient_id, doctor_id, appointment_time, status, reason)
                    VALUES (?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getAppointmentTime(),
                appointment.getStatus().getValue(),
                appointment.getReason());
    }

    public boolean update(Appointment appointment) {
        String sql = """
                    UPDATE appointments
                    SET patient_id=?, doctor_id=?, appointment_time=?, status=?, reason=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getAppointmentTime(),
                appointment.getStatus().getValue(),
                appointment.getReason(),
                appointment.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE appointments SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Appointment findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM appointments WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public List<Appointment> findAll() {
        return executeQuery(
                "SELECT * FROM appointments WHERE deleted_at IS NULL ORDER BY appointment_time DESC");
    }

    public List<Appointment> findByPatientId(int patientId) {
        return executeQuery(
                "SELECT * FROM appointments WHERE patient_id=? AND deleted_at IS NULL ORDER BY appointment_time DESC",
                patientId);
    }

    public List<Appointment> findByDoctorId(int doctorId) {
        return executeQuery(
                "SELECT * FROM appointments WHERE doctor_id=? AND deleted_at IS NULL ORDER BY appointment_time DESC",
                doctorId);
    }

    public List<Appointment> findByStatus(AppointmentStatus status) {
        return executeQuery(
                "SELECT * FROM appointments WHERE status=? AND deleted_at IS NULL ORDER BY appointment_time DESC",
                status.getValue());
    }

    public List<Appointment> findByDoctorAndTimeRange(int doctorId, java.time.LocalDateTime startTime,
            java.time.LocalDateTime endTime) {
        return executeQuery(
                "SELECT * FROM appointments WHERE doctor_id=? AND appointment_time BETWEEN ? AND ? AND deleted_at IS NULL ORDER BY appointment_time",
                doctorId, startTime, endTime);
    }

    public List<Appointment> findUpcomingByDoctorId(int doctorId) {
        return executeQuery(
                "SELECT * FROM appointments WHERE doctor_id=? AND DATE(appointment_time) >= CURDATE() AND status = ? AND deleted_at IS NULL ORDER BY appointment_time",
                doctorId, AppointmentStatus.SCHEDULED.getValue());
    }

    public boolean updateStatus(int appointmentId, AppointmentStatus status) {
        String sql = """
                    UPDATE appointments
                    SET status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(sql, status.getValue(), appointmentId);
    }
}
