package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.UserDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;

import java.util.List;

public class UserBUS {

    private final UserDAO userDAO = new UserDAO();

    // Lấy danh sách user
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    // Tìm user theo id
    public User getUserById(int id) {
        return userDAO.findById(id);
    }

    // Thêm user
    public boolean addUser(User user) {

        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            System.out.println("Username cannot be empty");
            return false;
        }

        if (userDAO.findByUsername(user.getUsername()) != null) {
            System.out.println("Username already exists");
            return false;
        }

        return userDAO.insert(user);
    }

    // Cập nhật user
    public boolean updateUser(User user) {

        if (user.getId() <= 0) {
            return false;
        }

        return userDAO.update(user);
    }

    // Xóa user
    public boolean deleteUser(int id) {

        if (id <= 0) {
            return false;
        }

        return userDAO.deleteById(id);
    }
}