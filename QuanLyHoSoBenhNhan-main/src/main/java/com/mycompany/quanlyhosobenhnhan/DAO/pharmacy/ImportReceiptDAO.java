package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceipt;

public class ImportReceiptDAO extends BaseDAO<ImportReceipt> {

    @Override
    protected ImportReceipt mapResultSet(ResultSet rs) throws SQLException {
        ImportReceipt receipt = new ImportReceipt();
        receipt.setId(rs.getInt("id"));
        receipt.setSupplierId(rs.getInt("supplier_id"));
        receipt.setImportDate(rs.getDate("import_date").toLocalDate());
        receipt.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return receipt;
    }

    public Long insertAndReturnId(ImportReceipt receipt) {
        String sql = """
                    INSERT INTO import_receipts (supplier_id, import_date)
                    VALUES (?, ?)
                """;
        return executeInsertAndReturnId(
                sql,
                receipt.getSupplierId(),
                receipt.getImportDate());
    }

    public boolean insert(ImportReceipt receipt) {
        String sql = """
                    INSERT INTO import_receipts (supplier_id, import_date)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                receipt.getSupplierId(),
                receipt.getImportDate());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "DELETE FROM import_receipts WHERE id=?",
                id);
    }

    public ImportReceipt findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM import_receipts WHERE id=?",
                id);
    }

    public List<ImportReceipt> findAll() {
        return executeQuery(
                "SELECT * FROM import_receipts ORDER BY import_date DESC");
    }

    public List<ImportReceipt> findBySupplierId(int supplierId) {
        return executeQuery(
                "SELECT * FROM import_receipts WHERE supplier_id=? ORDER BY import_date DESC",
                supplierId);
    }
}
