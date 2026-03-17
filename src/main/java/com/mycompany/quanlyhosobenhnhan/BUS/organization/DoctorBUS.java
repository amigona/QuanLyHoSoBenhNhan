package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class DoctorBUS {

    private final DoctorDAO doctorDAO = new DoctorDAO();

    public List<Doctor> getAllDoctors() {
        return doctorDAO.findAll();
    }

    public Doctor getById(int id) {
        return doctorDAO.findById(id);
    }

    public boolean addDoctor(Doctor doctor) throws ValidationException {

        validateDoctor(doctor, true);

        if (doctorDAO.findByUserId(doctor.getUserId()) != null) {
            throw new ValidationException("User đã là bác sĩ");
        }

        if (doctorDAO.findByLicenseNumber(doctor.getLicenseNumber()) != null) {
            throw new ValidationException("License number đã tồn tại");
        }

        return doctorDAO.insert(doctor);
    }

    public boolean updateDoctor(Doctor doctor) throws ValidationException {

        validateDoctor(doctor, false);

        Doctor existLicense = doctorDAO.findByLicenseNumber(doctor.getLicenseNumber());

        if (existLicense != null && existLicense.getId() != doctor.getId()) {
            throw new ValidationException("License number đã tồn tại");
        }

        return doctorDAO.update(doctor);
    }

    public boolean deleteDoctor(int id) {
        return doctorDAO.deleteById(id);
    }

    private void validateDoctor(Doctor doctor, boolean isCreate) throws ValidationException {

        List<String> errors = new ArrayList<>();

        if (doctor.getUserId() <= 0)
            errors.add("UserId không hợp lệ");

        if (doctor.getSpecializationId() <= 0)
            errors.add("SpecializationId không hợp lệ");

        if (doctor.getLicenseNumber() == null || doctor.getLicenseNumber().isBlank())
            errors.add("License number không được trống");

        if (!errors.isEmpty())
            throw new ValidationException(errors);
    }
}