package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.UserRole;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserRoleDAO extends BaseDAO<UserRole> {

    @Override
    protected UserRole mapResultSet(ResultSet rs) throws SQLException {
        UserRole ur = new UserRole();
        ur.setUserId(rs.getInt("user_id"));
        ur.setRoleId(rs.getInt("role_id"));
        return ur;
    }

    public boolean insert(UserRole ur) {
        String sql = "INSERT INTO user_roles (user_id, role_id) VALUES (?, ?)";
        return executeUpdate(sql, ur.getUserId(), ur.getRoleId());
    }

    public boolean delete(UserRole ur) {
        return executeUpdate("DELETE FROM user_roles WHERE user_id=? AND role_id=?", ur.getUserId(), ur.getRoleId());
    }

    public List<UserRole> findAll() {
        return executeQuery("SELECT * FROM user_roles");
    }
}
