package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.DoctorDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;

public class DoctorBUS {

    private final DoctorDAO doctorDAO = new DoctorDAO();

    // =====================================================
    // ===================== DTO (UI) =======================
    // =====================================================

    public List<DoctorDTO> getAllDTO() {
        return doctorDAO.findAllDTO();
    }

    public List<DoctorDTO> searchDTO(String keyword, Integer userId, String departmentCode, Integer specializationId,
            DoctorStatus status) {
        return doctorDAO.searchDTO(keyword, userId, departmentCode, specializationId, status);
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

    public Doctor getByUserId(int userId) {
        return doctorDAO.findByUserId(userId);
    }

    public List<DoctorDTO> getActiveBySpecialization(int specializationId) {
        return doctorDAO.searchDTO(null, null, null, specializationId, DoctorStatus.ACTIVE);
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
            throw new ValidationException("ID bác sĩ là bắt buộc");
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
            throw new ValidationException("Người dùng không hợp lệ");
        }

        if (d.getSpecializationId() <= 0) {
            throw new ValidationException("Chuyên khoa không hợp lệ");
        }

        if (d.getLicenseNumber() == null || d.getLicenseNumber().trim().isEmpty()) {
            throw new ValidationException("Số giấy phép không được để trống");
        }
        d.setLicenseNumber(ValidationUtil.requireTrimmed(d.getLicenseNumber(), "Số giấy phép không được để trống"));

        if (d.getStatus() == null) {
            throw new ValidationException("Trạng thái không hợp lệ");
        }

        // ===== unique license =====
        Doctor exist = doctorDAO.findByLicenseNumber(d.getLicenseNumber());

        if (exist != null) {
            if (isInsert || exist.getId() != d.getId()) {
                throw new ValidationException("Số giấy phép đã tồn tại");
            }
        }

        // ===== 1 user chỉ là 1 doctor =====
        Doctor existUser = doctorDAO.findByUserId(d.getUserId());

        if (existUser != null) {
            if (isInsert || existUser.getId() != d.getId()) {
                throw new ValidationException("Người dùng này đã là bác sĩ");
            }
        }
    }
}
