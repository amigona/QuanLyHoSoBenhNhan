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

        if (role.getCode() == null || role.getCode().isEmpty()) {
            throw new ValidationException("Role code is required");
        }

        if (role.getName() == null || role.getName().isEmpty()) {
            throw new ValidationException("Role name is required");
        }

        // ===== unique code =====
        Role exist = roleDAO.findByCode(role.getCode());

        if (exist != null) {
            if (isInsert || exist.getId() != role.getId()) {
                throw new ValidationException("Role code already exists");
            }
        }
    }
}