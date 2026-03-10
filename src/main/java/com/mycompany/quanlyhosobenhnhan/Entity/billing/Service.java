package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;

public class Service extends BaseEntity {
    private String serviceName;
    private BigDecimal price;
    private String description;
    private int status; // Thêm theo schema

    public Service() {
    }

    public Service(String serviceName, BigDecimal price, String description, int status) {
        this.serviceName = serviceName;
        this.price = price;
        this.description = description;
        this.status = status;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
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

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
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
