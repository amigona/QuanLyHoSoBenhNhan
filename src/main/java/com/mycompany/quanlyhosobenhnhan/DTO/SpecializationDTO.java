package com.mycompany.quanlyhosobenhnhan.DTO;

import com.mycompany.quanlyhosobenhnhan.enums.SpecializationStatus;

public class SpecializationDTO {
    private int id;
    private String code;
    private String name;
    private String departmentCode;
    private String departmentName;
    private String description;
    private SpecializationStatus status;

    public SpecializationDTO() {
    }

    public SpecializationDTO(int id, String code, String name, String departmentCode, String departmentName, String description,
            SpecializationStatus status) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.departmentCode = departmentCode;
        this.departmentName = departmentName;
        this.description = description;
        this.status = status;
    }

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

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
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
