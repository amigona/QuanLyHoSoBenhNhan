package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;
import com.mycompany.quanlyhosobenhnhan.enums.MedicineStatus;

public class MedicineDAO extends BaseDAO<Medicine> {

    @Override
    protected Medicine mapResultSet(ResultSet rs) throws SQLException {
        Medicine medicine = new Medicine();
        medicine.setId(rs.getInt("id"));
        medicine.setMedicineName(rs.getString("medicine_name"));
        medicine.setUnit(rs.getString("unit"));
        medicine.setPrice(rs.getBigDecimal("price"));
        medicine.setExpirationDate(rs.getDate("expiration_date").toLocalDate());
        medicine.setSupplierId(rs.getInt("supplier_id"));
        medicine.setStatus(MedicineStatus.valueOf(rs.getString("status")));
        return medicine;
    }

    public boolean insert(Medicine medicine) {
        String sql = """
                    INSERT INTO medicines (medicine_name, unit, price, expiration_date, supplier_id, status)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                medicine.getMedicineName(),
                medicine.getUnit(),
                medicine.getPrice(),
                medicine.getExpirationDate(),
                medicine.getSupplierId(),
                medicine.getStatus().name());
    }

    public boolean update(Medicine medicine) {
        String sql = """
                    UPDATE medicines
                    SET medicine_name=?, unit=?, price=?, expiration_date=?, supplier_id=?, status=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                medicine.getMedicineName(),
                medicine.getUnit(),
                medicine.getPrice(),
                medicine.getExpirationDate(),
                medicine.getSupplierId(),
                medicine.getStatus().name(),
                medicine.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE medicines SET is_deleted=1 WHERE id=?",
                id);
    }

    public Medicine findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM medicines WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Medicine> findAll() {
        return executeQuery(
                "SELECT * FROM medicines WHERE is_deleted=0");
    }
}