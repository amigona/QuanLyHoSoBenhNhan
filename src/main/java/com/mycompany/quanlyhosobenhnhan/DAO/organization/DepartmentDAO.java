package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;

public class DepartmentDAO extends BaseDAO<Department> {

    private static final String TABLE = "departments";

    @Override
    protected Department mapResultSet(ResultSet rs) throws SQLException {
        Department department = new Department();
        department.setId(rs.getInt("id"));
        department.setDepartmentName(rs.getString("department_name"));
        department.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            department.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        department.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            department.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return department;
    }

    public Department findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Department findByName(String departmentName) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE department_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, departmentName);
    }

    public List<Department> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY id";
        return executeQuery(sql);
    }

    public int insert(Department department) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (department_name, created_at, is_deleted) VALUES (?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql, department.getDepartmentName()));
    }

    public void update(Department department) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET department_name = ?, updated_at = NOW() WHERE id = ?";
        executeUpdate(sql, department.getDepartmentName(), department.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}