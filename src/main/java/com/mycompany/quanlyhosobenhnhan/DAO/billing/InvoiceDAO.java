package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Invoice;
import com.mycompany.quanlyhosobenhnhan.enums.InvoiceStatus;

public class InvoiceDAO extends BaseDAO<Invoice> {

    @Override
    protected Invoice mapResultSet(ResultSet rs) throws SQLException {
        Invoice invoice = new Invoice();
        invoice.setId(rs.getInt("id"));
        invoice.setMedicalRecordId(rs.getInt("medical_record_id"));
        invoice.setTotalAmount(rs.getBigDecimal("total_amount"));
        invoice.setPaidAmount(rs.getBigDecimal("paid_amount"));
        invoice.setStatus(InvoiceStatus.fromValue(rs.getInt("status")));
        invoice.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            invoice.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        return invoice;
    }

    public Long insertAndReturnId(Invoice invoice) {
        String sql = """
            INSERT INTO invoices (medical_record_id, total_amount, paid_amount, status)
            VALUES (?, ?, ?, ?)
        """;
        return executeInsertAndReturnId(
                sql,
                invoice.getMedicalRecordId(),
                invoice.getTotalAmount(),
                invoice.getPaidAmount(),
                invoice.getStatus().getValue());
    }

    public boolean insert(Invoice invoice) {
        String sql = """
            INSERT INTO invoices (medical_record_id, total_amount, paid_amount, status)
            VALUES (?, ?, ?, ?)
        """;
        return executeUpdate(
                sql,
                invoice.getMedicalRecordId(),
                invoice.getTotalAmount(),
                invoice.getPaidAmount(),
                invoice.getStatus().getValue());
    }

    public boolean update(Invoice invoice) {
        String sql = """
            UPDATE invoices
            SET total_amount=?, paid_amount=?, status=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=?
        """;
        return executeUpdate(
                sql,
                invoice.getTotalAmount(),
                invoice.getPaidAmount(),
                invoice.getStatus().getValue(),
                invoice.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate("DELETE FROM invoices WHERE id=?", id);
    }

    public Invoice findById(int id) {
        return executeQuerySingle("SELECT * FROM invoices WHERE id=?", id);
    }

    public Invoice findByMedicalRecordId(int medicalRecordId) {
        return executeQuerySingle("SELECT * FROM invoices WHERE medical_record_id=?", medicalRecordId);
    }

    public List<Invoice> findAll() {
        return executeQuery("SELECT * FROM invoices ORDER BY created_at DESC");
    }

    public List<Invoice> findByStatus(InvoiceStatus status) {
        return executeQuery(
                "SELECT * FROM invoices WHERE status=? ORDER BY created_at DESC",
                status.getValue());
    }

    public boolean updateStatus(int invoiceId, InvoiceStatus status) {
        String sql = """
            UPDATE invoices
            SET status=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=?
        """;
        return executeUpdate(sql, status.getValue(), invoiceId);
    }

    public boolean updatePayment(int invoiceId, BigDecimal paidAmount) {
        String sql = """
            UPDATE invoices
            SET paid_amount=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=?
        """;
        return executeUpdate(sql, paidAmount, invoiceId);
    }
}
