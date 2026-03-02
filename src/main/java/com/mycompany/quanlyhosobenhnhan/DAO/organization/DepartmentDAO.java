package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;

public class DepartmentDAO extends BaseDAO<Department> {

    @Override
    protected Department mapResultSet(ResultSet rs) throws SQLException {
        Department department = new Department();
        department.setId(rs.getInt("id"));
        department.setDepartmentName(rs.getString("department_name"));
        department.setDescription(rs.getString("description"));
        return department;
    }

    public boolean insert(Department department) {
        String sql = """
                    INSERT INTO departments (department_name, description)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                department.getDepartmentName(),
                department.getDescription());
    }

    public boolean update(Department department) {
        String sql = """
                    UPDATE departments
                    SET department_name=?, description=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                department.getDepartmentName(),
                department.getDescription(),
                department.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE departments SET is_deleted=1 WHERE id=?",
                id);
    }

    public Department findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM departments WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Department> findAll() {
        return executeQuery(
                "SELECT * FROM departments WHERE is_deleted=0");
    }
}