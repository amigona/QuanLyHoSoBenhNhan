package com.mycompany.quanlyhosobenhnhan.Entity.medical;

import java.time.LocalDateTime;

public class MedicalRecord {
    private int id;
    private int patientId;
    private int doctorId;
    private LocalDateTime createdAt;

    public MedicalRecord() {
    }

    public MedicalRecord(int id, int patientId, int doctorId, LocalDateTime createdAt) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
