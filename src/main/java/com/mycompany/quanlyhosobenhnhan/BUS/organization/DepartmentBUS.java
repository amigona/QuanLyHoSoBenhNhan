package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.DepartmentDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;

import java.util.List;

public class DepartmentBUS {

    private final DepartmentDAO departmentDAO;

    public DepartmentBUS() {
        departmentDAO = new DepartmentDAO();
    }

    // Lấy tất cả khoa
    public List<Department> getAllDepartments() {
        return departmentDAO.findAll();
    }

    // Tìm theo ID
    public Department getDepartmentById(int id) {
        return departmentDAO.findById(id);
    }

    // Thêm khoa
    public boolean addDepartment(Department department) {
        return departmentDAO.insert(department);
    }

    // Cập nhật khoa
    public boolean updateDepartment(Department department) {
        return departmentDAO.update(department);
    }

    // Xoá khoa
    public boolean deleteDepartment(int id) {
        return departmentDAO.deleteById(id);
    }
}