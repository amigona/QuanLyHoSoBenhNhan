package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Prescription;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PrescriptionDAO extends BaseDAO<Prescription> {

    @Override
    protected Prescription mapResultSet(ResultSet rs) throws SQLException {
        Prescription prescription = new Prescription();
        prescription.setId(rs.getInt("id"));
        prescription.setMedicalRecordId(rs.getInt("medical_record_id"));
        prescription.setStatus(rs.getString("status"));
        prescription.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        return prescription;
    }

    public List<Prescription> findAll() {
        String sql = "SELECT * FROM prescriptions";
        return executeQuery(sql);
    }

    public Prescription findById(int id) {
        String sql = "SELECT * FROM prescriptions WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<Prescription> findByMedicalRecordId(int medicalRecordId) {
        String sql = "SELECT * FROM prescriptions WHERE medical_record_id = ?";
        return executeQuery(sql, medicalRecordId);
    }

    public List<Prescription> findByStatus(String status) {
        String sql = "SELECT * FROM prescriptions WHERE status = ?";
        return executeQuery(sql, status);
    }

    public Long insert(Prescription prescription) {
        String sql = "INSERT INTO prescriptions (medical_record_id, status, created_at) VALUES (?, ?, NOW())";
        return executeInsertAndReturnId(sql, prescription.getMedicalRecordId(), prescription.getStatus());
    }

    public boolean update(Prescription prescription) {
        // Prescriptions are immutable - no updates allowed
        return false;
    }

    public boolean softDelete(int id) {
        // Prescriptions are immutable - no deletes allowed
        return false;
    }
}
