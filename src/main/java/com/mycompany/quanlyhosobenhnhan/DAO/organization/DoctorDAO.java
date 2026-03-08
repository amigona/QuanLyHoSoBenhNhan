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
        doctor.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            doctor.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            doctor.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return doctor;
    }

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
                doctor.getStatus().getValue());
    }

    public boolean update(Doctor doctor) {
        String sql = """
                    UPDATE doctors
                    SET user_id=?, specialization_id=?, license_number=?, status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                doctor.getUserId(),
                doctor.getSpecializationId(),
                doctor.getLicenseNumber(),
                doctor.getStatus().getValue(),
                doctor.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE doctors SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Doctor findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM doctors WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Doctor findByUserId(int userId) {
        return executeQuerySingle(
                "SELECT * FROM doctors WHERE user_id=? AND deleted_at IS NULL",
                userId);
    }

    public Doctor findByLicenseNumber(String licenseNumber) {
        return executeQuerySingle(
                "SELECT * FROM doctors WHERE license_number=? AND deleted_at IS NULL",
                licenseNumber);
    }

    public List<Doctor> findAll() {
        return executeQuery(
                "SELECT * FROM doctors WHERE deleted_at IS NULL ORDER BY id");
    }

    public List<Doctor> findBySpecializationId(int specializationId) {
        return executeQuery(
                "SELECT * FROM doctors WHERE specialization_id=? AND deleted_at IS NULL ORDER BY id",
                specializationId);
    }

    public List<Doctor> findByStatus(DoctorStatus status) {
        return executeQuery(
                "SELECT * FROM doctors WHERE status=? AND deleted_at IS NULL ORDER BY id",
                status.getValue());
    }

    public boolean updateStatus(int doctorId, DoctorStatus status) {
        String sql = """
                    UPDATE doctors
                    SET status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(sql, status.getValue(), doctorId);
    }
}
