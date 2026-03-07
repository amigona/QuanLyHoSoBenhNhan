package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceipt;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ImportReceiptDAO extends BaseDAO<ImportReceipt> {

    @Override
    protected ImportReceipt mapResultSet(ResultSet rs) throws SQLException {
        ImportReceipt receipt = new ImportReceipt();
        receipt.setId(rs.getInt("id"));
        receipt.setSupplierId(rs.getInt("supplier_id"));
        receipt.setImportDate(rs.getDate("import_date") != null ? rs.getDate("import_date").toLocalDate() : null);
        receipt.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        return receipt;
    }

    public List<ImportReceipt> findAll() {
        String sql = "SELECT * FROM import_receipts";
        return executeQuery(sql);
    }

    public ImportReceipt findById(int id) {
        String sql = "SELECT * FROM import_receipts WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<ImportReceipt> findBySupplierId(int supplierId) {
        String sql = "SELECT * FROM import_receipts WHERE supplier_id = ?";
        return executeQuery(sql, supplierId);
    }

    public Long insert(ImportReceipt receipt) {
        String sql = "INSERT INTO import_receipts (supplier_id, import_date, created_at) " +
                "VALUES (?, ?, NOW())";
        return executeInsertAndReturnId(sql, receipt.getSupplierId(), receipt.getImportDate());
    }

    public boolean update(ImportReceipt receipt) {
        // Import receipts are immutable - no updates allowed
        return false;
    }

    public boolean softDelete(int id) {
        // Import receipts are immutable - no deletes allowed
        return false;
    }
}
