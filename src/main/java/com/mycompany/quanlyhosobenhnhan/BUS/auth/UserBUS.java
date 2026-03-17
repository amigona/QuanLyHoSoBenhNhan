package com.mycompany.quanlyhosobenhnhan.BUS.auth;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.auth.UserDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.UserDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.enums.UserStatus;
import com.mycompany.quanlyhosobenhnhan.util.PasswordUtil;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class UserBUS {

    private final UserDAO userDAO = new UserDAO();
    private final RoleDAO roleDAO = new RoleDAO();

    // =====================================================
    // ===================== DTO (UI) =======================
    // =====================================================

    public List<UserDTO> getAllDTO() {
        return userDAO.findAllDTO();
    }

    public List<UserDTO> searchDTO(
            String keyword,
            String roleCode,
            UserStatus status) {

        Integer statusValue = (status != null) ? status.getValue() : null;

        return userDAO.searchDTO(keyword, roleCode, statusValue);
    }

    // =====================================================
    // ===================== ENTITY =========================
    // =====================================================

    public List<User> getAll() {
        return userDAO.findAll();
    }

    public User getById(int id) {
        return userDAO.findById(id);
    }

    // =====================================================
    // ===================== INSERT =========================
    // =====================================================

    public boolean insert(User u) throws ValidationException {

        validateUser(u, true);

        // hash password
        u.setPasswordHash(PasswordUtil.hash(u.getPasswordHash()));

        return userDAO.insert(u);
    }

    // =====================================================
    // ===================== UPDATE =========================
    // =====================================================

    public boolean update(User u) throws ValidationException {

        if (u.getId() == 0) {
            throw new ValidationException("User ID is required");
        }

        validateUser(u, false);

        // xử lý password
        if (u.getPasswordHash() != null && !u.getPasswordHash().isEmpty()) {
            u.setPasswordHash(PasswordUtil.hash(u.getPasswordHash()));
        } else {
            User old = userDAO.findById(u.getId());
            u.setPasswordHash(old.getPasswordHash());
        }

        return userDAO.update(u);
    }

    // =====================================================
    // ===================== DELETE =========================
    // =====================================================

    public boolean delete(int id) {
        return userDAO.deleteById(id);
    }

    // =====================================================
    // ===================== ROLE ===========================
    // =====================================================

    public List<Role> getAllRoles() {
        return roleDAO.findAll();
    }

    public String getRoleCodeById(int roleId) {
        Role r = roleDAO.findById(roleId);
        return r != null ? r.getCode() : "";
    }

    public int getRoleIdByCode(String code) {
        Role r = roleDAO.findByCode(code);
        return r != null ? r.getId() : 0;
    }

    // =====================================================
    // ===================== VALIDATION =====================
    // =====================================================

    private void validateUser(User u, boolean isInsert) throws ValidationException {

        if (u.getUsername() == null || u.getUsername().isEmpty()) {
            throw new ValidationException("Username is required");
        }

        if (isInsert) {
            if (u.getPasswordHash() == null || u.getPasswordHash().isEmpty()) {
                throw new ValidationException("Password is required");
            }
        }

        if (u.getFullName() == null || u.getFullName().isEmpty()) {
            throw new ValidationException("Full name is required");
        }

        if (u.getEmail() == null || u.getEmail().isEmpty()) {
            throw new ValidationException("Email is required");
        }

        if (u.getRoleId() == 0) {
            throw new ValidationException("Role is required");
        }

        if (u.getStatus() == null) {
            throw new ValidationException("Status is required");
        }

        // ===== unique username =====
        User exist = userDAO.findByUsername(u.getUsername());
        if (exist != null) {
            if (isInsert || exist.getId() != u.getId()) {
                throw new ValidationException("Username already exists");
            }
        }

        // ===== unique email =====
        User existEmail = userDAO.findByEmail(u.getEmail());
        if (existEmail != null) {
            if (isInsert || existEmail.getId() != u.getId()) {
                throw new ValidationException("Email already exists");
            }
        }
    }
}