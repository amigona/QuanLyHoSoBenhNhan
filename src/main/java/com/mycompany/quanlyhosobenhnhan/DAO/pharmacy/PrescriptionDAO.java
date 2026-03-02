package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Prescription;
import com.mycompany.quanlyhosobenhnhan.enums.PrescriptionStatus;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PrescriptionDAO extends BaseDAO<Prescription> {

    @Override
    protected Prescription mapResultSet(ResultSet rs) throws SQLException {
        Prescription prescription = new Prescription();
        prescription.setId(rs.getInt("id"));
        prescription.setRecordId(rs.getInt("record_id"));
        String st = rs.getString("status");
        if (st != null) {
            prescription.setStatus(PrescriptionStatus.valueOf(st));
        }
        prescription.setNote(rs.getString("note"));
        return prescription;
    }

    public boolean insert(Prescription prescription) {
        String sql = """
                    INSERT INTO prescriptions (record_id, status, note)
                    VALUES (?, ?, ?)
                """;
        return executeUpdate(
                sql,
                prescription.getRecordId(),
                prescription.getStatus() != null ? prescription.getStatus().name() : null,
                prescription.getNote());
    }

    public boolean update(Prescription prescription) {
        String sql = """
                    UPDATE prescriptions
                    SET record_id=?, status=?, note=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                prescription.getRecordId(),
                prescription.getStatus() != null ? prescription.getStatus().name() : null,
                prescription.getNote(),
                prescription.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE prescriptions SET is_deleted=1 WHERE id=?",
                id);
    }

    public Prescription findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM prescriptions WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Prescription> findAll() {
        return executeQuery(
                "SELECT * FROM prescriptions WHERE is_deleted=0");
    }
}