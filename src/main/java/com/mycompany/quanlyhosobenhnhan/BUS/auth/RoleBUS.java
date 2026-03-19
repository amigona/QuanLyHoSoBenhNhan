package com.mycompany.quanlyhosobenhnhan.BUS.auth;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.RoleDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;

public class RoleBUS {

    private final RoleDAO roleDAO = new RoleDAO();

    // =====================================================
    // ===================== DTO (UI) =======================
    // =====================================================

    public List<RoleDTO> getAllDTO() {
        return roleDAO.findAllDTO();
    }

    public List<RoleDTO> searchDTO(String keyword) {
        return roleDAO.searchDTO(keyword);
    }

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
            throw new ValidationException("ID vai trò là bắt buộc");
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
        String code = ValidationUtil.requireMinLength(
                role.getCode(),
                3,
                "Mã vai trò phải từ 3 ký tự trở lên");
        String name = ValidationUtil.requireMinLength(
                role.getName(),
                3,
                "Tên vai trò phải từ 3 ký tự trở lên");
        role.setCode(code);
        role.setName(name);

        // ===== unique code =====
        Role exist = roleDAO.findByCode(code);

        if (exist != null) {
            if (isInsert || exist.getId() != role.getId()) {
                throw new ValidationException("Mã vai trò đã tồn tại");
            }
        }
    }
}
