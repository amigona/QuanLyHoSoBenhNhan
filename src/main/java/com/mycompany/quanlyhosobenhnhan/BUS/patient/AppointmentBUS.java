package com.mycompany.quanlyhosobenhnhan.BUS.patient;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.patient.AppointmentDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AppointmentBUS {

    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final PatientDAO patientDAO = new PatientDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();

    /**
     * A DTO-like class to hold data for display in the GUI table.
     * This encapsulates the logic of fetching related names (like patient name)
     * and provides a clean object for the GUI to render.
     */
    public static class AppointmentDisplayData {
        private final int id;
        private final String patientName;
        private final int doctorId;
        private final LocalDateTime appointmentTime;
        private final AppointmentStatus status;
        private final String reason;

        public AppointmentDisplayData(int id, String patientName, int doctorId, LocalDateTime appointmentTime, AppointmentStatus status, String reason) {
            this.id = id;
            this.patientName = patientName;
            this.doctorId = doctorId;
            this.appointmentTime = appointmentTime;
            this.status = status;
            this.reason = reason;
        }

        public int getId() { return id; }
        public String getPatientName() { return patientName; }
        public int getDoctorId() { return doctorId; }
        public LocalDateTime getAppointmentTime() { return appointmentTime; }
        public AppointmentStatus getStatus() { return status; }
        public String getReason() { return reason; }
    }

    public List<Patient> getAllPatients() {
        return patientDAO.findAll();
    }

    public List<Patient> searchPatientsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return patientDAO.searchByName(name);
    }

    public List<Doctor> getAllActiveDoctors() {
        return doctorDAO.findByStatus(DoctorStatus.ACTIVE);
    }

    public String bookAppointment(Patient patient, Doctor doctor, LocalDateTime appointmentTime, String reason) {
        if (patient == null) return "Vui lòng chọn một bệnh nhân hợp lệ.";
        if (doctor == null) return "Vui lòng chọn một bác sĩ.";
        if (appointmentTime == null) return "Vui lòng chọn ngày và giờ hẹn.";
        if (appointmentTime.toLocalDate().isBefore(java.time.LocalDate.now())) return "Không thể đặt lịch hẹn cho ngày trong quá khứ.";

        // Đã tắt chức năng kiểm tra trùng giờ hẹn do thời gian mặc định được đưa về 00:00:00
        // LocalDateTime startTime = appointmentTime.minusMinutes(29);
        // LocalDateTime endTime = appointmentTime.plusMinutes(29);
        // if (!appointmentDAO.findByDoctorAndTimeRange(doctor.getId(), startTime, endTime).isEmpty()) {
        //     return "Bác sĩ đã có lịch hẹn trong khoảng thời gian này. Vui lòng chọn thời gian khác.";
        // }

        Appointment newAppointment = new Appointment();
        newAppointment.setPatientId(patient.getId());
        newAppointment.setDoctorId(doctor.getId());
        newAppointment.setAppointmentTime(appointmentTime);
        newAppointment.setReason(reason);
        newAppointment.setStatus(AppointmentStatus.SCHEDULED);

        return appointmentDAO.insert(newAppointment) ? null : "Đã xảy ra lỗi khi lưu lịch hẹn vào cơ sở dữ liệu.";
    }

    public String cancelAppointment(int appointmentId) {
        Appointment app = appointmentDAO.findById(appointmentId);
        if (app == null) return "Không tìm thấy lịch hẹn để hủy.";
        if (app.getStatus() == AppointmentStatus.COMPLETED || app.getStatus() == AppointmentStatus.CANCELLED) {
            return "Không thể hủy lịch hẹn đã hoàn thành hoặc đã bị hủy.";
        }
        return appointmentDAO.updateStatus(appointmentId, AppointmentStatus.CANCELLED) ? null : "Hủy lịch hẹn thất bại.";
    }

    public List<AppointmentDisplayData> getAllAppointmentsForDisplay() {
        return convertToDisplayData(appointmentDAO.findAll());
    }

    public List<AppointmentDisplayData> searchAppointmentsByPatient(Object selectedPatientItem) {
        List<Appointment> resultList = new ArrayList<>();
        if (selectedPatientItem instanceof Patient) {
            resultList = appointmentDAO.findByPatientId(((Patient) selectedPatientItem).getId());
        } else if (selectedPatientItem instanceof String) {
            List<Patient> patients = patientDAO.searchByName(((String) selectedPatientItem).trim());
            for (Patient p : patients) {
                resultList.addAll(appointmentDAO.findByPatientId(p.getId()));
            }
        }
        return convertToDisplayData(resultList);
    }

    public List<AppointmentDisplayData> searchAppointmentsByDoctor(Doctor doctor) {
        if (doctor == null) return new ArrayList<>();
        return convertToDisplayData(appointmentDAO.findByDoctorId(doctor.getId()));
    }

    private List<AppointmentDisplayData> convertToDisplayData(List<Appointment> appointments) {
        return appointments.stream().map(app -> {
            Patient patient = patientDAO.findById(app.getPatientId());
            String patientName = (patient != null) ? patient.getFullName() : "Không rõ (ID: " + app.getPatientId() + ")";
            return new AppointmentDisplayData(app.getId(), patientName, app.getDoctorId(), app.getAppointmentTime(), app.getStatus(), app.getReason());
        }).collect(Collectors.toList());
    }
}
