package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceiptDetail;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ImportReceiptDetailDAO extends BaseDAO<ImportReceiptDetail> {

    private static final String TABLE = "import_receipt_details";

    @Override
    protected ImportReceiptDetail mapResultSet(ResultSet rs) throws SQLException {
        ImportReceiptDetail detail = new ImportReceiptDetail();
        detail.setId(rs.getInt("id"));
        detail.setImportReceiptId(rs.getInt("import_receipt_id"));
        detail.setMedicineId(rs.getInt("medicine_id"));
        detail.setBatchNumber(rs.getString("batch_number"));
        detail.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
        detail.setQuantity(rs.getInt("quantity"));
        detail.setImportPrice(rs.getBigDecimal("import_price"));
        return detail;
    }

    public ImportReceiptDetail findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<ImportReceiptDetail> findByImportReceiptId(int importReceiptId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE import_receipt_id = ? ORDER BY id";
        return executeQuery(sql, importReceiptId);
    }

    public List<ImportReceiptDetail> findByMedicineId(int medicineId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE medicine_id = ? ORDER BY id";
        return executeQuery(sql, medicineId);
    }

    public List<ImportReceiptDetail> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " ORDER BY id";
        return executeQuery(sql);
    }

    public int insert(ImportReceiptDetail detail) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (import_receipt_id, medicine_id, batch_number, expiry_date, quantity, import_price) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                detail.getImportReceiptId(),
                detail.getMedicineId(),
                detail.getBatchNumber(),
                detail.getExpiryDate(),
                detail.getQuantity(),
                detail.getImportPrice()));
    }

    public void update(ImportReceiptDetail detail) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET medicine_id = ?, batch_number = ?, expiry_date = ?, quantity = ?, import_price = ? " +
                "WHERE id = ?";
        executeUpdate(sql,
                detail.getMedicineId(),
                detail.getBatchNumber(),
                detail.getExpiryDate(),
                detail.getQuantity(),
                detail.getImportPrice(),
                detail.getId());
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";
        executeUpdate(sql, id);
    }
}
