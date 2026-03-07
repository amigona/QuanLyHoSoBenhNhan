package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceiptDetail;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class ImportReceiptDetailDAO extends BaseDAO<ImportReceiptDetail> {

    @Override
    protected ImportReceiptDetail mapResultSet(ResultSet rs) throws SQLException {
        ImportReceiptDetail detail = new ImportReceiptDetail();
        detail.setId(rs.getInt("id"));
        detail.setImportReceiptId(rs.getInt("import_receipt_id"));
        detail.setMedicineId(rs.getInt("medicine_id"));
        detail.setBatchNumber(rs.getString("batch_number"));
        detail.setExpiryDate(rs.getDate("expiry_date") != null ? rs.getDate("expiry_date").toLocalDate() : null);
        detail.setQuantity(rs.getInt("quantity"));
        detail.setImportPrice(rs.getBigDecimal("import_price"));
        return detail;
    }

    public List<ImportReceiptDetail> findAll() {
        String sql = "SELECT * FROM import_receipt_details";
        return executeQuery(sql);
    }

    public ImportReceiptDetail findById(int id) {
        String sql = "SELECT * FROM import_receipt_details WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<ImportReceiptDetail> findByImportReceiptId(int importReceiptId) {
        String sql = "SELECT * FROM import_receipt_details WHERE import_receipt_id = ?";
        return executeQuery(sql, importReceiptId);
    }

    public List<ImportReceiptDetail> findByMedicineId(int medicineId) {
        String sql = "SELECT * FROM import_receipt_details WHERE medicine_id = ?";
        return executeQuery(sql, medicineId);
    }

    public Long insert(ImportReceiptDetail detail) {
        String sql = "INSERT INTO import_receipt_details (import_receipt_id, medicine_id, batch_number, expiry_date, quantity, import_price) "
                +
                "VALUES (?, ?, ?, ?, ?, ?)";
        return executeInsertAndReturnId(sql, detail.getImportReceiptId(), detail.getMedicineId(),
                detail.getBatchNumber(), detail.getExpiryDate(), detail.getQuantity(), detail.getImportPrice());
    }

    public boolean update(ImportReceiptDetail detail) {
        String sql = "UPDATE import_receipt_details SET import_receipt_id = ?, medicine_id = ?, batch_number = ?, " +
                "expiry_date = ?, quantity = ?, import_price = ? WHERE id = ?";
        return executeUpdate(sql, detail.getImportReceiptId(), detail.getMedicineId(),
                detail.getBatchNumber(), detail.getExpiryDate(), detail.getQuantity(), detail.getImportPrice(),
                detail.getId());
    }

    public boolean softDelete(int id) {
        // Import receipt details table has no soft delete columns, so we do hard delete
        String sql = "DELETE FROM import_receipt_details WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
