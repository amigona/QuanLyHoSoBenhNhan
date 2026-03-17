package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.DoctorDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class DoctorBUS {

    private final DoctorDAO doctorDAO = new DoctorDAO();

    // =====================================================
    // ===================== DTO (UI) =======================
    // =====================================================

    public List<DoctorDTO> getAllDTO() {
        return doctorDAO.findAllDTO();
    }

    public List<DoctorDTO> searchDTO(String keyword, DoctorStatus status) {
        return doctorDAO.searchDTO(keyword, status);
    }

    // =====================================================
    // ===================== ENTITY =========================
    // =====================================================

    public List<Doctor> getAll() {
        return doctorDAO.findAll();
    }

    public Doctor getById(int id) {
        return doctorDAO.findById(id);
    }

    // =====================================================
    // ===================== INSERT =========================
    // =====================================================

    public boolean insert(Doctor d) throws ValidationException {

        validateDoctor(d, true);

        return doctorDAO.insert(d);
    }

    // =====================================================
    // ===================== UPDATE =========================
    // =====================================================

    public boolean update(Doctor d) throws ValidationException {

        if (d.getId() == 0) {
            throw new ValidationException("Doctor ID is required");
        }

        validateDoctor(d, false);

        return doctorDAO.update(d);
    }

    // =====================================================
    // ===================== DELETE =========================
    // =====================================================

    public boolean delete(int id) {
        return doctorDAO.deleteById(id); // hoặc softDelete tùy bạn
    }

    // =====================================================
    // ===================== VALIDATION =====================
    // =====================================================

    private void validateDoctor(Doctor d, boolean isInsert) throws ValidationException {

        if (d.getUserId() <= 0) {
            throw new ValidationException("User không hợp lệ");
        }

        if (d.getSpecializationId() <= 0) {
            throw new ValidationException("Specialization không hợp lệ");
        }

        if (d.getLicenseNumber() == null || d.getLicenseNumber().trim().isEmpty()) {
            throw new ValidationException("License không được để trống");
        }

        if (d.getStatus() == null) {
            throw new ValidationException("Status không hợp lệ");
        }

        // ===== unique license =====
        Doctor exist = doctorDAO.findByLicenseNumber(d.getLicenseNumber());

        if (exist != null) {
            if (isInsert || exist.getId() != d.getId()) {
                throw new ValidationException("License đã tồn tại");
            }
        }

        // ===== 1 user chỉ là 1 doctor =====
        Doctor existUser = doctorDAO.findByUserId(d.getUserId());

        if (existUser != null) {
            if (isInsert || existUser.getId() != d.getId()) {
                throw new ValidationException("User đã là doctor");
            }
        }
    }
}