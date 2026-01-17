package com.mycompany.quanlyhosobenhnhan.Entity.organization;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Specialization extends BaseEntity {

    private String specializationName;
    private int departmentId;
    private String description;

    // Getter & Setter
    public String getSpecializationName() {
        return specializationName;
    }

    public void setSpecializationName(String specializationName) {
        this.specializationName = specializationName;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
