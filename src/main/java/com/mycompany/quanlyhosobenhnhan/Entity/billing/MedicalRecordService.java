package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;

public class MedicalRecordService {

    private int recordId;
    private int serviceId;

    private int quantity;
    private BigDecimal price; // giá chốt tại thời điểm khám

    public MedicalRecordService() {
    }

    // Getter & Setter
    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
