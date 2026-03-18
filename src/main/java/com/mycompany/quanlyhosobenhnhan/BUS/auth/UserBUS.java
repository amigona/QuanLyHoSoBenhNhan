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
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;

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
            throw new ValidationException("ID người dùng là bắt buộc");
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
        String username = ValidationUtil.requireMinLength(
                u.getUsername(),
                6,
                "Tên đăng nhập phải có ít nhất 6 ký tự");
        u.setUsername(username);

        if (isInsert) {
            String password = ValidationUtil.requireMinLength(
                    u.getPasswordHash(),
                    6,
                    "Mật khẩu phải có ít nhất 6 ký tự");
            u.setPasswordHash(password);
        } else if (u.getPasswordHash() != null && !u.getPasswordHash().trim().isEmpty()) {
            String newPassword = u.getPasswordHash().trim();
            if (newPassword.length() < 6) {
                throw new ValidationException("Mật khẩu phải có ít nhất 6 ký tự");
            }
            u.setPasswordHash(newPassword);
        }

        u.setFullName(ValidationUtil.requireMinLength(
                u.getFullName(),
                3,
                "Họ tên phải có ít nhất 3 ký tự"));

        u.setEmail(validateEmail(u.getEmail(), u.getId()));

        if (u.getRoleId() <= 0) {
            throw new ValidationException("Vai trò phải được chọn cụ thể, không được chọn ALL");
        }

        if (u.getStatus() == null) {
            throw new ValidationException("Trạng thái phải được chọn cụ thể, không được chọn ALL");
        }

        // ===== unique username =====
        User exist = userDAO.findByUsername(username);
        if (exist != null) {
            if (isInsert || exist.getId() != u.getId()) {
                throw new ValidationException("Tên đăng nhập đã tồn tại");
            }
        }

    }

    private String validateEmail(String email, Integer userId) throws ValidationException {
        email = ValidationUtil.validateEmail(email);

        // check trùng (trừ chính nó khi update)
        if (userDAO.existsByEmail(email, userId)) {
            throw new ValidationException("Email đã tồn tại");
        }

        return email;
    }
}
