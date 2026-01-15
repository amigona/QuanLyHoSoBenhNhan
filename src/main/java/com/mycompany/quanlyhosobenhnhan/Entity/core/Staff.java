package com.mycompany.quanlyhosobenhnhan.Entity.core;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Staff extends BaseEntity {

    private int userId;
    private String staffName;
    private String phone;
    private String email;

    // Getter & Setter
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
