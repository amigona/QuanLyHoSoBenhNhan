package com.mycompany.quanlyhosobenhnhan.DAO.patient;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PatientDAO extends BaseDAO<Patient> {

    @Override
    protected Patient mapResultSet(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setId(rs.getInt("id"));
        patient.setFullName(rs.getString("full_name"));
        patient.setGender(rs.getString("gender"));
        patient.setDateOfBirth(rs.getDate("date_of_birth") != null ? rs.getDate("date_of_birth").toLocalDate() : null);
        patient.setPhone(rs.getString("phone"));
        patient.setAddress(rs.getString("address"));
        patient.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        patient.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        patient.setIsDeleted(rs.getBoolean("is_deleted"));
        patient.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return patient;
    }

    public List<Patient> findAll() {
        String sql = "SELECT * FROM patients WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Patient findById(int id) {
        String sql = "SELECT * FROM patients WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public List<Patient> findByPhone(String phone) {
        String sql = "SELECT * FROM patients WHERE phone = ? AND is_deleted = false";
        return executeQuery(sql, phone);
    }

    public List<Patient> findByName(String fullName) {
        String sql = "SELECT * FROM patients WHERE full_name LIKE ? AND is_deleted = false";
        return executeQuery(sql, "%" + fullName + "%");
    }

    public Long insert(Patient patient) {
        String sql = "INSERT INTO patients (full_name, gender, date_of_birth, phone, address, created_at, is_deleted) "
                +
                "VALUES (?, ?, ?, ?, ?, NOW(), false)";
        return executeInsertAndReturnId(sql, patient.getFullName(), patient.getGender(),
                patient.getDateOfBirth(), patient.getPhone(), patient.getAddress());
    }

    public boolean update(Patient patient) {
        String sql = "UPDATE patients SET full_name = ?, gender = ?, date_of_birth = ?, phone = ?, address = ?, " +
                "updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, patient.getFullName(), patient.getGender(),
                patient.getDateOfBirth(), patient.getPhone(), patient.getAddress(), patient.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE patients SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
