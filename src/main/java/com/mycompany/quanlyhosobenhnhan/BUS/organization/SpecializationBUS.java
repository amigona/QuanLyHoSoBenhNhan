package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.SpecializationDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.SpecializationDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Specialization;
import com.mycompany.quanlyhosobenhnhan.enums.SpecializationStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;

public class SpecializationBUS {

    private final SpecializationDAO specializationDAO = new SpecializationDAO();

    public List<SpecializationDTO> getAllDTO() {
        return specializationDAO.getAllDTO();
    }

    public List<SpecializationDTO> searchDTO(String keyword, SpecializationStatus status) {
        return specializationDAO.searchDTO(keyword, status);
    }

    public List<Specialization> getAll() {
        return specializationDAO.findAll();
    }

    public int getIdByCode(String code) {
        Specialization s = specializationDAO.findByCode(code);
        return s != null ? s.getId() : -1;
    }

    public boolean add(Specialization specialization) throws ValidationException {

        validateSpecialization(specialization, true);

        if (specializationDAO.findByCode(specialization.getCode()) != null)
            throw new ValidationException("Mã chuyên khoa đã tồn tại");

        return specializationDAO.insert(specialization);
    }

    public boolean update(Specialization specialization) throws ValidationException {
        if (specialization.getId() == 0) {
            throw new ValidationException("ID chuyên khoa là bắt buộc");
        }

        validateSpecialization(specialization, false);

        Specialization existing = specializationDAO.findByCode(specialization.getCode());

        if (existing != null && existing.getId() != specialization.getId())
            throw new ValidationException("Mã chuyên khoa đã tồn tại");

        return specializationDAO.update(specialization);
    }

    public boolean delete(int id) {
        return specializationDAO.deleteById(id);
    }

    private void validateSpecialization(Specialization specialization, boolean isCreate) throws ValidationException {
        List<String> errors = new ArrayList<>();

        try {
            String code = ValidationUtil.normalizeUppercase(
                    specialization.getCode(),
                    "Mã chuyên khoa không được để trống");
            if (code.length() < 3) {
                errors.add("Mã chuyên khoa phải từ 3 ký tự trở lên");
            } else {
                specialization.setCode(code);
            }
        } catch (ValidationException ex) {
            errors.add(ex.getMessage());
        }

        try {
            specialization.setName(ValidationUtil.requireMinLength(
                    specialization.getName(),
                    3,
                    "Tên chuyên khoa phải từ 3 ký tự trở lên"));
        } catch (ValidationException ex) {
            errors.add(ex.getMessage());
        }

        if (specialization.getDepartmentId() <= 0) {
            errors.add("Khoa phải được chọn cụ thể, không được chọn ALL");
        }

        if (specialization.getDescription() == null || specialization.getDescription().trim().isEmpty()) {
            specialization.setDescription("");
        } else {
            specialization.setDescription(specialization.getDescription().trim());
        }

        if (specialization.getStatus() == null) {
            errors.add("Trạng thái phải được chọn cụ thể, không được chọn ALL");
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }
}
