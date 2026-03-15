package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.time.LocalDateTime;
import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;

public class Supplier extends BaseEntity {
    private String supplierName;
    private String phone;
    private String address;

    public Supplier() {
    }

    public Supplier(String supplierName, String phone, String address) {
        this.supplierName = supplierName;
        this.phone = phone;
        this.address = address;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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
