package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Invoice;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class InvoiceDAO extends BaseDAO<Invoice> {

    @Override
    protected Invoice mapResultSet(ResultSet rs) throws SQLException {
        Invoice invoice = new Invoice();
        invoice.setId(rs.getInt("id"));
        invoice.setRecordId(rs.getInt("medical_record_id"));
        invoice.setTotalAmount(rs.getBigDecimal("total_amount"));
        invoice.setPaidAmount(rs.getBigDecimal("paid_amount"));
        invoice.setStatus(rs.getString("status"));
        invoice.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        invoice.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        invoice.setIsDeleted(rs.getBoolean("is_deleted"));
        invoice.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return invoice;
    }

    public List<Invoice> findAll() {
        String sql = "SELECT * FROM invoices WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Invoice findById(int id) {
        String sql = "SELECT * FROM invoices WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public List<Invoice> findByMedicalRecordId(int medicalRecordId) {
        String sql = "SELECT * FROM invoices WHERE medical_record_id = ? AND is_deleted = false";
        return executeQuery(sql, medicalRecordId);
    }

    public List<Invoice> findByStatus(String status) {
        String sql = "SELECT * FROM invoices WHERE status = ? AND is_deleted = false";
        return executeQuery(sql, status);
    }

    public Long insert(Invoice invoice) {
        String sql = "INSERT INTO invoices (medical_record_id, total_amount, paid_amount, status, created_at, is_deleted) "
                +
                "VALUES (?, ?, ?, ?, NOW(), false)";
        return executeInsertAndReturnId(sql, invoice.getMedicalRecordId(), invoice.getTotalAmount(),
                invoice.getPaidAmount(), invoice.getStatus());
    }

    public boolean update(Invoice invoice) {
        String sql = "UPDATE invoices SET medical_record_id = ?, total_amount = ?, paid_amount = ?, " +
                "status = ?, updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, invoice.getMedicalRecordId(), invoice.getTotalAmount(),
                invoice.getPaidAmount(), invoice.getStatus(), invoice.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE invoices SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
