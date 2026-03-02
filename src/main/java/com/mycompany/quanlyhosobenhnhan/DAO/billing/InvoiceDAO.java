package com.mycompany.quanlyhosobenhnhan.DAO.billing;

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
        invoice.setRecordId(rs.getInt("record_id"));
        invoice.setServiceTotal(rs.getBigDecimal("service_total"));
        invoice.setMedicineTotal(rs.getBigDecimal("medicine_total"));
        invoice.setTotalAmount(rs.getBigDecimal("total_amount"));
        invoice.setPaymentStatus(InvoiceStatus.valueOf(rs.getString("payment_status")));
        return invoice;
    }

    public boolean insert(Invoice invoice) {
        String sql = """
                    INSERT INTO invoices (record_id, service_total, medicine_total, total_amount, payment_status)
                    VALUES (?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                invoice.getRecordId(),
                invoice.getServiceTotal(),
                invoice.getMedicineTotal(),
                invoice.getTotalAmount(),
                invoice.getPaymentStatus().name());
    }

    public boolean update(Invoice invoice) {
        String sql = """
                    UPDATE invoices
                    SET record_id=?, service_total=?, medicine_total=?, total_amount=?, payment_status=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                invoice.getRecordId(),
                invoice.getServiceTotal(),
                invoice.getMedicineTotal(),
                invoice.getTotalAmount(),
                invoice.getPaymentStatus().name(),
                invoice.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE invoices SET is_deleted=1 WHERE id=?",
                id);
    }

    public Invoice findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM invoices WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Invoice> findAll() {
        return executeQuery(
                "SELECT * FROM invoices WHERE is_deleted=0");
    }
}