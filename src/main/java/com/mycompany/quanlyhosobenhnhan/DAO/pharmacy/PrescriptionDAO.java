package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Prescription;
import com.mycompany.quanlyhosobenhnhan.enums.PrescriptionStatus;

public class PrescriptionDAO extends BaseDAO<Prescription> {

    @Override
    protected Prescription mapResultSet(ResultSet rs) throws SQLException {
        Prescription prescription = new Prescription();
        prescription.setId(rs.getInt("id"));
        prescription.setMedicalRecordId(rs.getInt("medical_record_id"));
        prescription.setStatus(PrescriptionStatus.fromValue(rs.getInt("status")));
        prescription.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("expires_at") != null) {
            prescription.setExpiresAt(rs.getTimestamp("expires_at").toLocalDateTime());
        }
        return prescription;
    }

    public Long insertAndReturnId(Prescription prescription) {
        String sql = """
            INSERT INTO prescriptions (medical_record_id, status, expires_at)
            VALUES (?, ?, ?)
        """;
        return executeInsertAndReturnId(
            sql,
            prescription.getMedicalRecordId(),
            prescription.getStatus().getValue(),
            prescription.getExpiresAt()
        );
    }

    public boolean insert(Prescription prescription) {
        String sql = """
            INSERT INTO prescriptions (medical_record_id, status, expires_at)
            VALUES (?, ?, ?)
        """;
        return executeUpdate(
            sql,
            prescription.getMedicalRecordId(),
            prescription.getStatus().getValue(),
            prescription.getExpiresAt()
        );
    }

    public boolean update(Prescription prescription) {
        String sql = """
            UPDATE prescriptions
            SET status=?, expires_at=?
            WHERE id=?
        """;
        return executeUpdate(
            sql,
            prescription.getStatus().getValue(),
            prescription.getExpiresAt(),
            prescription.getId()
        );
    }

    public boolean deleteById(int id) {
        return executeUpdate(
            "DELETE FROM prescriptions WHERE id=?",
            id
        );
    }

    public Prescription findById(int id) {
        return executeQuerySingle(
            "SELECT * FROM prescriptions WHERE id=?",
            id
        );
    }

    public Prescription findByMedicalRecordId(int medicalRecordId) {
        return executeQuerySingle(
            "SELECT * FROM prescriptions WHERE medical_record_id=?",
            medicalRecordId
        );
    }

    public List<Prescription> findAll() {
        return executeQuery(
            "SELECT * FROM prescriptions ORDER BY created_at DESC"
        );
    }

    public List<Prescription> findByStatus(PrescriptionStatus status) {
        return executeQuery(
            "SELECT * FROM prescriptions WHERE status=? ORDER BY created_at DESC",
            status.getValue()
        );
    }

    public boolean updateStatus(int prescriptionId, PrescriptionStatus status) {
        String sql = """
            UPDATE prescriptions SET status=? WHERE id=?
        """;
        return executeUpdate(sql, status.getValue(), prescriptionId);
    }
}

