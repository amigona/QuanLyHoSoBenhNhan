package com.mycompany.quanlyhosobenhnhan.BUS.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.UserDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.util.PasswordUtil;
import java.util.List;

public class UserBUS {

    private final UserDAO userDAO = new UserDAO();

    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    public User getUserById(int id) {
        return userDAO.findById(id);
    }

    public boolean addUser(User user) {
        if (userDAO.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("Username đã tồn tại");
        }
        user.setPasswordHash(PasswordUtil.hash(user.getPasswordHash()));
        return userDAO.insert(user);
    }

    public boolean updateUser(User user) {
        User existing = userDAO.findById(user.getId());
        if (existing == null) {
            throw new RuntimeException("User không tồn tại");
        }
        if (!user.getPasswordHash().isEmpty()) {
            user.setPasswordHash(PasswordUtil.hash(user.getPasswordHash()));
        } else {
            user.setPasswordHash(existing.getPasswordHash());
        }
        return userDAO.update(user);
    }

    public boolean deleteUser(int id) {
        return userDAO.deleteById(id);
    }

    public User getByUsername(String username) {
        return userDAO.findByUsername(username);
    }

    public User login(String username, String password) {
        return userDAO.authenticate(username, password);
    }
}
