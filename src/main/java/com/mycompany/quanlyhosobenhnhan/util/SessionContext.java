package com.mycompany.quanlyhosobenhnhan.util;

import java.util.HashSet;
import java.util.Set;

import com.mycompany.quanlyhosobenhnhan.Entity.user.User;

public class SessionContext {

    private static User currentUser;
    private static final Set<String> permissions = new HashSet<>();

    private SessionContext() {
    }

    public static void setUser(User user) {
        currentUser = user;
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
