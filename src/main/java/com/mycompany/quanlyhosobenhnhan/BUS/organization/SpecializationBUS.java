package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.SpecializationDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.SpecializationDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Specialization;
import com.mycompany.quanlyhosobenhnhan.enums.SpecializationStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class SpecializationBUS {

    private final SpecializationDAO specializationDAO = new SpecializationDAO();

    public List<SpecializationDTO> getAllDTO() {
        return specializationDAO.getAllDTO();
    }

    public List<SpecializationDTO> searchDTO(String keyword, SpecializationStatus status) {
        return specializationDAO.searchDTO(keyword, status);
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

        if (specialization.getCode() == null || specialization.getCode().isBlank())
            errors.add("Mã chuyên khoa không được để trống");

        if (specialization.getName() == null || specialization.getName().isBlank())
            errors.add("Tên chuyên khoa không được để trống");

        if (!errors.isEmpty())
            throw new ValidationException(errors);
    }
}
