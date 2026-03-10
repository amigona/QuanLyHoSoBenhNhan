package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.enums.UserStatus;

public class UserDAO extends BaseDAO<User> {

    @Override
    protected User mapResultSet(ResultSet rs) throws SQLException {

        User user = new User();

        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setRoleId(rs.getInt("role_id"));
        user.setStatus(UserStatus.fromValue(rs.getInt("status")));

        return user;
    }

    // Thêm user
    public boolean insert(User user) {

        String sql = """
            INSERT INTO users 
            (username, password_hash, full_name, email, role_id, status)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        return executeUpdate(
                sql,
                user.getUsername(),
                user.getPasswordHash(),
                user.getFullName(),
                user.getEmail(),
                user.getRoleId(),
                user.getStatus().getValue()
        );
    }

    // Cập nhật user
    public boolean update(User user) {

        String sql = """
            UPDATE users
            SET username=?,
                password_hash=?,
                full_name=?,
                email=?,
                role_id=?,
                status=?,
                updated_at = GETDATE()
            WHERE id=? AND deleted_at IS NULL
        """;

        return executeUpdate(
                sql,
                user.getUsername(),
                user.getPasswordHash(),
                user.getFullName(),
                user.getEmail(),
                user.getRoleId(),
                user.getStatus().getValue(),
                user.getId()
        );
    }

    // Xóa mềm
    public boolean deleteById(int id) {

        String sql = """
            UPDATE users
            SET deleted_at = GETDATE()
            WHERE id=?
        """;

        return executeUpdate(sql, id);
    }

    // Tìm theo id
    public User findById(int id) {

        String sql = """
            SELECT *
            FROM users
            WHERE id=? AND deleted_at IS NULL
        """;

        return executeQuerySingle(sql, id);
    }

    // Lấy tất cả user
    public List<User> findAll() {

        String sql = """
            SELECT *
            FROM users
            WHERE deleted_at IS NULL
        """;

        return executeQuery(sql);
    }

    // Tìm theo username
    public User findByUsername(String username) {

        String sql = """
            SELECT *
            FROM users
            WHERE username=? AND deleted_at IS NULL
        """;

        return executeQuerySingle(sql, username);
    }
}