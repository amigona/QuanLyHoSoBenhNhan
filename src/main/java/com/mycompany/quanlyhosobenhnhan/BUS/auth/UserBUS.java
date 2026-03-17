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

        return userDAO.searchDTO(keyword, roleCode, status);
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

        if (u.getUsername() == null || u.getUsername().length() < 6) {
            throw new ValidationException("Username phải có ít nhất 6 ký tự");
        }

        if (isInsert) {
            if (u.getPasswordHash() == null || u.getPasswordHash().length() < 6) {
                throw new ValidationException("Password phải có ít nhất 6 ký tự");
            }
        } else if (u.getPasswordHash() != null && !u.getPasswordHash().isEmpty() && u.getPasswordHash().length() < 6) {
            throw new ValidationException("Password mới phải có ít nhất 6 ký tự");
        }

        if (u.getFullName() == null || u.getFullName().length() < 3) {
            throw new ValidationException("Họ tên phải có ít nhất 3 ký tự");
        }

        validateEmail(u.getEmail(), u.getId());

        if (u.getRoleId() <= 0) {
            throw new ValidationException("Role phải được chọn cụ thể, không được chọn ALL");
        }

        if (u.getStatus() == null) {
            throw new ValidationException("Status phải được chọn cụ thể, không được chọn ALL");
        }

        // ===== unique username =====
        User exist = userDAO.findByUsername(u.getUsername());
        if (exist != null) {
            if (isInsert || exist.getId() != u.getId()) {
                throw new ValidationException("Username đã tồn tại");
            }
        }

    }

    private void validateEmail(String email, Integer userId) throws ValidationException {
        if (email == null || email.trim().isEmpty()) {
            throw new ValidationException("Email không được để trống");
        }

        email = email.trim();

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        if (!email.matches(regex)) {
            throw new ValidationException("Email không hợp lệ");
        }

        // check trùng (trừ chính nó khi update)
        if (userDAO.existsByEmail(email, userId)) {
            throw new ValidationException("Email đã tồn tại");
        }
    }
}
