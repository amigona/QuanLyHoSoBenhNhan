package com.mycompany.quanlyhosobenhnhan.Entity.auth;

import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.enums.UserStatus;

public class User extends BaseEntity {
    private String username;
    private String passwordHash;
    private String fullName;
    private String email;
    private int roleId;
    private UserStatus status;

    public User() {
    }

    public User(String username, String passwordHash, String fullName, String email, int roleId, UserStatus status) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.email = email;
        this.roleId = roleId;
        this.status = status;
    }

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

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }
}
