package com.mycompany.quanlyhosobenhnhan.DTO;

import com.mycompany.quanlyhosobenhnhan.enums.UserStatus;

public class UserDTO {

    private int id;
    private String username;
    private String fullName;
    private String email;

    private String roleCode;;
    private UserStatus status;

    public UserDTO() {
    }

    public UserDTO(int id, String username, String fullName,
            String email, String roleCode, UserStatus status) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.roleCode = roleCode;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }
}