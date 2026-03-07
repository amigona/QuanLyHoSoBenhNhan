package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class MedicineBatchDAO extends BaseDAO<MedicineBatch> {

    @Override
    protected MedicineBatch mapResultSet(ResultSet rs) throws SQLException {
        MedicineBatch batch = new MedicineBatch();
        batch.setId(rs.getInt("id"));
        batch.setMedicineId(rs.getInt("medicine_id"));
        batch.setBatchNumber(rs.getString("batch_number"));
        batch.setExpiryDate(rs.getDate("expiry_date") != null ? rs.getDate("expiry_date").toLocalDate() : null);
        batch.setQuantity(rs.getInt("quantity"));
        batch.setImportPrice(rs.getBigDecimal("import_price"));
        batch.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        return batch;
    }

    public List<MedicineBatch> findAll() {
        String sql = "SELECT * FROM medicine_batches";
        return executeQuery(sql);
    }

    public MedicineBatch findById(int id) {
        String sql = "SELECT * FROM medicine_batches WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<MedicineBatch> findByMedicineId(int medicineId) {
        String sql = "SELECT * FROM medicine_batches WHERE medicine_id = ?";
        return executeQuery(sql, medicineId);
    }

    public MedicineBatch findByBatchNumber(String batchNumber) {
        String sql = "SELECT * FROM medicine_batches WHERE batch_number = ?";
        return executeQuerySingle(sql, batchNumber);
    }

    public Long insert(MedicineBatch batch) {
        String sql = "INSERT INTO medicine_batches (medicine_id, batch_number, expiry_date, quantity, import_price, created_at) "
                +
                "VALUES (?, ?, ?, ?, ?, NOW())";
        return executeInsertAndReturnId(sql, batch.getMedicineId(), batch.getBatchNumber(),
                batch.getExpiryDate(), batch.getQuantity(), batch.getImportPrice());
    }

    public boolean update(MedicineBatch batch) {
        String sql = "UPDATE medicine_batches SET medicine_id = ?, batch_number = ?, expiry_date = ?, " +
                "quantity = ?, import_price = ? WHERE id = ?";
        return executeUpdate(sql, batch.getMedicineId(), batch.getBatchNumber(),
                batch.getExpiryDate(), batch.getQuantity(), batch.getImportPrice(), batch.getId());
    }

    public boolean softDelete(int id) {
        // Medicine batches table has no soft delete columns, so we do hard delete
        String sql = "DELETE FROM medicine_batches WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
