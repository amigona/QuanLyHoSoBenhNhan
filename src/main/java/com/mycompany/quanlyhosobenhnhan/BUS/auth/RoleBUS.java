package com.mycompany.quanlyhosobenhnhan.BUS.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import java.util.List;

public class RoleBUS {

    private final RoleDAO roleDAO = new RoleDAO();

    public List<Role> getAllRoles() {
        return roleDAO.findAll();
    }

    public Role getRoleById(int id) {
        return roleDAO.findById(id);
    }

    public boolean addRole(Role role) {
        if (roleDAO.findByCode(role.getCode()) != null) {
            throw new RuntimeException("Role code đã tồn tại");
        }
        return roleDAO.insert(role);
    }

    public boolean updateRole(Role role) {
        return roleDAO.update(role);
    }

    public boolean deleteRole(int id) {
        return roleDAO.deleteById(id);
    }

    public Role getByCode(String code) {
        return roleDAO.findByCode(code);
    }
}
