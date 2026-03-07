package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import com.mycompany.quanlyhosobenhnhan.enums.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Medicine {
    private int id;
    private String medicineName;
    private String unit;
    private BigDecimal currentPrice;
    private String description;
    private MedicineStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean isDeleted;
    private LocalDateTime deletedAt;

    public Medicine() {
    }

    // public Medicine(int id, String medicineName, String unit, BigDecimal currentPrice, String description,
    //         MedicineStatus status, LocalDateTime createdAt, LocalDateTime updatedAt, boolean isDeleted,
    //         LocalDateTime deletedAt) {
    //     this.id = id;
    //     this.medicineName = medicineName;
    //     this.unit = unit;
    //     this.currentPrice = currentPrice;
    //     this.description = description;
    //     this.status = status;
    //     this.createdAt = createdAt;
    //     this.updatedAt = updatedAt;
    //     this.isDeleted = isDeleted;
    //     this.deletedAt = deletedAt;
    // }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
        return "Medicine{" +
                "id=" + id +
                ", medicineName='" + medicineName + '\'' +
                ", unit='" + unit + '\'' +
                ", currentPrice=" + currentPrice +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", isDeleted=" + isDeleted +
                ", deletedAt=" + deletedAt +
                '}';
    }
}
