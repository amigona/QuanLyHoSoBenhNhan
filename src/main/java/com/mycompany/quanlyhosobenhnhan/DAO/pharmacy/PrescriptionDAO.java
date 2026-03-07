package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Prescription;

public class PrescriptionDAO extends BaseDAO<Prescription> {

    private static final String TABLE = "prescriptions";

    @Override
    protected Prescription mapResultSet(ResultSet rs) throws SQLException {
        Prescription prescription = new Prescription();
        prescription.setId(rs.getInt("id"));
        prescription.setMedicalRecordId(rs.getInt("medical_record_id"));
        prescription.setStatus(rs.getString("status"));
        prescription.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return prescription;
    }

    public Prescription findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<Prescription> findByMedicalRecordId(int medicalRecordId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE medical_record_id = ? ORDER BY created_at DESC";
        return executeQuery(sql, medicalRecordId);
    }

    public List<Prescription> findByStatus(String status) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE status = ? ORDER BY created_at DESC";
        return executeQuery(sql, status);
    }

    public List<Prescription> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " ORDER BY created_at DESC";
        return executeQuery(sql);
    }

    public int insert(Prescription prescription) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (medical_record_id, status, created_at) " +
                "VALUES (?, ?, NOW())";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                prescription.getMedicalRecordId(),
                prescription.getStatus()));
    }

    public void updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET status = ? WHERE id = ?";
        executeUpdate(sql, status, id);
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";
        executeUpdate(sql, id);
    }
}