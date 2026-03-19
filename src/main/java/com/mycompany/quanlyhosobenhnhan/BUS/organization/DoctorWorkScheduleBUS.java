package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorWorkScheduleDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.DoctorWorkSchedule;
import com.mycompany.quanlyhosobenhnhan.enums.WorkShift;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class DoctorWorkScheduleBUS {
    private final DoctorWorkScheduleDAO doctorWorkScheduleDAO = new DoctorWorkScheduleDAO();

    public static class WeekSummary {
        private final LocalDate startDate;
        private final int totalShifts;

        public WeekSummary(LocalDate startDate, int totalShifts) {
            this.startDate = startDate;
            this.totalShifts = totalShifts;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public int getTotalShifts() {
            return totalShifts;
        }
    }

    public List<DoctorWorkSchedule> getSchedulesForWeek(int doctorId, LocalDate startDate) {
        return doctorWorkScheduleDAO.findByDoctorAndDateRange(doctorId, startDate, startDate.plusDays(6));
    }

    public List<DoctorWorkSchedule> getSchedulesForDate(int doctorId, LocalDate workDate) {
        return doctorWorkScheduleDAO.findByDoctorAndDate(doctorId, workDate);
    }

    public List<WeekSummary> getRegisteredWeeks(int doctorId) {
        Map<LocalDate, Integer> weekCounts = new LinkedHashMap<>();

        for (DoctorWorkSchedule schedule : doctorWorkScheduleDAO.findByDoctor(doctorId)) {
            LocalDate weekStart = schedule.getWorkDate().with(DayOfWeek.MONDAY);
            weekCounts.merge(weekStart, 1, Integer::sum);
        }

        return weekCounts.entrySet()
                .stream()
                .sorted(Map.Entry.<LocalDate, Integer>comparingByKey(Comparator.reverseOrder()))
                .map(entry -> new WeekSummary(entry.getKey(), entry.getValue()))
                .toList();
    }

    public boolean saveWeeklySchedule(int doctorId, LocalDate startDate, List<DoctorWorkSchedule> schedules)
            throws ValidationException {
        if (doctorId <= 0) {
            throw new ValidationException("Bác sĩ không hợp lệ");
        }
        if (startDate == null) {
            throw new ValidationException("Tuần làm việc không hợp lệ");
        }

        List<DoctorWorkSchedule> normalized = new ArrayList<>();
        if (schedules != null) {
            for (DoctorWorkSchedule schedule : schedules) {
                if (schedule == null || schedule.getWorkDate() == null || schedule.getShift() == null) {
                    continue;
                }
                if (schedule.getWorkDate().isBefore(startDate) || schedule.getWorkDate().isAfter(startDate.plusDays(6))) {
                    continue;
                }
                schedule.setDoctorId(doctorId);
                schedule.setAvailable(true);
                normalized.add(schedule);
            }
        }

        return doctorWorkScheduleDAO.replaceSchedulesForRange(doctorId, startDate, startDate.plusDays(6), normalized);
    }

    public List<WorkShift> getAvailableShifts(int doctorId, LocalDate workDate) {
        List<WorkShift> shifts = new ArrayList<>();
        for (DoctorWorkSchedule schedule : getSchedulesForDate(doctorId, workDate)) {
            if (schedule.isAvailable() && schedule.getShift() != null) {
                shifts.add(schedule.getShift());
            }
        }
        return shifts;
    }
}
