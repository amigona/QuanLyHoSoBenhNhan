package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;

public class MedicineBatchDAO extends BaseDAO<MedicineBatch> {

    private static final String TABLE = "medicine_batches";

    @Override
    protected MedicineBatch mapResultSet(ResultSet rs) throws SQLException {
        MedicineBatch mb = new MedicineBatch();
        mb.setId(rs.getInt("id"));
        mb.setMedicineId(rs.getInt("medicine_id"));
        mb.setBatchNumber(rs.getString("batch_number"));
        mb.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
        mb.setQuantity(rs.getInt("quantity"));
        mb.setImportPrice(rs.getBigDecimal("import_price"));
        mb.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return mb;
    }

    public MedicineBatch findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<MedicineBatch> findByMedicineId(int medicineId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE medicine_id = ? ORDER BY expiry_date ASC";
        return executeQuery(sql, medicineId);
    }

    public List<MedicineBatch> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " ORDER BY expiry_date ASC";
        return executeQuery(sql);
    }

    public List<MedicineBatch> findNonExpired() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE expiry_date > CURDATE() ORDER BY expiry_date ASC";
        return executeQuery(sql);
    }

    public int insert(MedicineBatch mb) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (medicine_id, batch_number, expiry_date, quantity, import_price, created_at) " +
                "VALUES (?, ?, ?, ?, ?, NOW())";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                mb.getMedicineId(),
                mb.getBatchNumber(),
                mb.getExpiryDate(),
                mb.getQuantity(),
                mb.getImportPrice()));
    }

    public void updateQuantity(int id, int quantity) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET quantity = ? WHERE id = ?";
        executeUpdate(sql, quantity, id);
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";
        executeUpdate(sql, id);
    }
}
