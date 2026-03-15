package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.enums.BillingRecordStatus;

public class BillingRecords {
    private int id;
    private int medicalRecordId;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private BillingRecordStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BillingRecords() {
    }

    public BillingRecords(int id, int medicalRecordId, BigDecimal totalAmount, BigDecimal paidAmount,
            BillingRecordStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.medicalRecordId = medicalRecordId;
        this.totalAmount = totalAmount;
        this.paidAmount = paidAmount;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(BigDecimal paidAmount) {
        this.paidAmount = paidAmount;
    }

    public BillingRecordStatus getStatus() {
        return status;
    }

    public void setStatus(BillingRecordStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
