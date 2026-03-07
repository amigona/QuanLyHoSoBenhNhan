package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Invoice;
import com.mycompany.quanlyhosobenhnhan.enums.InvoiceStatus;

public class InvoiceDAO extends BaseDAO<Invoice> {

    private static final String TABLE = "invoices";

    @Override
    protected Invoice mapResultSet(ResultSet rs) throws SQLException {
        Invoice invoice = new Invoice();
        invoice.setId(rs.getInt("id"));
        invoice.setRecordId(rs.getInt("record_id"));
        invoice.setServiceTotal(rs.getBigDecimal("service_total"));
        invoice.setMedicineTotal(rs.getBigDecimal("medicine_total"));
        invoice.setTotalAmount(rs.getBigDecimal("total_amount"));
        invoice.setPaymentStatus(InvoiceStatus.valueOf(rs.getString("payment_status")));
        invoice.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            invoice.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        invoice.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            invoice.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return invoice;
    }

    public Invoice findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public List<Invoice> findByMedicalRecordId(int recordId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE record_id = ? AND is_deleted = false ORDER BY created_at DESC";
        return executeQuery(sql, recordId);
    }

    public List<Invoice> findByPaymentStatus(String paymentStatus) throws SQLException {
        String sql = "SELECT * FROM " + TABLE
                + " WHERE payment_status = ? AND is_deleted = false ORDER BY created_at DESC";
        return executeQuery(sql, paymentStatus);
    }

    public List<Invoice> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY created_at DESC";
        return executeQuery(sql);
    }

    public int insert(Invoice invoice) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (record_id, service_total, medicine_total, total_amount, payment_status, created_at, is_deleted) " +
                "VALUES (?, ?, ?, ?, ?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                invoice.getRecordId(),
                invoice.getServiceTotal(),
                invoice.getMedicineTotal(),
                invoice.getTotalAmount(),
                invoice.getPaymentStatus().name()));
    }

    public void update(Invoice invoice) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET record_id = ?, service_total = ?, medicine_total = ?, total_amount = ?, payment_status = ?, updated_at = NOW() WHERE id = ?";
        executeUpdate(sql,
                invoice.getRecordId(),
                invoice.getServiceTotal(),
                invoice.getMedicineTotal(),
                invoice.getTotalAmount(),
                invoice.getPaymentStatus().name(),
                invoice.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}