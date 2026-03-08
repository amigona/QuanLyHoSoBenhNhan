package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BillingItems {
    private int id;
    private int billingRecordId;
    private int itemType;
    private String itemName;
    private BigDecimal price;
    private int status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BillingItems() {
    }

    public BillingItems(int id, int billingRecordId, int itemType, String itemName, BigDecimal price, int status,
            LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.billingRecordId = billingRecordId;
        this.itemType = itemType;
        this.itemName = itemName;
        this.price = price;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBillingRecordId() {
        return billingRecordId;
    }

    public void setBillingRecordId(int billingRecordId) {
        this.billingRecordId = billingRecordId;
    }

    public int getItemType() {
        return itemType;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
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
