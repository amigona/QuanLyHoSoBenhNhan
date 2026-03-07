package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.PrescriptionItem;

public class PrescriptionItemDAO extends BaseDAO<PrescriptionItem> {

    private static final String TABLE = "prescription_items";

    @Override
    protected PrescriptionItem mapResultSet(ResultSet rs) throws SQLException {
        PrescriptionItem item = new PrescriptionItem();
        item.setId(rs.getInt("id"));
        item.setPrescriptionId(rs.getInt("prescription_id"));
        item.setMedicineId(rs.getInt("medicine_id"));
        item.setQuantity(rs.getInt("quantity"));
        item.setPrice(rs.getBigDecimal("price"));
        item.setDosage(rs.getString("dosage"));
        item.setInstruction(rs.getString("instruction"));
        return item;
    }

    public PrescriptionItem findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<PrescriptionItem> findByPrescriptionId(int prescriptionId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE prescription_id = ?";
        return executeQuery(sql, prescriptionId);
    }

    public List<PrescriptionItem> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;
        return executeQuery(sql);
    }

    public int insert(PrescriptionItem item) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (prescription_id, medicine_id, quantity, price, dosage, instruction) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                item.getPrescriptionId(),
                item.getMedicineId(),
                item.getQuantity(),
                item.getPrice(),
                item.getDosage(),
                item.getInstruction()));
    }

    public void update(PrescriptionItem item) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET quantity = ?, price = ?, dosage = ?, instruction = ? WHERE id = ?";
        executeUpdate(sql,
                item.getQuantity(),
                item.getPrice(),
                item.getDosage(),
                item.getInstruction(),
                item.getId());
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";
        executeUpdate(sql, id);
    }
}
