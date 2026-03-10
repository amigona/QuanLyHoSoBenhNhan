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
        doctor.setUserId(rs.getInt("user_id"));
        doctor.setSpecializationId(rs.getInt("specialization_id"));
        doctor.setLicenseNumber(rs.getString("license_number"));
        doctor.setStatus(DoctorStatus.fromValue(rs.getInt("status")));

        return doctor;
    }

    // Thêm bác sĩ
    public boolean insert(Doctor doctor) {
        String sql = """
                INSERT INTO doctors (user_id, specialization_id, license_number, status)
                VALUES (?, ?, ?, ?)
                """;

        return executeUpdate(
                sql,
                doctor.getUserId(),
                doctor.getSpecializationId(),
                doctor.getLicenseNumber(),
                doctor.getStatus().getValue()
        );
    }

    // Cập nhật bác sĩ
    public boolean update(Doctor doctor) {
        String sql = """
                UPDATE doctors
                SET user_id=?, specialization_id=?, license_number=?, status=?, updated_at = GETDATE()
                WHERE id=? AND deleted_at IS NULL
                """;

        return executeUpdate(
                sql,
                doctor.getUserId(),
                doctor.getSpecializationId(),
                doctor.getLicenseNumber(),
                doctor.getStatus().getValue(),
                doctor.getId()
        );
    }

    // Xoá mềm bác sĩ
    public boolean deleteById(int id) {
        String sql = """
                UPDATE doctors
                SET deleted_at = GETDATE()
                WHERE id = ?
                """;

        return executeUpdate(sql, id);
    }

    // Tìm bác sĩ theo ID
    public Doctor findById(int id) {
        String sql = """
                SELECT * 
                FROM doctors
                WHERE id = ? AND deleted_at IS NULL
                """;

        return executeQuerySingle(sql, id);
    }

    // Lấy toàn bộ bác sĩ
    public List<Doctor> findAll() {
        String sql = """
                SELECT * 
                FROM doctors
                WHERE deleted_at IS NULL
                """;

        return executeQuery(sql);
    }
}