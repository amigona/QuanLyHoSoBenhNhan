package com.mycompany.quanlyhosobenhnhan.Entity.core;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Role extends BaseEntity {

    private String roleName;
    private String description;

    // Getter & Setter
    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
