package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DepartmentDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import java.util.List;

public class DepartmentBUS {

    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    public List<Department> getAllDepartments() {
        return departmentDAO.findAll();
    }

    public Department getDepartmentById(int id) {
        return departmentDAO.findById(id);
    }

    public boolean addDepartment(Department department) {
        if (departmentDAO.findByCode(department.getCode()) != null) {
            throw new RuntimeException("Department code đã tồn tại");
        }
        return departmentDAO.insert(department);
    }

    public boolean updateDepartment(Department department) {
        return departmentDAO.update(department);
    }

    public boolean deleteDepartment(int id) {
        return departmentDAO.deleteById(id);
    }

    public Department getByCode(String code) {
        return departmentDAO.findByCode(code);
    }
}
