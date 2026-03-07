/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

/**
 *
 * @author HOANG DUY
 */

import java.util.List;
import com.mycompany.quanlyhosobenhnhan.DAO.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.user.Doctor;
import com.mycompany.quanlyhosobenhnhan.DAO.SpecializationDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.UserDAO;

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
            throw new IllegalArgumentException("Doctor không được null");
        }
        if (doctor.getDoctorName() == null || doctor.getDoctorName().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên bác sĩ không được để trống");
        }
        if (doctor.getSpecializationId() <= 0) {
            throw new IllegalArgumentException("Chuyên ngành không hợp lệ");
        }
        if (specializationDAO.findById(doctor.getSpecializationId()) == null) {
            throw new IllegalArgumentException("Chuyên ngành không tồn tại");
        }
        if (doctor.getPhone() == null || doctor.getPhone().trim().isEmpty()) {
            throw new IllegalArgumentException("Số điện thoại không được để trống");
        }
        if (doctor.getEmail() == null || doctor.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email không được để trống");
        }
        if (doctor.getUserId() <= 0) {
            throw new IllegalArgumentException("User ID không hợp lệ");
        }
        if (userDAO.findById(doctor.getUserId()) == null) {
            throw new IllegalArgumentException("User không tồn tại");
        }
    }

    public boolean addDoctor(Doctor doctor) {
        validateDoctor(doctor);
        return doctorDAO.insert(doctor);
    }

    public boolean updateDoctor(Doctor doctor) {
        if (doctor.getId() <= 0) {
            throw new IllegalArgumentException("ID bác sĩ không hợp lệ");
        }
        validateDoctor(doctor);
        return doctorDAO.update(doctor);
    }

    public boolean deleteDoctor(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID bác sĩ không hợp lệ");
        }
        return doctorDAO.deleteById(id);
    }

    public Doctor getDoctorById(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID bác sĩ không hợp lệ");
        }
        return doctorDAO.findById(id);
    }

    public List<Doctor> getAllDoctors() {
        return doctorDAO.findAll();
    }
    
    public List<Doctor> findDoctorByName(String name) {
        return doctorDAO.findByName(name);
    }
}