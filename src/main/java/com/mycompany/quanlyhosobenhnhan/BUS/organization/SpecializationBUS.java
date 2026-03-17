package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.SpecializationDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Specialization;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class SpecializationBUS {

    private final SpecializationDAO specializationDAO = new SpecializationDAO();

    public List<Specialization> getAllSpecializations() {
        return specializationDAO.findAll();
    }

    public Specialization getById(int id) {
        return specializationDAO.findById(id);
    }

    public Specialization getByCode(String code) {
        return specializationDAO.findByCode(code);
    }

    public boolean addSpecialization(Specialization specialization) throws ValidationException {

        validateSpecialization(specialization, true);

        if (specializationDAO.findByCode(specialization.getCode()) != null)
            throw new ValidationException("Specialization code đã tồn tại");

        return specializationDAO.insert(specialization);
    }

    public boolean updateSpecialization(Specialization specialization) throws ValidationException {

        validateSpecialization(specialization, false);

        Specialization existing = specializationDAO.findByCode(specialization.getCode());

        if (existing != null && existing.getId() != specialization.getId())
            throw new ValidationException("Specialization code đã tồn tại");

        return specializationDAO.update(specialization);
    }

    public boolean deleteSpecialization(int id) {
        return specializationDAO.deleteById(id);
    }

    private void validateSpecialization(Specialization specialization, boolean isCreate) throws ValidationException {

        List<String> errors = new ArrayList<>();

        if (specialization.getCode() == null || specialization.getCode().isBlank())
            errors.add("Specialization code không được để trống");

        if (specialization.getName() == null || specialization.getName().isBlank())
            errors.add("Specialization name không được để trống");

        if (!errors.isEmpty())
            throw new ValidationException(errors);
    }
}

