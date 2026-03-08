package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.BillingRecords;
import com.mycompany.quanlyhosobenhnhan.enums.BillingRecordStatus;

public class BillingRecordsDAO extends BaseDAO<BillingRecords> {

    @Override
    protected BillingRecords mapResultSet(ResultSet rs) throws SQLException {
        BillingRecords billingRecord = new BillingRecords();
        billingRecord.setId(rs.getInt("id"));
        billingRecord.setMedicalRecordId(rs.getInt("medical_record_id"));
        billingRecord.setTotalAmount(rs.getBigDecimal("total_amount"));
        billingRecord.setPaidAmount(rs.getBigDecimal("paid_amount"));
        billingRecord.setStatus(BillingRecordStatus.fromValue(rs.getInt("status")));
        billingRecord.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            billingRecord.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        return billingRecord;
    }

    public Long insertAndReturnId(BillingRecords billingRecord) {
        String sql = """
            INSERT INTO billing_records (medical_record_id, total_amount, paid_amount, status)
            VALUES (?, ?, ?, ?)
        """;
        return executeInsertAndReturnId(
            sql,
            billingRecord.getMedicalRecordId(),
            billingRecord.getTotalAmount(),
            billingRecord.getPaidAmount(),
            billingRecord.getStatus().getValue()
        );
    }

    public boolean insert(BillingRecords billingRecord) {
        String sql = """
            INSERT INTO billing_records (medical_record_id, total_amount, paid_amount, status)
            VALUES (?, ?, ?, ?)
        """;
        return executeUpdate(
            sql,
            billingRecord.getMedicalRecordId(),
            billingRecord.getTotalAmount(),
            billingRecord.getPaidAmount(),
            billingRecord.getStatus().getValue()
        );
    }

    public boolean update(BillingRecords billingRecord) {
        String sql = """
            UPDATE billing_records
            SET total_amount=?, paid_amount=?, status=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=?
        """;
        return executeUpdate(
            sql,
            billingRecord.getTotalAmount(),
            billingRecord.getPaidAmount(),
            billingRecord.getStatus().getValue(),
            billingRecord.getId()
        );
    }

    public boolean deleteById(int id) {
        return executeUpdate(
            "DELETE FROM billing_records WHERE id=?",
            id
        );
    }

    public BillingRecords findById(int id) {
        return executeQuerySingle(
            "SELECT * FROM billing_records WHERE id=?",
            id
        );
    }

    public BillingRecords findByMedicalRecordId(int medicalRecordId) {
        return executeQuerySingle(
            "SELECT * FROM billing_records WHERE medical_record_id=?",
            medicalRecordId
        );
    }

    public List<BillingRecords> findAll() {
        return executeQuery(
            "SELECT * FROM billing_records ORDER BY created_at DESC"
        );
    }

    public List<BillingRecords> findByStatus(BillingRecordStatus status) {
        return executeQuery(
            "SELECT * FROM billing_records WHERE status=? ORDER BY created_at DESC",
            status.getValue()
        );
    }

    public boolean updateStatus(int billingRecordId, BillingRecordStatus status) {
        String sql = """
            UPDATE billing_records
            SET status=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=?
        """;
        return executeUpdate(sql, status.getValue(), billingRecordId);
    }

    public boolean updatePayment(int billingRecordId, BigDecimal paidAmount) {
        String sql = """
            UPDATE billing_records
            SET paid_amount=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=?
        """;
        return executeUpdate(sql, paidAmount, billingRecordId);
    }
}

