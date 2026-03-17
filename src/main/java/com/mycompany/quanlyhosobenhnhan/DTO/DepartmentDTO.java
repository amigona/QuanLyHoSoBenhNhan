package com.mycompany.quanlyhosobenhnhan.DTO;

import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;

public class DepartmentDTO {
    private int id;
    private String code;
    private String name;
    private String description;
    private DepartmentStatus status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    @Override
    public String toString() {
        return code + " - " + name;
    }
}
