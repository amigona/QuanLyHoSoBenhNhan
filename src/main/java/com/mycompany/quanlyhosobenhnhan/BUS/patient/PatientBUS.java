package com.mycompany.quanlyhosobenhnhan.BUS.patient;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.PatientDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.Gender;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;

public class PatientBUS {

    private final PatientDAO patientDAO = new PatientDAO();

    // =====================================================
    // ===================== DTO (UI) =======================
    // =====================================================

    public List<PatientDTO> getAllDTO() {
        return patientDAO.findAllDTO();
    }

    public List<PatientDTO> searchDTO(String keyword, Gender gender, PatientStatus status) {
        return patientDAO.searchDTO(keyword, gender, status);
    }

    // =====================================================
    // ===================== ENTITY =========================
    // =====================================================

    public List<Patient> getAll() {
        return patientDAO.findAll();
    }

    public Patient getById(int id) {
        return patientDAO.findById(id);
    }

    public List<Patient> search(String keyword, Gender gender, PatientStatus status) {
        return patientDAO.search(keyword, gender, status);
    }

    // =====================================================
    // ===================== INSERT =========================
    // =====================================================

    public boolean insert(Patient p) throws ValidationException {
        validatePatient(p, true);
        return patientDAO.insert(p);
    }

    // =====================================================
    // ===================== UPDATE =========================
    // =====================================================

    public boolean update(Patient p) throws ValidationException {
        if (p.getId() == 0) {
            throw new ValidationException("ID bệnh nhân là bắt buộc");
        }
        validatePatient(p, false);
        return patientDAO.update(p);
    }

    // =====================================================
    // ===================== DELETE =========================
    // =====================================================

    public boolean delete(int id) {
        return patientDAO.deleteById(id);
    }

    // =====================================================
    // ===================== VALIDATION =====================
    // =====================================================

    private void validatePatient(Patient p, boolean isInsert) throws ValidationException {
        p.setFullName(ValidationUtil.requireMinLength(
                p.getFullName(),
                3,
                "Họ tên phải có ít nhất 3 ký tự"));

        p.setAddress(ValidationUtil.requireMinLength(
                p.getAddress(),
                3,
                "Địa chỉ phải có ít nhất 3 ký tự"));

        p.setEmail(validateEmail(p.getEmail(), p.getId()));

        String phone = ValidationUtil.validatePhone(p.getPhone());
        p.setPhone(phone);
        if (patientDAO.existsByPhone(phone, p.getId())) {
            throw new ValidationException("Điện thoại đã tồn tại");
        }

        if (p.getGender() == null) {
            throw new ValidationException("Giới tính phải được chọn cụ thể, không được chọn ALL");
        }

        if (p.getStatus() == null) {
            throw new ValidationException("Trạng thái phải được chọn cụ thể, không được chọn ALL");
        }

        if (p.getDateOfBirth() == null) {
            throw new ValidationException("Ngày sinh không được để trống");
        }
    }

    private String validateEmail(String email, Integer patientId) throws ValidationException {
        String normalizedEmail = ValidationUtil.validateEmail(email);
        if (patientDAO.existsByEmail(normalizedEmail, patientId)) {
            throw new ValidationException("Email đã tồn tại");
        }
        return normalizedEmail;
    }
}
