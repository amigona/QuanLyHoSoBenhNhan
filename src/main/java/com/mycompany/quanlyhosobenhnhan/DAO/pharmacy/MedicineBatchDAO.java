package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineBatchDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;

public class MedicineBatchDAO extends BaseDAO<MedicineBatch> {

    private MedicineBatchDTO mapToDTO(ResultSet rs) throws SQLException {
        MedicineBatchDTO dto = new MedicineBatchDTO();
        dto.setId(rs.getInt("id"));
        dto.setMedicineId(rs.getInt("medicine_id"));
        dto.setBatchNumber(rs.getString("batch_number"));
        dto.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
        dto.setQuantity(rs.getInt("quantity"));
        dto.setReservedQuantity(rs.getInt("reserved_quantity"));
        dto.setAvailableQuantity(rs.getInt("quantity") - rs.getInt("reserved_quantity"));
        dto.setImportPrice(rs.getBigDecimal("import_price"));
        return dto;
    }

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
        batch.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return batch;
    }

    public Long insertAndReturnId(MedicineBatch batch) {
        String sql = """
                    INSERT INTO medicine_batches (medicine_id, batch_number, expiry_date, quantity, reserved_quantity, import_price)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeInsertAndReturnId(
                sql,
                batch.getMedicineId(),
                batch.getBatchNumber(),
                batch.getExpiryDate(),
                batch.getQuantity(),
                batch.getReservedQuantity(),
                batch.getImportPrice());
    }

    public boolean insert(MedicineBatch batch) {
        String sql = """
                    INSERT INTO medicine_batches (medicine_id, batch_number, expiry_date, quantity, reserved_quantity, import_price)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                batch.getMedicineId(),
                batch.getBatchNumber(),
                batch.getExpiryDate(),
                batch.getQuantity(),
                batch.getReservedQuantity(),
                batch.getImportPrice());
    }

    public boolean update(MedicineBatch batch) {
        String sql = """
                    UPDATE medicine_batches
                    SET quantity=?, reserved_quantity=?
                    WHERE id=?
                """;
        return executeUpdate(
                sql,
                batch.getQuantity(),
                batch.getReservedQuantity(),
                batch.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "DELETE FROM medicine_batches WHERE id=?",
                id);
    }

    public MedicineBatch findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM medicine_batches WHERE id=?",
                id);
    }

    public MedicineBatch findByMedicineIdAndBatchNumber(int medicineId, String batchNumber) {
        return executeQuerySingle(
                "SELECT * FROM medicine_batches WHERE medicine_id=? AND batch_number=?",
                medicineId, batchNumber);
    }

    public List<MedicineBatch> findAll() {
        return executeQuery(
                "SELECT * FROM medicine_batches ORDER BY expiry_date");
    }

    public List<MedicineBatch> findByMedicineId(int medicineId) {
        return executeQuery(
                "SELECT * FROM medicine_batches WHERE medicine_id=? ORDER BY id DESC",
                medicineId);
    }

    public List<MedicineBatchDTO> findDTOByMedicineIdOrderByIdDesc(int medicineId) {
        return executeQuery(
                "SELECT * FROM medicine_batches WHERE medicine_id=? ORDER BY id DESC",
                this::mapToDTO,
                medicineId);
    }

    public List<MedicineBatch> findAvailableByMedicineId(int medicineId) {
        return executeQuery(
                "SELECT * FROM medicine_batches WHERE medicine_id=? AND quantity > reserved_quantity AND expiry_date > CURDATE() ORDER BY expiry_date",
                medicineId);
    }

    public boolean updateQuantity(int batchId, int quantity) {
        String sql = """
                    UPDATE medicine_batches SET quantity=? WHERE id=?
                """;
        return executeUpdate(sql, quantity, batchId);
    }

    public boolean updateReservedQuantity(int batchId, int reservedQuantity) {
        String sql = """
                    UPDATE medicine_batches SET reserved_quantity=? WHERE id=?
                """;
        return executeUpdate(sql, reservedQuantity, batchId);
    }
}
