package com.mycompany.quanlyhosobenhnhan.Entity.auth;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Role extends BaseEntity {

    private String roleName;
    private String description;
    private boolean system;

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

    public boolean isSystem() {
        return system;
    }

    public void setSystem(boolean system) {
        this.system = system;
    }
}
