package com.mycompany.quanlyhosobenhnhan.util;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.PermissionDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.auth.RolePermissionDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.RolePermission;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;

public class SessionContext {

    private static User currentUser;
    private static final List<Permission> permissions = new ArrayList<>();

    private static final PermissionDAO permissionDAO = new PermissionDAO();
    private static final RolePermissionDAO rolePermissionDAO = new RolePermissionDAO();

    private SessionContext() {
    }

    public static void setUser(User user) {
        currentUser = user;
        if (user != null) {
            loadPermissions(user.getRoleId());
        }
    }

    private static void loadPermissions(int roleId) {
        permissions.clear();

        List<RolePermission> rolePermissions = rolePermissionDAO.findByRoleId(roleId);

        for (RolePermission rp : rolePermissions) {
            Permission permission = permissionDAO.findById(rp.getPermissionId());
            if (permission != null) {
                permissions.add(permission);
            }
        }
    }

    public static User getUser() {
        return currentUser;
    }

    /**
     * Get list of full Permission objects
     */
    public static List<Permission> getPermissions() {
        return new ArrayList<>(permissions);
    }

    /**
     * Legacy: get permission codes
     */
    public static List<String> getPermissionCodes() {
        return permissions.stream()
                .map(Permission::getCode)
                .collect(Collectors.toList());
    }

    /**
     * Check if user has specific permission code
     */
    public static boolean hasPermission(String permissionCode) {
        return permissions.stream()
                .anyMatch(p -> p.getCode().equals(permissionCode));
    }

    public static void clear() {
        currentUser = null;
        permissions.clear();
    }
}
