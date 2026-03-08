package com.mycompany.quanlyhosobenhnhan.Entity.organization;

import com.mycompany.quanlyhosabenhnhan.enums.DepartmentStatus;
import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;

public class Department extends BaseEntity {
    private String code;
    private String name;
    private String description;
    private DepartmentStatus status;

    public Department() {
    }

    public Department(String code, String name, String description, DepartmentStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.status = status;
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

    public DepartmentStatus getStatus() {
        return status;
    }

    public void setStatus(DepartmentStatus status) {
        this.status = status;
    }
}
