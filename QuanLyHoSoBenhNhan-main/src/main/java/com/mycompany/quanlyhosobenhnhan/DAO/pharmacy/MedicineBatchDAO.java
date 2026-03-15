package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicineBatchDAO extends BaseDAO<MedicineBatch> {

    @Override
    protected MedicineBatch mapResultSet(ResultSet rs) throws SQLException {

        MedicineBatch batch = new MedicineBatch();

        batch.setId(rs.getInt("id"));
        batch.setMedicineId(rs.getInt("medicine_id"));
        batch.setBatchNumber(rs.getString("batch_number"));
        batch.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
        batch.setQuantity(rs.getInt("quantity"));
        batch.setReservedQuantity(rs.getInt("reserved_quantity"));
        batch.setImportPrice(rs.getBigDecimal("import_price"));

        if (rs.getTimestamp("created_at") != null) {
            batch.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        }

        return batch;
    }

    // ======================================================
    // FIND
    // ======================================================

    public MedicineBatch findById(int id) {

        String sql = """
                SELECT *
                FROM medicine_batches
                WHERE id = ?
                """;

        return executeQuerySingle(sql, id);
    }

    public List<MedicineBatch> findAll() {

        String sql = """
                SELECT *
                FROM medicine_batches
                ORDER BY expiry_date ASC
                """;

        return executeQuery(sql);
    }

    public List<MedicineBatch> findByMedicineId(int medicineId) {

        String sql = """
                SELECT *
                FROM medicine_batches
                WHERE medicine_id = ?
                ORDER BY expiry_date ASC
                """;

        return executeQuery(sql, medicineId);
    }

    public List<MedicineBatch> searchBatch(
        Integer medicineId,
        String batchNumber,
        String status
    ){

        StringBuilder sql = new StringBuilder(
                "SELECT * FROM medicine_batches WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        if(medicineId != null){
            sql.append(" AND medicine_id = ?");
            params.add(medicineId);
        }

        if(batchNumber != null && !batchNumber.isEmpty()){
            sql.append(" AND batch_number LIKE ?");
            params.add("%"+batchNumber+"%");
        }

        if(status != null){

            if(status.equals("Available")){
                sql.append("""
                    AND (quantity - reserved_quantity) > 0
                    AND expiry_date > CAST(GETDATE() AS DATE)
                """);
            }

            if(status.equals("Expired")){
                sql.append("""
                    AND expiry_date <= CAST(GETDATE() AS DATE)
                """);
            }

        }

        sql.append(" ORDER BY expiry_date ASC");

        return executeQuery(sql.toString(),params.toArray());
    }

    // FEFO - batch còn thuốc và chưa hết hạn
    public List<MedicineBatch> findAvailableByMedicineId(int medicineId) {

        String sql = """
                SELECT *
                FROM medicine_batches
                WHERE medicine_id = ?
                AND (quantity - reserved_quantity) > 0
                AND expiry_date > CAST(GETDATE() AS DATE)
                ORDER BY expiry_date ASC
                """;

        return executeQuery(sql, medicineId);
    }

    public MedicineBatch findByBatchNumber(int medicineId, String batchNumber) {

        String sql = """
                SELECT *
                FROM medicine_batches
                WHERE medicine_id = ? AND batch_number = ?
                """;

        return executeQuerySingle(sql, medicineId, batchNumber);
    }

    // ======================================================
    // INSERT
    // ======================================================

    // dùng khi CONFIRM phiếu nhập
    public int insertAndReturnId(MedicineBatch batch) {

        String sql = """
                INSERT INTO medicine_batches
                (medicine_id, batch_number, expiry_date, quantity, reserved_quantity, import_price)
                VALUES (?, ?, ?, ?, 0, ?)
                """;

        Long id = executeInsertAndReturnId(
                sql,
                batch.getMedicineId(),
                batch.getBatchNumber(),
                batch.getExpiryDate(),
                batch.getQuantity(),
                batch.getImportPrice()
        );

        return id == null ? 0 : id.intValue();
    }

    public boolean insert(MedicineBatch batch) {

        String sql = """
                INSERT INTO medicine_batches
                (medicine_id, batch_number, expiry_date, quantity, reserved_quantity, import_price)
                VALUES (?, ?, ?, ?, 0, ?)
                """;

        return executeUpdate(
                sql,
                batch.getMedicineId(),
                batch.getBatchNumber(),
                batch.getExpiryDate(),
                batch.getQuantity(),
                batch.getImportPrice()
        );
    }

    // ======================================================
    // UPDATE
    // ======================================================

    public boolean updateQuantity(int batchId, int quantity) {

        String sql = """
                UPDATE medicine_batches
                SET quantity = ?
                WHERE id = ?
                """;

        return executeUpdate(sql, quantity, batchId);
    }

    public boolean updateReservedQuantity(int batchId, int reservedQuantity) {

        String sql = """
                UPDATE medicine_batches
                SET reserved_quantity = ?
                WHERE id = ?
                """;

        return executeUpdate(sql, reservedQuantity, batchId);
    }

    // ======================================================
    // BATCH WORKFLOW
    // ======================================================

    // giữ thuốc cho toa
    public boolean reserveMedicine(int batchId, int quantity) {

        String sql = """
                UPDATE medicine_batches
                SET reserved_quantity = reserved_quantity + ?
                WHERE id = ?
                AND (quantity - reserved_quantity) >= ?
                """;

        return executeUpdate(sql, quantity, batchId, quantity);
    }

    // trả thuốc về kho (toa hủy / hết hạn)
    public boolean releaseMedicine(int batchId, int quantity) {

        String sql = """
                UPDATE medicine_batches
                SET reserved_quantity = reserved_quantity - ?
                WHERE id = ?
                AND reserved_quantity >= ?
                """;

        return executeUpdate(sql, quantity, batchId, quantity);
    }

    // phát thuốc cho bệnh nhân
    public boolean dispenseMedicine(int batchId, int quantity) {

        String sql = """
                UPDATE medicine_batches
                SET quantity = quantity - ?,
                    reserved_quantity = reserved_quantity - ?
                WHERE id = ?
                AND reserved_quantity >= ?
                """;

        return executeUpdate(sql, quantity, quantity, batchId, quantity);
    }

    // ======================================================
    // DELETE
    // ======================================================

    public boolean deleteById(int id) {

        String sql = """
                DELETE FROM medicine_batches
                WHERE id = ?
                """;

        return executeUpdate(sql, id);
    }

}