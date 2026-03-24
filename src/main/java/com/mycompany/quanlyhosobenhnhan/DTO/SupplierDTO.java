package com.mycompany.quanlyhosobenhnhan.DTO;

import com.mycompany.quanlyhosobenhnhan.enums.SupplierStatus;

public class SupplierDTO {
    private int id;
    private String supplierName;
    private String phone;
    private String address;
    private SupplierStatus status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public SupplierStatus getStatus() {
        return status;
    }

    public void setStatus(SupplierStatus status) {
        this.status = status;
    }

}
