package com.mycompany.quanlyhosobenhnhan.BUS.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import java.util.List;

public class DoctorBUS {

    private final DoctorDAO doctorDAO = new DoctorDAO();

    public List<Doctor> getAll() {
        return doctorDAO.findAll();
    }

    public Doctor getById(int id) {
        return doctorDAO.findById(id);
    }

    public boolean add(Doctor doctor) {
        return doctorDAO.insert(doctor);
    }

    public boolean update(Doctor doctor) {
        Doctor existing = doctorDAO.findById(doctor.getId());
        if (existing == null) {
            throw new RuntimeException("Doctor không tồn tại");
        }
        return doctorDAO.update(doctor);
    }

    public boolean delete(int id) {
        return doctorDAO.deleteById(id);
    }
}
