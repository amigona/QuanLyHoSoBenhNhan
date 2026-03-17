package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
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

        Timestamp created = rs.getTimestamp("created_at");
        if (created != null)
            doctor.setCreatedAt(created.toLocalDateTime());

        Timestamp updated = rs.getTimestamp("updated_at");
        if (updated != null)
            doctor.setUpdatedAt(updated.toLocalDateTime());

        Timestamp deleted = rs.getTimestamp("deleted_at");
        if (deleted != null)
            doctor.setDeletedAt(deleted.toLocalDateTime());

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
}