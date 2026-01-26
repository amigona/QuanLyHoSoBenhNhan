package com.mycompany.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Scanner;

import com.mycompany.infrastructure.DatabaseReset;
import com.mycompany.quanlyhosobenhnhan.BUS.AuthBUS;
import com.mycompany.quanlyhosobenhnhan.DAO.PermissionDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.RoleDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import com.mycompany.quanlyhosobenhnhan.Entity.user.User;
import com.mycompany.quanlyhosobenhnhan.util.DBConnection;
import com.mycompany.quanlyhosobenhnhan.util.PasswordUtil;
import com.mycompany.quanlyhosobenhnhan.util.PermissionUtil;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;

public class TestPermissionByRole {

    public static void main(String[] args) {

        System.out.println("=== INIT DATABASE ===");
        DatabaseReset.resetAllTables();

        System.out.println("=== SETUP TEST USERS ===");
        insertTestUsers();

        AuthBUS authBUS = new AuthBUS();
        RoleDAO roleDAO = new RoleDAO();
        PermissionDAO permissionDAO = new PermissionDAO();

        Scanner sc = new Scanner(System.in);

        // ================= LOGIN TEST =================
        System.out.println("\n=== LOGIN FROM CONSOLE ===");

        boolean loginOk = loginFromConsole(authBUS, sc);

        User user = SessionContext.getUser();
        if (loginOk && user != null) {

            Role role = roleDAO.findById(user.getRoleId());
            List<String> permissions = permissionDAO.findPermissionCodesByUserId(user.getId());

            System.out.println("\nUser Info:");
            System.out.println("  ID: " + user.getId());
            System.out.println("  Username: " + user.getUsername());
            System.out.println("  Role: " + (role != null ? role.getRoleName() : "Unknown"));
            System.out.println("  Permissions: " + permissions);

            System.out.println("\nPermission Check:");
            System.out.println("USER_MANAGE: " +
                    SessionContext.hasPermission(PermissionUtil.USER_MANAGE));
            System.out.println("PATIENT_CREATE: " +
                    SessionContext.hasPermission(PermissionUtil.PATIENT_CREATE));
            System.out.println("MEDICINE_MANAGE: " +
                    SessionContext.hasPermission(PermissionUtil.MEDICINE_MANAGE));
        } else {
            System.out.println("Login failed or user not found.");
        }

        SessionContext.clear();

        // ================= TEST ROLE-USER-PERMISSION TABLES =================
        System.out.println("\n=== TEST ROLE-USER-PERMISSION TABLES ===");
        testRoleUserPermissionTables();
    }

    // ================= HELPER METHODS =================

    private static boolean loginFromConsole(AuthBUS authBUS, Scanner sc) {
        String username;
        String password;

        do {
            System.out.print("Username: ");
            username = sc.nextLine().trim();

            if (username.isEmpty()) {
                System.out.println("Username không được để trống.");
            }
        } while (username.isEmpty());

        do {
            System.out.print("Password: ");
            password = sc.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("Password không được để trống.");
            }
        } while (password.isEmpty());

        boolean loginOk = authBUS.login(username, password);
        System.out.println("Login result: " + loginOk);

        return loginOk;
    }

    private static void testRoleUserPermissionTables() {
        RoleDAO roleDAO = new RoleDAO();
        PermissionDAO permissionDAO = new PermissionDAO();

        System.out.println("All Roles:");
        List<Role> roles = roleDAO.findAll();
        for (Role role : roles) {
            System.out.println("  " + role.getId() + ": " + role.getRoleName());
        }

        System.out.println("All Permissions:");
        List<com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission> permissions = permissionDAO.findAll();
        for (com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission perm : permissions) {
            System.out.println("  " + perm.getId() + ": " + perm.getPermissionCode());
        }

        System.out.println("Permissions for admin user (id = 1):");
        List<String> adminPerms = permissionDAO.findPermissionCodesByUserId(1);
        System.out.println("  " + adminPerms);
    }

    private static void insertTestUsers() {
        try (Connection conn = DBConnection.getConnection()) {

            // ADMIN user (role_id = 1)
            try (PreparedStatement ps = conn.prepareStatement("""
                    INSERT IGNORE INTO users (username, password_hash, role_id, is_active)
                    VALUES (?, ?, ?, ?)
                    """)) {
                ps.setString(1, "admin");
                ps.setString(2, PasswordUtil.hash("123456"));
                ps.setInt(3, 1);
                ps.setBoolean(4, true);
                ps.executeUpdate();
            }

            // STAFF user (role_id = 3)
            try (PreparedStatement ps = conn.prepareStatement("""
                    INSERT IGNORE INTO users (username, password_hash, role_id, is_active)
                    VALUES (?, ?, ?, ?)
                    """)) {
                ps.setString(1, "staff01");
                ps.setString(2, PasswordUtil.hash("123456"));
                ps.setInt(3, 3);
                ps.setBoolean(4, true);
                ps.executeUpdate();
            }

            System.out.println("Test users inserted.");

        } catch (Exception e) {
            throw new RuntimeException("Insert test users failed", e);
        }
    }
}
