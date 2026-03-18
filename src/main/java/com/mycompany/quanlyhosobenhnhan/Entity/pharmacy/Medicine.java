package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.enums.MedicineStatus;

public class Medicine extends BaseEntity {
    private String medicineName;
    private String unit;
    private BigDecimal currentPrice;
    private String description;
    private MedicineStatus status;

    public Medicine() {
    }

    public Medicine(String medicineName, String unit, BigDecimal currentPrice, String description, MedicineStatus status) {
        this.medicineName = medicineName;
        this.unit = unit;
        this.currentPrice = currentPrice;
        this.description = description;
        this.status = status;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public MedicineStatus getStatus() {
        return status;
    }

    public void setStatus(MedicineStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
