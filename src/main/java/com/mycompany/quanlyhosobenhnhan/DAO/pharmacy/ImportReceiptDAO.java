package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceipt;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ImportReceiptDAO extends BaseDAO<ImportReceipt> {

    private static final String TABLE = "import_receipts";

    @Override
    protected ImportReceipt mapResultSet(ResultSet rs) throws SQLException {
        ImportReceipt receipt = new ImportReceipt();
        receipt.setId(rs.getInt("id"));
        receipt.setSupplierId(rs.getInt("supplier_id"));
        receipt.setImportDate(rs.getDate("import_date").toLocalDate());
        receipt.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return receipt;
    }

    public ImportReceipt findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<ImportReceipt> findBySupplierId(int supplierId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE supplier_id = ? ORDER BY import_date DESC";
        return executeQuery(sql, supplierId);
    }

    public List<ImportReceipt> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " ORDER BY import_date DESC";
        return executeQuery(sql);
    }

    public List<ImportReceipt> findByDateRange(String startDate, String endDate) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE import_date BETWEEN ? AND ? ORDER BY import_date DESC";
        return executeQuery(sql, startDate, endDate);
    }

    public int insert(ImportReceipt receipt) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (supplier_id, import_date, created_at) " +
                "VALUES (?, ?, NOW())";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                receipt.getSupplierId(),
                receipt.getImportDate()));
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";
        executeUpdate(sql, id);
    }
}
