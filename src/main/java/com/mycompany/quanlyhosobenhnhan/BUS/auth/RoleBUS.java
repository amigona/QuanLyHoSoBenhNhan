package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

import java.util.List;

public class RoleBUS {

    private final RoleDAO roleDAO = new RoleDAO();

    // Get all roles
    public List<Role> getAllRoles() {
        return roleDAO.findAll();
    }

    // Get role by ID
    public Role getRoleById(int id) {
        return roleDAO.findById(id);
    }

    // Add role
    public boolean addRole(Role role) {

        if (role.getCode() == null || role.getCode().isEmpty()) {
            System.out.println("Code cannot be empty");
            return false;
        }

        if (roleDAO.findByCode(role.getCode()) != null) {
            System.out.println("Role code already exists");
            return false;
        }

        return roleDAO.insert(role);
    }

    // Update role
    public boolean updateRole(Role role) {

        if (role.getId() <= 0) {
            return false;
        }

        return roleDAO.update(role);
    }

    // Delete role
    public boolean deleteRole(int id) {

        if (id <= 0) {
            return false;
        }

        return roleDAO.deleteById(id);
    }
}