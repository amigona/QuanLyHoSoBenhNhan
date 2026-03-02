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
        item.setInvoiceId(rs.getInt("invoice_id"));
        item.setMedicineId(rs.getInt("medicine_id"));
        item.setQuantity(rs.getInt("quantity"));
        item.setPrice(rs.getBigDecimal("price"));
        return item;
    }

    public boolean insert(InvoiceItem item) {
        String sql = "INSERT INTO invoice_items (invoice_id, medicine_id, quantity, price) VALUES (?, ?, ?, ?)";
        return executeUpdate(sql, item.getInvoiceId(), item.getMedicineId(), item.getQuantity(), item.getPrice());
    }

    public boolean update(InvoiceItem item) {
        String sql = "UPDATE invoice_items SET quantity=?, price=? WHERE invoice_id=? AND medicine_id=?";
        return executeUpdate(sql, item.getQuantity(), item.getPrice(), item.getInvoiceId(), item.getMedicineId());
    }

    public boolean delete(InvoiceItem item) {
        return executeUpdate("DELETE FROM invoice_items WHERE invoice_id=? AND medicine_id=?", item.getInvoiceId(),
                item.getMedicineId());
    }

    public List<InvoiceItem> findByInvoice(int invoiceId) {
        return executeQuery("SELECT * FROM invoice_items WHERE invoice_id=?", invoiceId);
    }

    public List<InvoiceItem> findAll() {
        return executeQuery("SELECT * FROM invoice_items");
    }
}
