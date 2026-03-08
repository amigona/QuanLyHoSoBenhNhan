package com.mycompany.quanlyhosobenhnhan.Entity.patient;

import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;

public class Appointment extends BaseEntity {
    private int patientId;
    private int doctorId;
    private LocalDateTime appointmentTime;
    private AppointmentStatus status;
    private String reason;

    public Appointment() {
    }

    public Appointment(int patientId, int doctorId, LocalDateTime appointmentTime, AppointmentStatus status,
            String reason) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.reason = reason;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalDateTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

}
