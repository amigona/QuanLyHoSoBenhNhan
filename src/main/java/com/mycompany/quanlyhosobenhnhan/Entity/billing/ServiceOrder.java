package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import com.mycompany.quanlyhosobenhnhan.enums.*;
import java.time.LocalDateTime;

public class ServiceOrder {
    private int id;
    private int medicalRecordId;
    private ServiceOrderStatus status;
    private LocalDateTime createdAt;

    public ServiceOrder() {
    }

    public ServiceOrder(int id, int medicalRecordId, ServiceOrderStatus status, LocalDateTime createdAt) {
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

    public ServiceOrderStatus getStatus() {
        return status;
    }

    public void setStatus(ServiceOrderStatus status) {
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
