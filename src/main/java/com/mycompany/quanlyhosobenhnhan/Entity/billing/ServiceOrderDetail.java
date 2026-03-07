package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;

public class ServiceOrderDetail {
    private int id;
    private int serviceOrderId;
    private int serviceId;
    private BigDecimal price;
    private String status;

    public ServiceOrderDetail() {
    }

    public ServiceOrderDetail(int serviceOrderId, int serviceId, BigDecimal price, String status) {
        this.serviceOrderId = serviceOrderId;
        this.serviceId = serviceId;
        this.price = price;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getServiceOrderId() {
        return serviceOrderId;
    }

    public void setServiceOrderId(int serviceOrderId) {
        this.serviceOrderId = serviceOrderId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ServiceOrderDetail{" +
                "id=" + id +
                ", serviceOrderId=" + serviceOrderId +
                ", serviceId=" + serviceId +
                ", price=" + price +
                ", status='" + status + '\'' +
                '}';
    }
}
