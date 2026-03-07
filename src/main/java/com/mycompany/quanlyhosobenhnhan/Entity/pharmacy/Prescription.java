package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.time.LocalDateTime;

public class Prescription {

    private int id;
    private int medicalRecordId;
    private String status;
    private LocalDateTime createdAt;

    public Prescription() {
    }

    public Prescription(int medicalRecordId, String status) {
        this.medicalRecordId = medicalRecordId;
        this.status = status;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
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
