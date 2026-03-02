package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.enums.InvoiceStatus;

public class Invoice {

    private int id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean isDeleted;
    private LocalDateTime deletedAt;

    private int recordId;

    private BigDecimal serviceTotal;
    private BigDecimal medicineTotal;
    private BigDecimal totalAmount;

    private InvoiceStatus paymentStatus;

    public Invoice() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    // Getter & Setter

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

    public InvoiceStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(InvoiceStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
