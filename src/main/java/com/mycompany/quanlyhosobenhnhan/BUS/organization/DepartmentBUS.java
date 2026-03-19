package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DepartmentDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.DepartmentDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;
import java.util.List;

public class DepartmentBUS {

    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    // =====================================================
    // ===================== DTO (UI) =======================
    // =====================================================

    public List<DepartmentDTO> getAllDTO() {
        return departmentDAO.findAllDTO();
    }

    public List<DepartmentDTO> searchDTO(
            String keyword,
            String codeFilter,
            DepartmentStatus status) {

        return departmentDAO.searchDTO(keyword, codeFilter, status);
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

    public int getIdByCode(String code) {
        Department department = departmentDAO.findByCode(code);
        return department != null ? department.getId() : 0;
    }

    public List<Department> search(
            String keyword,
            String codeFilter,
            DepartmentStatus status) {

        return departmentDAO.search(keyword, codeFilter, status);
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
            throw new ValidationException("ID khoa là bắt buộc");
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
        String trimmedCode = ValidationUtil.normalizeUppercase(
                d.getCode(),
                "Mã phòng ban không được để trống");
        if (trimmedCode.length() != 4 || !trimmedCode.matches("[A-Z]{4}")) {
            throw new ValidationException("Mã phòng ban phải đúng 4 ký tự in hoa");
        }
        d.setCode(trimmedCode);

        d.setName(ValidationUtil.requireMinLength(
                d.getName(),
                3,
                "Tên khoa phải có ít nhất 3 ký tự"));

        if (d.getDescription() == null || d.getDescription().trim().isEmpty()) {
            d.setDescription("");
        } else {
            d.setDescription(d.getDescription().trim());
        }

        if (d.getStatus() == null) {
            throw new ValidationException("Trạng thái phải được chọn cụ thể, không được chọn ALL");
        }

        if (departmentDAO.existsByCode(trimmedCode, d.getId())) {
            throw new ValidationException("Mã khoa đã tồn tại");
        }
    }
}
