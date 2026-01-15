package com.mycompany.quanlyhosobenhnhan.Entity.core;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Doctor extends BaseEntity {

    private String doctorName;
    private int specializationId;
    private String phone;
    private String email;
    private int userId;

    // Getter & Setter
    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public int getSpecializationId() {
        return specializationId;
    }

    public void setSpecializationId(int specializationId) {
        this.specializationId = specializationId;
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

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
