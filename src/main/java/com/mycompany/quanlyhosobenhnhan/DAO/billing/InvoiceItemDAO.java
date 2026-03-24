package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.InvoiceItem;
import com.mycompany.quanlyhosobenhnhan.enums.InvoiceItemStatus;

public class InvoiceItemDAO extends BaseDAO<InvoiceItem> {

    @Override
    protected InvoiceItem mapResultSet(ResultSet rs) throws SQLException {
        InvoiceItem item = new InvoiceItem();
        item.setId(rs.getInt("id"));
        item.setServiceId(rs.getInt("service_id"));
        item.setInvoiceId(rs.getInt("invoice_id"));
        item.setItemType(rs.getInt("item_type"));
        item.setItemName(rs.getString("item_name"));
        item.setPrice(rs.getBigDecimal("price"));
        item.setStatus(rs.getInt("status"));
        item.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            item.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        return item;
    }

    public Long insertAndReturnId(InvoiceItem item) {
        String sql = """
            INSERT INTO invoice_items (service_id, invoice_id, item_type, item_name, price, status)
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        return executeInsertAndReturnId(
                sql,
                item.getServiceId(),
                item.getInvoiceId(),
                item.getItemType(),
                item.getItemName(),
                item.getPrice(),
                item.getStatus());
    }

    public boolean insert(InvoiceItem item) {
        String sql = """
            INSERT INTO invoice_items (service_id, invoice_id, item_type, item_name, price, status)
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        return executeUpdate(
                sql,
                item.getServiceId(),
                item.getInvoiceId(),
                item.getItemType(),
                item.getItemName(),
                item.getPrice(),
                item.getStatus());
    }

    public boolean update(InvoiceItem item) {
        String sql = """
            UPDATE invoice_items
            SET service_id=?, item_type=?, item_name=?, price=?, status=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=?
        """;
        return executeUpdate(
                sql,
                item.getServiceId(),
                item.getItemType(),
                item.getItemName(),
                item.getPrice(),
                item.getStatus(),
                item.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate("DELETE FROM invoice_items WHERE id=?", id);
    }

    public boolean deleteByInvoiceId(int invoiceId) {
        return executeUpdate("DELETE FROM invoice_items WHERE invoice_id=?", invoiceId);
    }

    public InvoiceItem findById(int id) {
        return executeQuerySingle("SELECT * FROM invoice_items WHERE id=?", id);
    }

    public List<InvoiceItem> findAll() {
        return executeQuery("SELECT * FROM invoice_items ORDER BY created_at DESC");
    }

    public List<InvoiceItem> findByInvoiceId(int invoiceId) {
        return executeQuery("SELECT * FROM invoice_items WHERE invoice_id=? ORDER BY id", invoiceId);
    }

    public List<InvoiceItem> findByStatus(int status) {
        return executeQuery("SELECT * FROM invoice_items WHERE status=? ORDER BY created_at DESC", status);
    }

    public boolean updateStatus(int itemId, InvoiceItemStatus status) {
        String sql = """
            UPDATE invoice_items
            SET status=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=?
        """;
        return executeUpdate(sql, status.getValue(), itemId);
    }
}
