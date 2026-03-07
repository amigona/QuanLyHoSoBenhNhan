package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import com.mycompany.quanlyhosobenhnhan.enums.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Invoice {
    private int id;
    private int recordId;
    private BigDecimal serviceTotal;
    private BigDecimal medicineTotal;
    private BigDecimal totalAmount;
    private PaymentStatus paymentStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean isDeleted;
    private LocalDateTime deletedAt;

    public Invoice() {
    }

    public Invoice(int id, int recordId, BigDecimal serviceTotal, BigDecimal medicineTotal, BigDecimal totalAmount,
            PaymentStatus paymentStatus, LocalDateTime createdAt, LocalDateTime updatedAt, boolean isDeleted,
            LocalDateTime deletedAt) {
        this.id = id;
        this.recordId = recordId;
        this.serviceTotal = serviceTotal;
        this.medicineTotal = medicineTotal;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.isDeleted = isDeleted;
        this.deletedAt = deletedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public BigDecimal getServiceTotal() {
        return serviceTotal;
    }

    public void setServiceTotal(BigDecimal serviceTotal) {
        this.serviceTotal = serviceTotal;
    }

    public BigDecimal getMedicineTotal() {
        return medicineTotal;
    }

    public void setMedicineTotal(BigDecimal medicineTotal) {
        this.medicineTotal = medicineTotal;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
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

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", recordId=" + recordId +
                ", serviceTotal=" + serviceTotal +
                ", medicineTotal=" + medicineTotal +
                ", totalAmount=" + totalAmount +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", isDeleted=" + isDeleted +
                ", deletedAt=" + deletedAt +
                '}';
    }
}
