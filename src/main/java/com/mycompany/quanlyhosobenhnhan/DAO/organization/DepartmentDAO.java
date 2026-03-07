package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DepartmentDAO extends BaseDAO<Department> {

    @Override
    protected Department mapResultSet(ResultSet rs) throws SQLException {
        Department dept = new Department();
        dept.setId(rs.getInt("id"));
        dept.setDepartmentName(rs.getString("department_name"));
        dept.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        dept.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        dept.setIsDeleted(rs.getBoolean("is_deleted"));
        dept.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return dept;
    }

    public List<Department> findAll() {
        String sql = "SELECT * FROM departments WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Department findById(int id) {
        String sql = "SELECT * FROM departments WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Department findByName(String departmentName) {
        String sql = "SELECT * FROM departments WHERE department_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, departmentName);
    }

    public Long insert(Department dept) {
        String sql = "INSERT INTO departments (department_name, created_at, is_deleted) VALUES (?, NOW(), false)";
        return executeInsertAndReturnId(sql, dept.getDepartmentName());
    }

    public boolean update(Department dept) {
        String sql = "UPDATE departments SET department_name = ?, updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, dept.getDepartmentName(), dept.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE departments SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
