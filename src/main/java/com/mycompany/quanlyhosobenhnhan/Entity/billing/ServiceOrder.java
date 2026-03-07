package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.time.LocalDateTime;

public class ServiceOrder {
    private int id;
    private int medicalRecordId;
    private String status;
    private LocalDateTime createdAt;

    public ServiceOrder() {
    }

    public ServiceOrder(int medicalRecordId, String status) {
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
        return "ServiceOrder{" +
                "id=" + id +
                ", medicalRecordId=" + medicalRecordId +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
