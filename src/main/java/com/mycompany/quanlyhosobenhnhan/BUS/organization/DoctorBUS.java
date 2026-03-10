package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.SpecializationDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.UserDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;

public class DoctorBUS {

    private final DoctorDAO doctorDAO;
    private final SpecializationDAO specializationDAO;
    private final UserDAO userDAO;

    public DoctorBUS() {
        doctorDAO = new DoctorDAO();
        specializationDAO = new SpecializationDAO();
        userDAO = new UserDAO();
    }

    private void validateDoctor(Doctor doctor) {

        if (doctor == null) {
            throw new IllegalArgumentException("Doctor cannot be null");
        }

        if (doctor.getUserId() <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        if (userDAO.findById(doctor.getUserId()) == null) {
            throw new IllegalArgumentException("User does not exist");
        }

        if (doctor.getSpecializationId() <= 0) {
            throw new IllegalArgumentException("Invalid specialization ID");
        }

        if (specializationDAO.findById(doctor.getSpecializationId()) == null) {
            throw new IllegalArgumentException("Specialization does not exist");
        }

        if (doctor.getLicenseNumber() == null || doctor.getLicenseNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("License number cannot be empty");
        }

        if (doctor.getStatus() == null) {
            throw new IllegalArgumentException("Invalid status");
        }
    }

    public boolean addDoctor(Doctor doctor) {
        validateDoctor(doctor);
        return doctorDAO.insert(doctor);
    }

    public boolean updateDoctor(Doctor doctor) {

        if (doctor.getId() <= 0) {
            throw new IllegalArgumentException("Invalid doctor ID");
        }

        validateDoctor(doctor);

        return doctorDAO.update(doctor);
    }

    public boolean deleteDoctor(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid doctor ID");
        }

        return doctorDAO.deleteById(id);
    }

    public Doctor getDoctorById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid doctor ID");
        }

        return doctorDAO.findById(id);
    }

    public List<Doctor> getAllDoctors() {
        return doctorDAO.findAll();
    }
}