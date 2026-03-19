package com.mycompany.quanlyhosobenhnhan.DTO;

import java.math.BigDecimal;

import com.mycompany.quanlyhosobenhnhan.enums.MedicineStatus;

public class MedicineDTO {

    private int id;
    private String medicineName;
    private String unit;
    private BigDecimal currentPrice;
    private String description;
    private MedicineStatus status;

    public MedicineDTO() {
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

    public MedicineStatus getStatus() {
        return status;
    }

    public void setStatus(MedicineStatus status) {
        this.status = status;
    }
}
