package com.mycompany.quanlyhosobenhnhan.DTO;

import java.math.BigDecimal;

import com.mycompany.quanlyhosobenhnhan.enums.ServiceStatus;

public class ServiceDTO {

    private int id;
    private String serviceName;
    private BigDecimal price;
    private String description;
    private ServiceStatus status;

    public ServiceDTO() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public ServiceStatus getStatus() {
        return status;
    }

    public void setStatus(ServiceStatus status) {
        this.status = status;
    }
}
