package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DepartmentDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import java.util.List;

public class DepartmentBUS {

    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    // =====================================================
    // ===================== Search =======================
    // =====================================================

    public List<Department> search(String keyword, String codeFilter, DepartmentStatus status) {
        return departmentDAO.search(keyword, codeFilter, status);
    }

    // =====================================================
    // ===================== ENTITY =========================
    // =====================================================

    public List<Department> getAll() {
        return departmentDAO.findAll();
    }

    public Department getById(int id) {
        return departmentDAO.findById(id);
    }

    // =====================================================
    // ===================== INSERT =========================
    // =====================================================

    public boolean insert(Department d) throws ValidationException {
        validateDepartment(d, true);
        return departmentDAO.insert(d);
    }

    // =====================================================
    // ===================== UPDATE =========================
    // =====================================================

    public boolean update(Department d) throws ValidationException {
        if (d.getId() == 0) {
            throw new ValidationException("Department ID is required");
        }
        validateDepartment(d, false);
        return departmentDAO.update(d);
    }

    // =====================================================
    // ===================== DELETE =========================
    // =====================================================

    public boolean delete(int id) {
        return departmentDAO.deleteById(id);
    }

    // =====================================================
    // ===================== VALIDATION =====================
    // =====================================================

    private void validateDepartment(Department d, boolean isInsert) throws ValidationException {

        // Code: exactly 4 uppercase letters
        String code = d.getCode();
        if (code == null || code.trim().isEmpty()) {
            throw new ValidationException("Mã phòng ban không được để trống");
        }
        String trimmedCode = code.trim().toUpperCase();
        if (trimmedCode.length() != 4 || !trimmedCode.matches("[A-Z]{4}")) {
            throw new ValidationException("Mã phòng ban phải đúng 4 ký tự in hoa");
        }
        d.setCode(trimmedCode); // Normalize to uppercase

        // Name not null
        if (d.getName() == null || d.getName().trim().isEmpty()) {
            throw new ValidationException("Tên phòng ban không được để trống");
        }

        // Description can be null/empty
        if (d.getDescription() == null || d.getDescription().trim().isEmpty()) {
            d.setDescription("");
        }

        // Status not null
        if (d.getStatus() == null) {
            throw new ValidationException("Trạng thái không được để trống");
        }

        // Unique code
        if (departmentDAO.existsByCode(trimmedCode, d.getId())) {
            throw new ValidationException("Mã phòng ban đã tồn tại");
        }

    }
}
