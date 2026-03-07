package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.InvoiceItem;

public class InvoiceItemDAO extends BaseDAO<InvoiceItem> {

    private static final String TABLE = "invoice_items";

    @Override
    protected InvoiceItem mapResultSet(ResultSet rs) throws SQLException {
        InvoiceItem item = new InvoiceItem();
        item.setInvoiceId(rs.getInt("invoice_id"));
        item.setMedicineId(rs.getInt("medicine_id"));
        item.setQuantity(rs.getInt("quantity"));
        item.setPrice(rs.getBigDecimal("price"));
        return item;
    }

    public InvoiceItem findByInvoiceAndMedicine(int invoiceId, int medicineId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE invoice_id = ? AND medicine_id = ?";
        return executeQuerySingle(sql, invoiceId, medicineId);
    }

    public List<InvoiceItem> findByInvoiceId(int invoiceId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE invoice_id = ?";
        return executeQuery(sql, invoiceId);
    }

    public List<InvoiceItem> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;
        return executeQuery(sql);
    }

    public void insert(InvoiceItem item) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (invoice_id, medicine_id, quantity, price) VALUES (?, ?, ?, ?)";
        executeUpdate(sql, item.getInvoiceId(), item.getMedicineId(), item.getQuantity(), item.getPrice());
    }

    public void update(InvoiceItem item) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET quantity = ?, price = ? WHERE invoice_id = ? AND medicine_id = ?";
        executeUpdate(sql, item.getQuantity(), item.getPrice(), item.getInvoiceId(), item.getMedicineId());
    }

    public void delete(int invoiceId, int medicineId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE invoice_id = ? AND medicine_id = ?";
        executeUpdate(sql, invoiceId, medicineId);
    }
}
