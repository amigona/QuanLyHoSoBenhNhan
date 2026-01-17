package com.mycompany.quanlyhosobenhnhan.Entity.auth;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Permission extends BaseEntity {

    private String permissionName;

    // Getter & Setter
    public String getPermissionName() {
        return permissionName;
    }

    public void setPermissionName(String permissionName) {
        this.permissionName = permissionName;
    }
}