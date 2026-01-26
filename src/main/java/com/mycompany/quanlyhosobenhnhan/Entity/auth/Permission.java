package com.mycompany.quanlyhosobenhnhan.Entity.auth;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Permission extends BaseEntity {

    private String permissionCode;
    private String description;

    public String getPermissionCode() {
        return permissionCode;
    }

    public void setPermissionCode(String permissionCode) {
        this.permissionCode = permissionCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
