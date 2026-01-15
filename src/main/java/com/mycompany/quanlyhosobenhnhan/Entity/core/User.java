package com.mycompany.quanlyhosobenhnhan.Entity.core;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class User extends BaseEntity {
    
    private String username;
    private String passwordHash;
    private int roleId;
    private boolean active;

    // Getter & Setter
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
