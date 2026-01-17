package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Prescription;

public class PrescriptionDAO extends BaseDAO<Prescription> {

    @Override
    protected Prescription mapResultSet(ResultSet rs) throws SQLException {
        Prescription prescription = new Prescription();
        prescription.setId(rs.getInt("id"));
        prescription.setRecordId(rs.getInt("record_id"));
        prescription.setNote(rs.getString("note"));
        return prescription;
    }

    public boolean insert(Prescription prescription) {
        String sql = """
                    INSERT INTO prescriptions (record_id, note)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                prescription.getRecordId(),
                prescription.getNote());
    }

    public boolean update(Prescription prescription) {
        String sql = """
                    UPDATE prescriptions
                    SET record_id=?, note=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                prescription.getRecordId(),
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