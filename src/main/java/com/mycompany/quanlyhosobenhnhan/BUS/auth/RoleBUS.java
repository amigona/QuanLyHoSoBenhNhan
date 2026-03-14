package com.mycompany.quanlyhosobenhnhan.BUS.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import java.util.List;

public class RoleBUS {

    private final RoleDAO roleDAO = new RoleDAO();

    public List<Role> getAll() {
        return roleDAO.findAll();
    }

    public Role getById(int id) {
        return roleDAO.findById(id);
    }

    public boolean add(Role role) {
        if (roleDAO.findByCode(role.getCode()) != null) {
            throw new RuntimeException("Role code đã tồn tại");
        }
        return roleDAO.insert(role);
    }

    public boolean update(Role role) {
        Role existing = roleDAO.findById(role.getId());
        if (existing == null) {
            throw new RuntimeException("Role không tồn tại");
        }
        return roleDAO.update(role);
    }

    public boolean delete(int id) {
        return roleDAO.deleteById(id);
    }

    public Role findByCode(String code) {
        return roleDAO.findByCode(code);
    }
}
