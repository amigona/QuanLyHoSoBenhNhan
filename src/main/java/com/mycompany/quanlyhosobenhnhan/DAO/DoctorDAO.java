/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author HOANG DUY
 */
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.user.Doctor;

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
        return doctor;
    }

    public boolean insert(Doctor doctor) {
        String sql = """
                    INSERT INTO doctors (doctor_name, specialization_id, phone, email, user_id)
                    VALUES (?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                doctor.getDoctorName(),
                doctor.getSpecializationId(),
                doctor.getPhone(),
                doctor.getEmail(),
                doctor.getUserId());
    }

    public boolean update(Doctor doctor) {
        String sql = """
                    UPDATE doctors
                    SET doctor_name=?, specialization_id=?, phone=?, email=?, user_id=?
                    WHERE id=? AND (is_deleted=0 OR is_deleted IS NULL)
                """;
        return executeUpdate(
                sql,
                doctor.getDoctorName(),
                doctor.getSpecializationId(),
                doctor.getPhone(),
                doctor.getEmail(),
                doctor.getUserId(),
                doctor.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE doctors SET is_deleted=1 WHERE id=?",
                id);
    }

    public Doctor findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM doctors WHERE id=? AND (is_deleted=0 OR is_deleted IS NULL)",
                id);
    }

    public List<Doctor> findAll() {
        return executeQuery(
                "SELECT * FROM doctors WHERE (is_deleted=0 OR is_deleted IS NULL)");
    }
    
    public List<Doctor> findByName(String name) {
        return executeQuery(
            "SELECT * FROM doctors WHERE doctor_name LIKE ? AND (is_deleted = 0 OR is_deleted IS NULL)",
            "%" + name + "%"
        );
    }
}
