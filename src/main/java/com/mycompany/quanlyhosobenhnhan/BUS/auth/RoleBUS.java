package com.mycompany.quanlyhosobenhnhan.BUS.auth;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class RoleBUS {

    private final RoleDAO roleDAO = new RoleDAO();

    public List<Role> getAllRoles() {
        return roleDAO.findAll();
    }

    public Role getById(int id) {
        return roleDAO.findById(id);
    }

    public Role getByCode(String code) {
        return roleDAO.findByCode(code);
    }

    public boolean addRole(Role role) throws ValidationException {

        validateRole(role, true);

        if (roleDAO.findByCode(role.getCode()) != null)
            throw new ValidationException("Role code đã tồn tại");

        return roleDAO.insert(role);
    }

    public boolean updateRole(Role role) throws ValidationException {

        validateRole(role, false);

        Role existing = roleDAO.findByCode(role.getCode());

        if (existing != null && existing.getId() != role.getId())
            throw new ValidationException("Role code đã tồn tại");

        return roleDAO.update(role);
    }

    public boolean deleteRole(int id) {
        return roleDAO.deleteById(id);
    }

    private void validateRole(Role role, boolean isCreate) throws ValidationException {

        List<String> errors = new ArrayList<>();

        if (role.getCode() == null || role.getCode().isBlank())
            errors.add("Role code không được để trống");

        if (role.getName() == null || role.getName().isBlank())
            errors.add("Role name không được để trống");

        if (!errors.isEmpty())
            throw new ValidationException(errors);
    }
}