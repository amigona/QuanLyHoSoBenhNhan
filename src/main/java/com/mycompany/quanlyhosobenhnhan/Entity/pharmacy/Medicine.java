package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.MedicineStatus;

public class Medicine extends BaseEntity {

    private String medicineName;
    private String unit;
    private BigDecimal price;
    private LocalDate expirationDate;

    private int supplierId;
    private MedicineStatus status;

    public Medicine() {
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public MedicineStatus getStatus() {
        return status;
    }

    public void setStatus(MedicineStatus status) {
        this.status = status;
    }
}
