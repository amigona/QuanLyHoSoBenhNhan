package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.UserDTO;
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
        user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            user.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            user.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return user;
    }

    private UserDTO mapToDTO(ResultSet rs) throws SQLException {
        UserDTO dto = new UserDTO();

        dto.setId(rs.getInt("id"));
        dto.setUsername(rs.getString("username"));
        dto.setFullName(rs.getString("full_name"));
        dto.setEmail(rs.getString("email"));
        dto.setRoleCode(rs.getString("role_code"));
        dto.setStatus(UserStatus.fromValue(rs.getInt("status")));

        return dto;
    }

    public List<User> findAll() {
        String sql = "SELECT * FROM users";
        sql = addNotDeletedCondition(sql) + " ORDER BY id ASC";

        return executeQuery(sql);
    }

    public List<UserDTO> findAllDTO() {
        String baseSql = """
                SELECT u.id, u.username, u.full_name, u.email,
                    COALESCE(r.code, 'UNKNOWN') AS role_code,
                    u.status
                FROM users u
                JOIN roles r ON u.role_id = r.id
                """;
        String sql = addNotDeletedCondition(baseSql, "u") + " ORDER BY u.id ASC";
        return executeQuery(sql, this::mapToDTO);
    }

    public boolean insert(User user) {
        String sql = """
                    INSERT INTO users (username, password_hash, full_name, email, role_id, status)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                user.getUsername(),
                user.getPasswordHash(),
                user.getFullName(),
                user.getEmail(),
                user.getRoleId(),
                user.getStatus().getValue());
    }

    public boolean update(User user) {
        String sql = """
                    UPDATE users
                    SET username=?, password_hash=?, full_name=?, email=?, role_id=?, status=?, updated_at=CURRENT_TIMESTAMP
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
                user.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE users SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public User findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM users WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public User findByUsername(String username) {
        return executeQuerySingle(
                "SELECT * FROM users WHERE username=? AND deleted_at IS NULL",
                username);
    }

    public User findByEmail(String email) {
        return executeQuerySingle(
                "SELECT * FROM users WHERE email=? AND deleted_at IS NULL",
                email);
    }

    public List<User> findByRoleId(int roleId) {
        return executeQuery(
                "SELECT * FROM users WHERE role_id=? AND deleted_at IS NULL ORDER BY id",
                roleId);
    }

    public boolean updatePassword(int userId, String newPasswordHash) {
        String sql = """
                    UPDATE users
                    SET password_hash=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(sql, newPasswordHash, userId);
    }

    public boolean updateStatus(int userId, UserStatus status) {
        String sql = """
                    UPDATE users
                    SET status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(sql, status.getValue(), userId);
    }

    public List<UserDTO> searchDTO(String keyword, String roleCode, UserStatus status) {

        StringBuilder sql = new StringBuilder("""
                    SELECT u.id, u.username, u.full_name, u.email, r.code AS role_code, u.status
                    FROM users u
                    JOIN roles r ON u.role_id = r.id
                    WHERE u.deleted_at IS NULL
                """);

        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (u.username LIKE ? OR u.full_name LIKE ? OR u.email LIKE ?)");
            String like = "%" + keyword + "%";
            params.add(like);
            params.add(like);
            params.add(like);
        }

        if (roleCode != null) {
            sql.append(" AND r.code = ?");
            params.add(roleCode);
        }

        if (status != null) {
            sql.append(" AND u.status = ?");
            params.add(status.getValue());
        }

        return executeQuery(sql.toString(), this::mapToDTO, params.toArray());
    }

    public boolean existsByEmail(String email, Integer excludeId) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ? AND deleted_at IS NULL";
        List<Object> params = new ArrayList<>();
        params.add(email.trim());
        if (excludeId != null) {
            sql += " AND id != ?";
            params.add(excludeId);
        }
        Long count = executeScalar(sql, params.toArray());
        return count != null && count > 0;
    }

    public User authenticate(String username, String password) {
        User user = findByUsername(username);
        if (user == null) {
            return null;
        }

        // Kiểm tra trạng thái user
        if (user.getStatus() != UserStatus.ACTIVE) {
            return null;
        }

        // Kiểm tra password
        if (com.mycompany.quanlyhosobenhnhan.util.PasswordUtil.verify(password, user.getPasswordHash())) {
            return user;
        }

        return null;
    }
}
