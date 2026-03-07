package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;

public class MedicineDAO extends BaseDAO<Medicine> {

    private static final String TABLE = "medicines";

    @Override
    protected Medicine mapResultSet(ResultSet rs) throws SQLException {
        Medicine medicine = new Medicine();
        medicine.setId(rs.getInt("id"));
        medicine.setMedicineName(rs.getString("medicine_name"));
        medicine.setUnit(rs.getString("unit"));
        medicine.setCurrentPrice(rs.getBigDecimal("current_price"));
        medicine.setDescription(rs.getString("description"));
        medicine.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            medicine.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        medicine.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            medicine.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return medicine;
    }

    public Medicine findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Medicine findByName(String medicineName) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE medicine_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, medicineName);
    }

    public List<Medicine> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY medicine_name";
        return executeQuery(sql);
    }

    public List<Medicine> findByUnit(String unit) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE unit = ? AND is_deleted = false ORDER BY medicine_name";
        return executeQuery(sql, unit);
    }

    public int insert(Medicine medicine) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (medicine_name, unit, current_price, description, created_at, is_deleted) " +
                "VALUES (?, ?, ?, ?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                medicine.getMedicineName(),
                medicine.getUnit(),
                medicine.getCurrentPrice(),
                medicine.getDescription()));
    }

    public void update(Medicine medicine) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET medicine_name = ?, unit = ?, current_price = ?, description = ?, updated_at = NOW() " +
                "WHERE id = ?";
        executeUpdate(sql,
                medicine.getMedicineName(),
                medicine.getUnit(),
                medicine.getCurrentPrice(),
                medicine.getDescription(),
                medicine.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}