package com.mycompany.quanlyhosobenhnhan.DAO.patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.enums.WorkShift;

public class AppointmentDAO extends BaseDAO<Appointment> {

    @Override
    protected Appointment mapResultSet(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setId(rs.getInt("id"));
        appointment.setPatientId(rs.getInt("patient_id"));
        appointment.setDoctorId(rs.getInt("doctor_id"));
        appointment.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
        appointment.setShift(WorkShift.fromValue(rs.getString("shift")));
        appointment.setSlotNumber(rs.getInt("slot_number"));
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
                    INSERT INTO appointments (patient_id, doctor_id, appointment_date, shift, slot_number, appointment_time, status, reason)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getAppointmentDate(),
                appointment.getShift().name(),
                appointment.getSlotNumber(),
                appointment.getAppointmentTime(),
                appointment.getStatus().getValue(),
                appointment.getReason());
    }

    public int countByDoctorAndDateAndShift(int doctorId, LocalDate date, WorkShift shift) {
        String sql = """
                SELECT COUNT(*)
                FROM appointments
                WHERE doctor_id = ?
                  AND appointment_date = ?
                  AND shift = ?
                  AND deleted_at IS NULL
                  AND status IN (?, ?)
                """;

        Number count = executeScalar(
                sql,
                doctorId,
                date,
                shift.name(),
                AppointmentStatus.SCHEDULED.getValue(),
                AppointmentStatus.COMPLETED.getValue());

        return count != null ? count.intValue() : 0;
    }

    public int findNextAvailableSlot(int doctorId, LocalDate date, WorkShift shift, int maxSlots) {
        for (int slot = 1; slot <= maxSlots; slot++) {
            Number existing = executeScalar(
                    """
                            SELECT COUNT(*)
                            FROM appointments
                            WHERE doctor_id = ?
                              AND appointment_date = ?
                              AND shift = ?
                              AND slot_number = ?
                              AND deleted_at IS NULL
                              AND status IN (?, ?)
                            """,
                    doctorId,
                    date,
                    shift.name(),
                    slot,
                    AppointmentStatus.SCHEDULED.getValue(),
                    AppointmentStatus.COMPLETED.getValue());
            if (existing == null || existing.intValue() == 0) {
                return slot;
            }
        }
        return -1;
    }

    public boolean update(Appointment appointment) {
        String sql = """
                    UPDATE appointments
                    SET patient_id=?, doctor_id=?, appointment_date=?, shift=?, slot_number=?, appointment_time=?, status=?, reason=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getAppointmentDate(),
                appointment.getShift().name(),
                appointment.getSlotNumber(),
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
                "SELECT * FROM appointments WHERE doctor_id=? AND appointment_time > NOW() AND status = ? AND deleted_at IS NULL ORDER BY appointment_time",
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
