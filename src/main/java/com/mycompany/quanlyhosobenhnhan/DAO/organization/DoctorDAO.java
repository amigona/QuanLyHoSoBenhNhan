package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DoctorDAO extends BaseDAO<Doctor> {

    @Override
    protected Doctor mapResultSet(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("id"));
        doctor.setDepartmentId(rs.getInt("department_id"));
        doctor.setLicenseNumber(rs.getString("license_number"));
        doctor.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        doctor.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        doctor.setIsDeleted(rs.getBoolean("is_deleted"));
        doctor.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return doctor;
    }

    public List<Doctor> findAll() {
        String sql = "SELECT * FROM doctors WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Doctor findById(int id) {
        String sql = "SELECT * FROM doctors WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public List<Doctor> findByDepartmentId(int departmentId) {
        String sql = "SELECT * FROM doctors WHERE department_id = ? AND is_deleted = false";
        return executeQuery(sql, departmentId);
    }

    public Doctor findByLicenseNumber(String licenseNumber) {
        String sql = "SELECT * FROM doctors WHERE license_number = ? AND is_deleted = false";
        return executeQuerySingle(sql, licenseNumber);
    }

    public Long insert(Doctor doctor) {
        String sql = "INSERT INTO doctors (department_id, license_number, created_at, is_deleted) VALUES (?, ?, NOW(), false)";
        return executeInsertAndReturnId(sql, doctor.getDepartmentId(), doctor.getLicenseNumber());
    }

    public boolean update(Doctor doctor) {
        String sql = "UPDATE doctors SET department_id = ?, license_number = ?, updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, doctor.getDepartmentId(), doctor.getLicenseNumber(), doctor.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE doctors SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
