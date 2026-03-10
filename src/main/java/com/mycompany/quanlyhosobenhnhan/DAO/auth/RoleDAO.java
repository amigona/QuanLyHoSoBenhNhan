package com.mycompany.quanlyhosobenhnhan.DAO.auth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

public class RoleDAO extends BaseDAO<Role> {

    @Override
    protected Role mapResultSet(ResultSet rs) throws SQLException {

        Role role = new Role();

        role.setId(rs.getInt("id"));
        role.setCode(rs.getString("code"));
        role.setName(rs.getString("name"));
        role.setDescription(rs.getString("description"));

        return role;
    }

    // Thêm role
    public boolean insert(Role role) {

        String sql = """
            INSERT INTO roles (code, name, description)
            VALUES (?, ?, ?)
        """;

        return executeUpdate(
                sql,
                role.getCode(),
                role.getName(),
                role.getDescription()
        );
    }

    // Cập nhật role
    public boolean update(Role role) {

        String sql = """
            UPDATE roles
            SET code=?, name=?, description=?, updated_at = GETDATE()
            WHERE id=? AND deleted_at IS NULL
        """;

        return executeUpdate(
                sql,
                role.getCode(),
                role.getName(),
                role.getDescription(),
                role.getId()
        );
    }

    // Xóa mềm
    public boolean deleteById(int id) {

        String sql = """
            UPDATE roles
            SET deleted_at = GETDATE()
            WHERE id=?
        """;

        return executeUpdate(sql, id);
    }

    // Tìm role theo ID
    public Role findById(int id) {

        String sql = """
            SELECT *
            FROM roles
            WHERE id=? AND deleted_at IS NULL
        """;

        return executeQuerySingle(sql, id);
    }

    // Lấy tất cả role
    public List<Role> findAll() {

        String sql = """
            SELECT *
            FROM roles
            WHERE deleted_at IS NULL
        """;

        return executeQuery(sql);
    }

    // Tìm role theo code
    public Role findByCode(String code) {

        String sql = """
            SELECT *
            FROM roles
            WHERE code=? AND deleted_at IS NULL
        """;

        return executeQuerySingle(sql, code);
    }
}