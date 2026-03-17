package com.mycompany.quanlyhosobenhnhan.BUS.auth;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class RoleBUS {

    private final RoleDAO roleDAO = new RoleDAO();

    // =====================================================
    // ===================== GET ============================
    // =====================================================

    public List<Role> getAll() {
        return roleDAO.findAll();
    }

    public Role getById(int id) {
        return roleDAO.findById(id);
    }

    public Role getByCode(String code) {
        return roleDAO.findByCode(code);
    }

    // =====================================================
    // ===================== INSERT =========================
    // =====================================================

    public boolean insert(Role role) throws ValidationException {

        validateRole(role, true);

        return roleDAO.insert(role);
    }

    // =====================================================
    // ===================== UPDATE =========================
    // =====================================================

    public boolean update(Role role) throws ValidationException {

        if (role.getId() == 0) {
            throw new ValidationException("Role ID is required");
        }

        validateRole(role, false);

        return roleDAO.update(role);
    }

    // =====================================================
    // ===================== DELETE =========================
    // =====================================================

    public boolean delete(int id) {
        return roleDAO.deleteById(id);
    }

    // =====================================================
    // ===================== VALIDATION =====================
    // =====================================================

    private void validateRole(Role role, boolean isInsert) throws ValidationException {
        String code = role.getCode();
        String name = role.getName();

        if (code == null || code.trim().isEmpty()) {
            throw new ValidationException("Mã vai trò không được để trống");
        }

        if (code.trim().length() < 3) {
            throw new ValidationException("Mã vai trò phải từ 3 ký tự trở lên");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Tên vai trò không được để trống");
        }

        if (name.trim().length() < 3) {
            throw new ValidationException("Tên vai trò phải từ 3 ký tự trở lên");
        }

        // ===== unique code =====
        Role exist = roleDAO.findByCode(code.trim());

        if (exist != null) {
            if (isInsert || exist.getId() != role.getId()) {
                throw new ValidationException("Mã vai trò đã tồn tại");
            }
        }
    }
}