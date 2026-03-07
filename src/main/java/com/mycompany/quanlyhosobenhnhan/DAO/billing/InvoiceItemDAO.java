package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.InvoiceItem;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class InvoiceItemDAO extends BaseDAO<InvoiceItem> {

    @Override
    protected InvoiceItem mapResultSet(ResultSet rs) throws SQLException {
        InvoiceItem item = new InvoiceItem();
        item.setId(rs.getInt("id"));
        item.setInvoiceId(rs.getInt("invoice_id"));
        item.setServiceId(rs.getInt("service_id"));
        item.setQuantity(rs.getInt("quantity"));
        item.setPrice(rs.getBigDecimal("price"));
        item.setSubtotal(rs.getBigDecimal("subtotal"));
        return item;
    }

    public List<InvoiceItem> findAll() {
        String sql = "SELECT * FROM invoice_items";
        return executeQuery(sql);
    }

    public InvoiceItem findById(int id) {
        String sql = "SELECT * FROM invoice_items WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<InvoiceItem> findByInvoiceId(int invoiceId) {
        String sql = "SELECT * FROM invoice_items WHERE invoice_id = ?";
        return executeQuery(sql, invoiceId);
    }

    public List<InvoiceItem> findByServiceId(int serviceId) {
        String sql = "SELECT * FROM invoice_items WHERE service_id = ?";
        return executeQuery(sql, serviceId);
    }

    public Long insert(InvoiceItem item) {
        String sql = "INSERT INTO invoice_items (invoice_id, service_id, quantity, price, subtotal) " +
                "VALUES (?, ?, ?, ?, ?)";
        return executeInsertAndReturnId(sql, item.getInvoiceId(), item.getServiceId(),
                item.getQuantity(), item.getPrice(), item.getSubtotal());
    }

    public boolean update(InvoiceItem item) {
        String sql = "UPDATE invoice_items SET invoice_id = ?, service_id = ?, quantity = ?, " +
                "price = ?, subtotal = ? WHERE id = ?";
        return executeUpdate(sql, item.getInvoiceId(), item.getServiceId(),
                item.getQuantity(), item.getPrice(), item.getSubtotal(), item.getId());
    }

    public boolean softDelete(int id) {
        // Invoice items table has no soft delete columns, so we do hard delete
        String sql = "DELETE FROM invoice_items WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
