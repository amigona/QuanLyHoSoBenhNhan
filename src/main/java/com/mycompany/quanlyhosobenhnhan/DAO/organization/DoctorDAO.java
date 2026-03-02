package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;

public class DoctorDAO extends BaseDAO<Doctor> {

    @Override
    protected Doctor mapResultSet(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("id"));
        doctor.setDoctorName(rs.getString("doctor_name"));
        doctor.setSpecializationId(rs.getInt("specialization_id"));
        doctor.setPhone(rs.getString("phone"));
        doctor.setEmail(rs.getString("email"));
        doctor.setUserId(rs.getInt("user_id"));
        String status = rs.getString("status");
        if (status != null) {
            doctor.setStatus(DoctorStatus.valueOf(status));
        }
        return doctor;
    }

    public boolean insert(Doctor doctor) {
        String sql = """
                    INSERT INTO doctors (doctor_name, specialization_id, phone, email, user_id, status)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                doctor.getDoctorName(),
                doctor.getSpecializationId(),
                doctor.getPhone(),
                doctor.getEmail(),
                doctor.getUserId(),
                doctor.getStatus() != null ? doctor.getStatus().name() : null);
    }

    public boolean update(Doctor doctor) {
        String sql = """
                    UPDATE doctors
                    SET doctor_name=?, specialization_id=?, phone=?, email=?, user_id=?, status=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                doctor.getDoctorName(),
                doctor.getSpecializationId(),
                doctor.getPhone(),
                doctor.getEmail(),
                doctor.getUserId(),
                doctor.getStatus() != null ? doctor.getStatus().name() : null,
                doctor.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE doctors SET is_deleted=1 WHERE id=?",
                id);
    }

    public Doctor findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM doctors WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Doctor> findAll() {
        return executeQuery(
                "SELECT * FROM doctors WHERE is_deleted=0");
    }
}
