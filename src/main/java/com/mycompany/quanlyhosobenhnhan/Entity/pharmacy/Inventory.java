package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Inventory extends BaseEntity {

    private int medicineId;
    private int quantityInStock;
    private LocalDateTime lastUpdated;

    public Inventory() {
    }

    public int getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
