package com.mycompany.quanlyhosobenhnhan.Entity.medical;

import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.AppointmentStatus;

public class Appointment extends BaseEntity {

    private int patientId;
    private int doctorId;

    private LocalDateTime requestedTime;
    private LocalDateTime confirmedTime;

    private AppointmentStatus status;
    private String note;

    public Appointment() {
    }

    // Getter & Setter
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

    public LocalDateTime getRequestedTime() {
        return requestedTime;
    }

    public void setRequestedTime(LocalDateTime requestedTime) {
        this.requestedTime = requestedTime;
    }

    public LocalDateTime getConfirmedTime() {
        return confirmedTime;
    }

    public void setConfirmedTime(LocalDateTime confirmedTime) {
        this.confirmedTime = confirmedTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
