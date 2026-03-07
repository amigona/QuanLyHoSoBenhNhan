package com.mycompany.quanlyhosobenhnhan.BUS;

import java.util.HashSet;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.PermissionDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.auth.UserDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.util.PasswordUtil;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;

public class AuthBUS {

    private final UserDAO userDAO = new UserDAO();
    private final PermissionDAO permissionDAO = new PermissionDAO();

    public boolean login(String username, String rawPassword) {

        User user = userDAO.findByUsername(username);
        if (user == null || !user.isActive()) {
            return false;
        }

        if (!PasswordUtil.verify(rawPassword, user.getPasswordHash())) {
            return false;
        }

        SessionContext.setUser(user);

        List<String> permissionNames = permissionDAO.findPermissionNamesByUserId(user.getId());

        SessionContext.setPermissions(new HashSet<>(permissionNames));

        return true;
    }

    public void logout() {
        SessionContext.clear();
    }
}
