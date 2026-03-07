package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class MedicineDAO extends BaseDAO<Medicine> {

    @Override
    protected Medicine mapResultSet(ResultSet rs) throws SQLException {
        Medicine medicine = new Medicine();
        medicine.setId(rs.getInt("id"));
        medicine.setMedicineName(rs.getString("medicine_name"));
        medicine.setUnit(rs.getString("unit"));
        medicine.setCurrentPrice(rs.getBigDecimal("current_price"));
        medicine.setDescription(rs.getString("description"));
        medicine.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        medicine.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        medicine.setIsDeleted(rs.getBoolean("is_deleted"));
        medicine.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return medicine;
    }

    public List<Medicine> findAll() {
        String sql = "SELECT * FROM medicines WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Medicine findById(int id) {
        String sql = "SELECT * FROM medicines WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Medicine findByName(String medicineName) {
        String sql = "SELECT * FROM medicines WHERE medicine_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, medicineName);
    }

    public Long insert(Medicine medicine) {
        String sql = "INSERT INTO medicines (medicine_name, unit, current_price, description, created_at, is_deleted) "
                +
                "VALUES (?, ?, ?, ?, NOW(), false)";
        return executeInsertAndReturnId(sql, medicine.getMedicineName(), medicine.getUnit(),
                medicine.getCurrentPrice(), medicine.getDescription());
    }

    public boolean update(Medicine medicine) {
        String sql = "UPDATE medicines SET medicine_name = ?, unit = ?, current_price = ?, description = ?, " +
                "updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, medicine.getMedicineName(), medicine.getUnit(),
                medicine.getCurrentPrice(), medicine.getDescription(), medicine.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE medicines SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
