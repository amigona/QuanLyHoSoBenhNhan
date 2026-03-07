package com.mycompany.quanlyhosobenhnhan.Entity.organization;

public class Doctor {
    private int id;
    private int departmentId;
    private String licenseNumber;

    public Doctor() {
    }

    public Doctor(int id, int departmentId, String licenseNumber) {
        this.id = id;
        this.departmentId = departmentId;
        this.licenseNumber = licenseNumber;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + id +
                ", departmentId=" + departmentId +
                ", licenseNumber='" + licenseNumber + '\'' +
                '}';
    }
}
