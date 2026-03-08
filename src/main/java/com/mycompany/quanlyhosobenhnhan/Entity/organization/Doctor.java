package com.mycompany.quanlyhosobenhnhan.Entity.organization;

import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;

public class Doctor extends BaseEntity {
    private int userId;
    private int specializationId;
    private String licenseNumber;
    private DoctorStatus status;

    public Doctor() {
    }

    public Doctor(int userId, int specializationId, String licenseNumber, DoctorStatus status) {
        this.userId = userId;
        this.specializationId = specializationId;
        this.licenseNumber = licenseNumber;
        this.status = status;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getSpecializationId() {
        return specializationId;
    }

    public void setSpecializationId(int specializationId) {
        this.specializationId = specializationId;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public DoctorStatus getStatus() {
        return status;
    }

    public void setStatus(DoctorStatus status) {
        this.status = status;
    }
}
