package com.mycompany.quanlyhosobenhnhan.DAO.patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;

public class PatientDAO extends BaseDAO<Patient> {

    private static final String TABLE = "patients";

    @Override
    protected Patient mapResultSet(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setId(rs.getInt("id"));
        patient.setFullName(rs.getString("full_name"));
        patient.setGender(rs.getString("gender"));
        patient.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        patient.setPhone(rs.getString("phone"));
        patient.setAddress(rs.getString("address"));
        patient.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            patient.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        patient.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            patient.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return patient;
    }

    public Patient findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public List<Patient> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY id";
        return executeQuery(sql);
    }

    public List<Patient> findByGender(String gender) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE gender = ? AND is_deleted = false ORDER BY id";
        return executeQuery(sql, gender);
    }

    public int insert(Patient patient) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (full_name, gender, date_of_birth, phone, address, created_at, is_deleted) " +
                "VALUES (?, ?, ?, ?, ?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                patient.getFullName(),
                patient.getGender(),
                patient.getDateOfBirth(),
                patient.getPhone(),
                patient.getAddress()));
    }

    public void update(Patient patient) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET full_name = ?, gender = ?, date_of_birth = ?, phone = ?, address = ?, updated_at = NOW() " +
                "WHERE id = ?";
        executeUpdate(sql,
                patient.getFullName(),
                patient.getGender(),
                patient.getDateOfBirth(),
                patient.getPhone(),
                patient.getAddress(),
                patient.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}
