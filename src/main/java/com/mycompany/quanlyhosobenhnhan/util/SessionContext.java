package com.mycompany.quanlyhosobenhnhan.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.PermissionDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.auth.RolePermissionDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.RolePermission;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;

public class SessionContext {

    private static User currentUser;
    private static final Set<String> permissions = new HashSet<>();

    private static final PermissionDAO permissionDAO = new PermissionDAO();
    private static final RolePermissionDAO rolePermissionDAO = new RolePermissionDAO();

    private SessionContext() {
    }

    public static void setUser(User user) {
        currentUser = user;
        // Load permissions when setting user
        if (user != null) {
            loadPermissions(user.getRoleId());
        }
    }

    private static void loadPermissions(int roleId) {
        permissions.clear();

        // Get all role permissions
        List<RolePermission> rolePermissions = rolePermissionDAO.findByRoleId(roleId);

        // Get permission codes
        for (RolePermission rp : rolePermissions) {
            Permission permission = permissionDAO.findById(rp.getPermissionId());
            if (permission != null && permission.getCode() != null) {
                permissions.add(permission.getCode());
            }
        }
    }

    public static User getUser() {
        return currentUser;
    }

    public static void setPermissions(Set<String> permissionCodes) {
        permissions.clear();
        permissions.addAll(permissionCodes);
    }

    public static boolean hasPermission(String permissionCode) {
        return permissions.contains(permissionCode);
    }

    public static void clear() {
        currentUser = null;
        permissions.clear();
    }
}
