package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DepartmentDAO extends BaseDAO<Department> {

    @Override
    protected Department mapResultSet(ResultSet rs) throws SQLException {
        Department department = new Department();

        department.setId(rs.getInt("id"));
        department.setCode(rs.getString("code"));
        department.setName(rs.getString("name"));
        department.setDescription(rs.getString("description"));
        department.setStatus(DepartmentStatus.fromValue(rs.getInt("status")));

        return department;
    }

    // Thêm khoa
    public boolean insert(Department department) {
        String sql = """
                INSERT INTO departments (code, name, description, status)
                VALUES (?, ?, ?, ?)
                """;

        return executeUpdate(
                sql,
                department.getCode(),
                department.getName(),
                department.getDescription(),
                department.getStatus().getValue()
        );
    }

    // Cập nhật khoa
    public boolean update(Department department) {
        String sql = """
                UPDATE departments
                SET code=?, name=?, description=?, status=?, updated_at = GETDATE()
                WHERE id=? AND deleted_at IS NULL
                """;

        return executeUpdate(
                sql,
                department.getCode(),
                department.getName(),
                department.getDescription(),
                department.getStatus().getValue(),
                department.getId()
        );
    }

    // Xoá mềm
    public boolean deleteById(int id) {
        String sql = """
                UPDATE departments
                SET deleted_at = GETDATE()
                WHERE id = ?
                """;

        return executeUpdate(sql, id);
    }

    // Tìm theo ID
    public Department findById(int id) {
        String sql = """
                SELECT *
                FROM departments
                WHERE id = ? AND deleted_at IS NULL
                """;

        return executeQuerySingle(sql, id);
    }

    // Lấy tất cả khoa
    public List<Department> findAll() {
        String sql = """
                SELECT *
                FROM departments
                WHERE deleted_at IS NULL
                """;

        return executeQuery(sql);
    }
}