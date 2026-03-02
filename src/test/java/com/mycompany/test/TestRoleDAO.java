package com.mycompany.test;

import java.util.List;

import com.mycompany.infrastructure.DatabaseInitializer;
import com.mycompany.infrastructure.DatabaseReset;
import com.mycompany.quanlyhosobenhnhan.DAO.auth.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

public class TestRoleDAO {

    public static void main(String[] args) {

        System.out.println("=== RESET DATABASE ===");
        DatabaseReset.resetAllTables();
        DatabaseInitializer.init();

        RoleDAO roleDAO = new RoleDAO();

        // ================= INSERT =================
        System.out.println("\n=== INSERT ROLE ===");
        Role testRole = new Role();
        testRole.setRoleName("TEST_ROLE");
        testRole.setDescription("Role dùng để test");

        boolean inserted = roleDAO.insert(testRole);
        System.out.println("Insert result: " + inserted);

        // ================= FIND ALL =================
        System.out.println("\n=== FIND ALL ROLES ===");
        List<Role> roles = roleDAO.findAll();
        for (Role r : roles) {
            System.out.println(
                    r.getId() + " | " +
                            r.getRoleName() + " | " +
                            r.getDescription());
        }

        if (roles.isEmpty()) {
            System.err.println("Không có role nào được insert");
            return;
        }

        int roleId = roles.get(roles.size() - 1).getId();

        // ================= FIND BY ID =================
        System.out.println("\n=== FIND ROLE BY ID ===");
        Role foundRole = roleDAO.findById(roleId);
        if (foundRole != null) {
            System.out.println(
                    "Found: " + foundRole.getRoleName());
        }

        // ================= UPDATE =================
        System.out.println("\n=== UPDATE ROLE ===");
        foundRole.setDescription("Updated description");
        boolean updated = roleDAO.update(foundRole);
        System.out.println("Update result: " + updated);

        // ================= DELETE =================
        System.out.println("\n=== DELETE ROLE ===");
        boolean deleted = roleDAO.deleteById(roleId);
        System.out.println("Delete result: " + deleted);
    }
}