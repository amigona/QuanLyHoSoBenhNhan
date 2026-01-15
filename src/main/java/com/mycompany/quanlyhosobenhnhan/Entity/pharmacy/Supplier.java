package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Supplier extends BaseEntity {

    private String supplierName;
    private String phone;
    private String address;

    public Supplier() {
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
}
