package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Medicine {
    private int id;
    private String medicineName;
    private String unit;
    private BigDecimal currentPrice;
    private String description;
    private int status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Medicine() {
    }

    public Medicine(String medicineName, String unit, BigDecimal currentPrice, String description, int status) {
        this.medicineName = medicineName;
        this.unit = unit;
        this.currentPrice = currentPrice;
        this.description = description;
        this.status = status;
    }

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

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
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
