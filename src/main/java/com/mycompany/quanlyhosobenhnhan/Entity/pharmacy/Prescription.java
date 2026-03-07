package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import com.mycompany.quanlyhosobenhnhan.enums.*;
import java.time.LocalDateTime;

public class Prescription {
    private int id;
    private int medicalRecordId;
    private PrescriptionStatus status;
    private LocalDateTime createdAt;

    public Prescription() {
    }

    public Prescription(int id, int medicalRecordId, PrescriptionStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.medicalRecordId = medicalRecordId;
        this.status = status;
        this.createdAt = createdAt;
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

    @Override
    public String toString() {
        return "Prescription{" +
                "id=" + id +
                ", medicalRecordId=" + medicalRecordId +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
