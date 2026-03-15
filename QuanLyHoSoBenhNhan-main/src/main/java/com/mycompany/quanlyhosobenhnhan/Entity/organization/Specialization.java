package com.mycompany.quanlyhosobenhnhan.Entity.organization;

import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.enums.SpecializationStatus;

public class Specialization extends BaseEntity {
    private int departmentId;
    private String code;
    private String name;
    private String description;
    private SpecializationStatus status;

    public Specialization() {
    }

    public Specialization(int departmentId, String code, String name, String description, SpecializationStatus status) {
        this.departmentId = departmentId;
        this.code = code;
        this.name = name;
        this.description = description;
        this.status = status;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public SpecializationStatus getStatus() {
        return status;
    }

    public void setStatus(SpecializationStatus status) {
        this.status = status;
    }
}