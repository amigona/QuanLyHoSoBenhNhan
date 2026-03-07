package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;
import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;

public class Service extends BaseEntity {
    private String serviceName;
    private BigDecimal price;
    private String description;

    public Service() {
    }

    public Service(String serviceName, BigDecimal price, String description) {
        this.serviceName = serviceName;
        this.price = price;
        this.description = description;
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

    @Override
    public String toString() {
        return "Service{" +
                "id=" + id +
                ", serviceName='" + serviceName + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", isDeleted=" + isDeleted +
                ", deletedAt=" + deletedAt +
                '}';
    }
}
