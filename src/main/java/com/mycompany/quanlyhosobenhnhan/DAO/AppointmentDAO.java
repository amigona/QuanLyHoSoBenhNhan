/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author HOANG DUY
 */

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;

public class AppointmentDAO extends BaseDAO<Appointment> {

    @Override
    protected Appointment mapResultSet(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setId(rs.getInt("id"));
        appointment.setPatientId(rs.getInt("patient_id"));
        appointment.setDoctorId(rs.getInt("doctor_id"));
        appointment.setRequestedTime(rs.getTimestamp("requested_time") != null ? rs.getTimestamp("requested_time").toLocalDateTime() : null);
        appointment.setConfirmedTime(
                rs.getTimestamp("confirmed_time") != null ? rs.getTimestamp("confirmed_time").toLocalDateTime() : null);
        appointment.setStatus(AppointmentStatus.valueOf(rs.getString("status")));
        appointment.setNote(rs.getString("note"));
        return appointment;
    }

    public boolean insert(Appointment appointment) {
        String sql = """
                    INSERT INTO appointments (patient_id, doctor_id, requested_time, confirmed_time, status, note)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getRequestedTime(),
                appointment.getConfirmedTime(),
                appointment.getStatus().name(),
                appointment.getNote());
    }

    public boolean update(Appointment appointment) {
        String sql = """
                    UPDATE appointments
                    SET patient_id=?, doctor_id=?, requested_time=?, confirmed_time=?, status=?, note=?
                    WHERE id=? AND (is_deleted = 0 OR is_deleted IS NULL)
                """;
        return executeUpdate(
                sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getRequestedTime(),
                appointment.getConfirmedTime(),
                appointment.getStatus().name(),
                appointment.getNote(),
                appointment.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE appointments SET is_deleted=1 WHERE id=?",
                id);
    }

    public Appointment findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM appointments WHERE id=? AND (is_deleted = 0 OR is_deleted IS NULL)",
                id);
    }

    public List<Appointment> findAll() {
        return executeQuery(
                "SELECT * FROM appointments WHERE (is_deleted = 0 OR is_deleted IS NULL)");
    }
}
