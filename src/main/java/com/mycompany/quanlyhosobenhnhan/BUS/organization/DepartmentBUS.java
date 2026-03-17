package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DepartmentDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.DepartmentDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import java.util.ArrayList;
import java.util.List;

public class DepartmentBUS {

    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    public List<DepartmentDTO> getAllDTO() {
        return departmentDAO.findAllDTO();
    }

    public List<Department> getAll() {
        return departmentDAO.findAll();
    }

    public Department getById(int id) {
        return departmentDAO.findById(id);
    }

    public boolean add(Department department) {
        if (departmentDAO.findByCode(department.getCode()) != null) {
            throw new RuntimeException("Mã khoa đã tồn tại");
        }
        return departmentDAO.insert(department);
    }

    public boolean update(Department department) {
        Department existing = departmentDAO.findById(department.getId());
        if (existing == null) {
            throw new RuntimeException("Khoa không tồn tại");
        }
        return departmentDAO.update(department);
    }

    public boolean delete(int id) {
        return departmentDAO.deleteById(id);
    }

    public Department findByCode(String code) {
        return departmentDAO.findByCode(code);
    }
}
