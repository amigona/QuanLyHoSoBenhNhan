package com.mycompany.quanlyhosobenhnhan.Entity.medical;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Disease extends BaseEntity {

    private String diseaseName;
    private String description;

    public Disease() {
    }

    // Getter & Setter
    public String getDiseaseName() {
        return diseaseName;
    }

    public void setDiseaseName(String diseaseName) {
        this.diseaseName = diseaseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
