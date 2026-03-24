package com.mycompany.quanlyhosobenhnhan.BUS.patient;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorWorkScheduleBUS;
import com.mycompany.quanlyhosobenhnhan.DAO.auth.UserDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.patient.AppointmentDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.DoctorDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;
import com.mycompany.quanlyhosobenhnhan.enums.WorkShift;

public class AppointmentBUS {
    public static final int MAX_SLOTS_PER_SHIFT = 5;

    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final PatientDAO patientDAO = new PatientDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final UserDAO userDAO = new UserDAO();
    private final DoctorWorkScheduleBUS doctorWorkScheduleBUS = new DoctorWorkScheduleBUS();

    public static class AppointmentDisplayData {
        private final int id;
        private final int patientId;
        private final int doctorId;
        private final String patientName;
        private final String patientPhone;
        private final String doctorName;
        private final LocalDateTime appointmentTime;
        private final LocalDate appointmentDate;
        private final WorkShift shift;
        private final int slotNumber;
        private final AppointmentStatus status;
        private final String reason;

        public AppointmentDisplayData(int id, int patientId, int doctorId, String patientName, String patientPhone,
                String doctorName, LocalDateTime appointmentTime, LocalDate appointmentDate, WorkShift shift,
                int slotNumber, AppointmentStatus status, String reason) {
            this.id = id;
            this.patientId = patientId;
            this.doctorId = doctorId;
            this.patientName = patientName;
            this.patientPhone = patientPhone;
            this.doctorName = doctorName;
            this.appointmentTime = appointmentTime;
            this.appointmentDate = appointmentDate;
            this.shift = shift;
            this.slotNumber = slotNumber;
            this.status = status;
            this.reason = reason;
        }

        public int getId() {
            return id;
        }

        public int getPatientId() {
            return patientId;
        }

        public int getDoctorId() {
            return doctorId;
        }

        public String getPatientName() {
            return patientName;
        }

        public String getPatientPhone() {
            return patientPhone;
        }

        public String getDoctorName() {
            return doctorName;
        }

        public LocalDateTime getAppointmentTime() {
            return appointmentTime;
        }

        public LocalDate getAppointmentDate() {
            return appointmentDate;
        }

        public WorkShift getShift() {
            return shift;
        }

        public int getSlotNumber() {
            return slotNumber;
        }

        public AppointmentStatus getStatus() {
            return status;
        }

        public String getReason() {
            return reason;
        }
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

    public List<DoctorDTO> getAvailableDoctorsBySpecializationAndDate(int specializationId, LocalDate date) {
        if (specializationId <= 0 || date == null) {
            return new ArrayList<>();
        }

        return doctorDAO.searchDTO(null, null, null, specializationId, DoctorStatus.ACTIVE)
                .stream()
                .filter(doctor -> !getAvailableShiftsForDoctor(doctor.getId(), date).isEmpty())
                .collect(Collectors.toList());
    }

    public List<DoctorDTO> getAllActiveDoctors() {
        return doctorDAO.searchDTO(null, null, null, null, DoctorStatus.ACTIVE);
    }

    public List<WorkShift> getAvailableShiftsForDoctor(int doctorId, LocalDate date) {
        if (doctorId <= 0 || date == null) {
            return new ArrayList<>();
        }

        return doctorWorkScheduleBUS.getAvailableShifts(doctorId, date)
                .stream()
                .filter(shift -> getRemainingSlots(doctorId, date, shift) > 0)
                .collect(Collectors.toList());
    }

    public int getRemainingSlots(int doctorId, LocalDate date, WorkShift shift) {
        int booked = appointmentDAO.countByDoctorAndDateAndShift(doctorId, date, shift);
        return Math.max(0, MAX_SLOTS_PER_SHIFT - booked);
    }

    public String bookAppointment(Patient patient, int doctorId, LocalDate appointmentDate, WorkShift shift,
            String reason) {
        if (patient == null) {
            return "Vui lòng chọn một bệnh nhân hợp lệ.";
        }
        if (doctorId <= 0) {
            return "Vui lòng chọn một bác sĩ.";
        }
        if (appointmentDate == null) {
            return "Vui lòng chọn ngày khám.";
        }
        if (shift == null) {
            return "Vui lòng chọn buổi khám.";
        }
        if (appointmentDate.isBefore(LocalDate.now())) {
            return "Không thể đặt lịch cho ngày trong quá khứ.";
        }
        if (!doctorWorkScheduleBUS.getAvailableShifts(doctorId, appointmentDate).contains(shift)) {
            return "Bác sĩ không có lịch làm việc ở buổi đã chọn.";
        }

        int slotNumber = appointmentDAO.findNextAvailableSlot(doctorId, appointmentDate, shift, MAX_SLOTS_PER_SHIFT);
        if (slotNumber <= 0) {
            return "Buổi khám này đã đủ 5 ca.";
        }

        Appointment newAppointment = new Appointment();
        newAppointment.setPatientId(patient.getId());
        newAppointment.setDoctorId(doctorId);
        newAppointment.setAppointmentDate(appointmentDate);
        newAppointment.setShift(shift);
        newAppointment.setSlotNumber(slotNumber);
        newAppointment.setAppointmentTime(LocalDateTime.of(appointmentDate, shift.getSlotTime(slotNumber)));
        newAppointment.setReason(reason);
        newAppointment.setStatus(AppointmentStatus.SCHEDULED);

        return appointmentDAO.insert(newAppointment) ? null : "Đã xảy ra lỗi khi lưu lịch hẹn.";
    }

    public String cancelAppointment(int appointmentId) {
        Appointment app = appointmentDAO.findById(appointmentId);
        if (app == null) {
            return "Không tìm thấy lịch hẹn để hủy.";
        }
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
        if (selectedPatientItem instanceof Patient patient) {
            resultList = appointmentDAO.findByPatientId(patient.getId());
        } else if (selectedPatientItem instanceof String keyword) {
            List<Patient> patients = patientDAO.searchByName(keyword.trim());
            for (Patient patient : patients) {
                resultList.addAll(appointmentDAO.findByPatientId(patient.getId()));
            }
        }
        return convertToDisplayData(resultList);
    }

    public List<AppointmentDisplayData> searchAppointmentsByDoctor(int doctorId) {
        if (doctorId <= 0) {
            return new ArrayList<>();
        }
        return convertToDisplayData(appointmentDAO.findByDoctorId(doctorId));
    }

    public AppointmentDisplayData getAppointmentDetail(int appointmentId) {
        if (appointmentId <= 0) {
            return null;
        }

        Appointment appointment = appointmentDAO.findById(appointmentId);
        if (appointment == null) {
            return null;
        }

        List<AppointmentDisplayData> results = convertToDisplayData(List.of(appointment));
        return results.isEmpty() ? null : results.getFirst();
    }

    private List<AppointmentDisplayData> convertToDisplayData(List<Appointment> appointments) {
        return appointments.stream().map(app -> {
            Patient patient = patientDAO.findById(app.getPatientId());
            Doctor doctor = doctorDAO.findById(app.getDoctorId());
            User doctorUser = doctor != null ? userDAO.findById(doctor.getUserId()) : null;

            String patientName = patient != null ? patient.getFullName() : "Không rõ bệnh nhân";
            String patientPhone = patient != null && patient.getPhone() != null && !patient.getPhone().isBlank()
                    ? patient.getPhone()
                    : "-";
            String doctorName = doctorUser != null ? doctorUser.getFullName() : "Không rõ bác sĩ";

            return new AppointmentDisplayData(
                    app.getId(),
                    app.getPatientId(),
                    app.getDoctorId(),
                    patientName,
                    patientPhone,
                    doctorName,
                    app.getAppointmentTime(),
                    app.getAppointmentDate(),
                    app.getShift(),
                    app.getSlotNumber(),
                    app.getStatus(),
                    app.getReason());
        }).collect(Collectors.toList());
    }
}
