package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.math.BigDecimal;

public class Medicine {

    private int id;
    private String medicineName;
    private String unit;
    private BigDecimal currentPrice;
    private String description;

    public Medicine(int id, String medicineName, String unit, BigDecimal currentPrice, String description) {
        this.id = id;
        this.medicineName = medicineName;
        this.unit = unit;
        this.currentPrice = currentPrice;
        this.description = description;
    }

    public int getId() {
        return this.id;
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
}
