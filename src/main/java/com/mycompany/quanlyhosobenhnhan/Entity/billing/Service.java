package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Service extends BaseEntity {

    private String serviceName;
    private BigDecimal price; // giá niêm yết
    private String description;
    private boolean isActive;

    public Service() {
    }

    // Getter & Setter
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

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
