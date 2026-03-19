package com.mycompany.quanlyhosobenhnhan.Entity.patient;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.enums.WorkShift;

public class Appointment extends BaseEntity {
    private int patientId;
    private int doctorId;
    private LocalDate appointmentDate;
    private WorkShift shift;
    private int slotNumber;
    private LocalDateTime appointmentTime;
    private AppointmentStatus status;
    private String reason;

    public Appointment() {
    }

    public Appointment(int patientId, int doctorId, LocalDate appointmentDate, WorkShift shift, int slotNumber,
            LocalDateTime appointmentTime, AppointmentStatus status, String reason) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.shift = shift;
        this.slotNumber = slotNumber;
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

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public WorkShift getShift() {
        return shift;
    }

    public void setShift(WorkShift shift) {
        this.shift = shift;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(int slotNumber) {
        this.slotNumber = slotNumber;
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
