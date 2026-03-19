package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.DoctorWorkSchedule;
import com.mycompany.quanlyhosobenhnhan.enums.WorkShift;

public class DoctorWorkScheduleDAO extends BaseDAO<DoctorWorkSchedule> {

    @Override
    protected DoctorWorkSchedule mapResultSet(ResultSet rs) throws SQLException {
        DoctorWorkSchedule schedule = new DoctorWorkSchedule();
        schedule.setId(rs.getInt("id"));
        schedule.setDoctorId(rs.getInt("doctor_id"));
        schedule.setWorkDate(rs.getDate("work_date").toLocalDate());
        schedule.setShift(WorkShift.fromValue(rs.getString("shift")));
        schedule.setAvailable(rs.getBoolean("is_available"));
        schedule.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            schedule.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            schedule.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return schedule;
    }

    public List<DoctorWorkSchedule> findByDoctorAndDateRange(int doctorId, LocalDate startDate, LocalDate endDate) {
        return executeQuery(
                """
                        SELECT *
                        FROM doctor_work_schedules
                        WHERE doctor_id = ?
                          AND work_date BETWEEN ? AND ?
                          AND deleted_at IS NULL
                        ORDER BY work_date, shift
                        """,
                doctorId,
                startDate,
                endDate);
    }

    public List<DoctorWorkSchedule> findByDoctorAndDate(int doctorId, LocalDate workDate) {
        return executeQuery(
                """
                        SELECT *
                        FROM doctor_work_schedules
                        WHERE doctor_id = ?
                          AND work_date = ?
                          AND deleted_at IS NULL
                        ORDER BY shift
                        """,
                doctorId,
                workDate);
    }

    public List<DoctorWorkSchedule> findByDoctor(int doctorId) {
        return executeQuery(
                """
                        SELECT *
                        FROM doctor_work_schedules
                        WHERE doctor_id = ?
                          AND deleted_at IS NULL
                        ORDER BY work_date DESC, shift
                        """,
                doctorId);
    }

    public List<Integer> findDoctorIdsAvailableByDateAndShift(LocalDate workDate, WorkShift shift) {
        List<Integer> ids = new ArrayList<>();
        List<Integer> results = executeQuery(
                """
                        SELECT doctor_id
                        FROM doctor_work_schedules
                        WHERE work_date = ?
                          AND shift = ?
                          AND is_available = 1
                          AND deleted_at IS NULL
                        ORDER BY doctor_id
                        """,
                rs -> rs.getInt("doctor_id"),
                workDate,
                shift.name());
        ids.addAll(results);
        return ids;
    }

    public boolean replaceSchedulesForRange(int doctorId, LocalDate startDate, LocalDate endDate,
            List<DoctorWorkSchedule> schedules) {
        return executeTransaction(conn -> {
            deleteSchedulesInRange(conn, doctorId, startDate, endDate);
            insertSchedules(conn, schedules);
        });
    }

    private void deleteSchedulesInRange(Connection conn, int doctorId, LocalDate startDate, LocalDate endDate)
            throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(
                """
                        DELETE FROM doctor_work_schedules
                        WHERE doctor_id = ?
                          AND work_date BETWEEN ? AND ?
                        """)) {
            stmt.setInt(1, doctorId);
            stmt.setObject(2, startDate);
            stmt.setObject(3, endDate);
            stmt.executeUpdate();
        }
    }

    private void insertSchedules(Connection conn, List<DoctorWorkSchedule> schedules) throws SQLException {
        if (schedules == null || schedules.isEmpty()) {
            return;
        }

        try (PreparedStatement stmt = conn.prepareStatement(
                """
                        INSERT INTO doctor_work_schedules (doctor_id, work_date, shift, is_available)
                        VALUES (?, ?, ?, ?)
                        """)) {
            for (DoctorWorkSchedule schedule : schedules) {
                stmt.setInt(1, schedule.getDoctorId());
                stmt.setObject(2, schedule.getWorkDate());
                stmt.setString(3, schedule.getShift().name());
                stmt.setBoolean(4, schedule.isAvailable());
                stmt.addBatch();
            }
            stmt.executeBatch();
        }
    }
}
