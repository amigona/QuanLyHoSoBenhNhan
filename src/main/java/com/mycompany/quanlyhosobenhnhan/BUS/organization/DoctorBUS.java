package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import java.util.List;

public class DoctorBUS {

    private final DoctorDAO doctorDAO = new DoctorDAO();

    public List<Doctor> getAllDoctors() {
        return doctorDAO.findAll();
    }

    public Doctor getDoctorById(int id) {
        return doctorDAO.findById(id);
    }

    public boolean addDoctor(Doctor doctor) {
        if (doctorDAO.findByLicenseNumber(doctor.getLicenseNumber()) != null) {
            throw new RuntimeException("License number đã tồn tại");
        }
        return doctorDAO.insert(doctor);
    }

    public boolean updateDoctor(Doctor doctor) {
        return doctorDAO.update(doctor);
    }

    public boolean deleteDoctor(int id) {
        return doctorDAO.deleteById(id);
    }
}
