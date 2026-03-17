package com.mycompany.quanlyhosobenhnhan.BUS.patient;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class PatientBUS {

    private final PatientDAO patientDAO = new PatientDAO();

    public List<Patient> getAll() {
        return patientDAO.findAll();
    }

    public Patient getById(int id) {
        return patientDAO.findById(id);
    }

    public List<Patient> search(String keyword, PatientStatus status) {
        return patientDAO.search(keyword, status);
    }

    public boolean insert(Patient p) throws ValidationException {
        validatePatient(p, true);
        return patientDAO.insert(p);
    }

    public boolean update(Patient p) throws ValidationException {
        if (p.getId() == 0) {
            throw new ValidationException("Patient ID is required");
        }
        validatePatient(p, false);
        return patientDAO.update(p);
    }

    public boolean delete(int id) {
        return patientDAO.deleteById(id);
    }

    private void validatePatient(Patient p, boolean isInsert) throws ValidationException {
        // Họ tên >= 3 ký tự
        if (p.getFullName() == null || p.getFullName().trim().length() < 3) {
            throw new ValidationException("Họ tên phải có ít nhất 3 ký tự");
        }

        // Địa chỉ >= 3 ký tự
        if (p.getAddress() == null || p.getAddress().trim().length() < 3) {
            throw new ValidationException("Địa chỉ phải có ít nhất 3 ký tự");
        }

        // Email (copy UserBUS)
        validateEmail(p.getEmail(), p.getId());

        // Phone: 0 + 9 số
        if (p.getPhone() == null || p.getPhone().trim().isEmpty()) {
            throw new ValidationException("Điện thoại không được để trống");
        }
        String phone = p.getPhone().trim();
        if (!phone.matches("^0\\\\d{9}$")) {
            throw new ValidationException("Điện thoại phải bắt đầu bằng 0 + đúng 9 số (0xxxxxxxxx)");
        }
        if (patientDAO.existsByPhone(phone, p.getId())) {
            throw new ValidationException("Điện thoại đã tồn tại");
        }

        // Gender 0(Nam)/1(Nữ)
        if (p.getGender() != 0 && p.getGender() != 1) {
            throw new ValidationException("Giới tính phải là Nam(0) hoặc Nữ(1)");
        }

        // Status not null
        if (p.getStatus() == null) {
            throw new ValidationException("Trạng thái không được để trống");
        }

        // Ngày sinh dd/MM/yyyy format (optional - GUI handle)
        if (p.getDateOfBirth() == null) {
            throw new ValidationException("Ngày sinh không được để trống");
        }
    }

    private void validateEmail(String email, Integer patientId) throws ValidationException {
        if (email == null || email.trim().isEmpty()) {
            throw new ValidationException("Email không được để trống");
        }
        email = email.trim();
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        if (!email.matches(regex)) {
            throw new ValidationException("Email không hợp lệ");
        }
        if (patientDAO.existsByEmail(email, patientId)) {
            throw new ValidationException("Email đã tồn tại");
        }
    }
}
