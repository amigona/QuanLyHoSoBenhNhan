package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.enums.PrescriptionStatus;

public class Prescription {
    private int id;
    private int medicalRecordId;
    private PrescriptionStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;

    public Prescription() {
    }

    public Prescription(int id, int medicalRecordId,
            PrescriptionStatus status, LocalDateTime createdAt, LocalDateTime expiresAt) {
        this.id = id;
        this.medicalRecordId = medicalRecordId;
        this.status = status;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setMedicalRecordId(int medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public PrescriptionStatus getStatus() {
        return status;
    }

    public void setStatus(PrescriptionStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
}
