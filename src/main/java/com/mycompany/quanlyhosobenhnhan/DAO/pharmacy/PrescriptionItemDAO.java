package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.PrescriptionItem;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class PrescriptionItemDAO extends BaseDAO<PrescriptionItem> {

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

    public List<PrescriptionItem> findAll() {
        String sql = "SELECT * FROM prescription_details";
        return executeQuery(sql);
    }

    public PrescriptionItem findById(int id) {
        String sql = "SELECT * FROM prescription_details WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<PrescriptionItem> findByPrescriptionId(int prescriptionId) {
        String sql = "SELECT * FROM prescription_details WHERE prescription_id = ?";
        return executeQuery(sql, prescriptionId);
    }

    public List<PrescriptionItem> findByMedicineId(int medicineId) {
        String sql = "SELECT * FROM prescription_details WHERE medicine_id = ?";
        return executeQuery(sql, medicineId);
    }

    public Long insert(PrescriptionItem item) {
        String sql = "INSERT INTO prescription_details (prescription_id, medicine_id, quantity, price, dosage, instruction) "
                +
                "VALUES (?, ?, ?, ?, ?, ?)";
        return executeInsertAndReturnId(sql, item.getPrescriptionId(), item.getMedicineId(),
                item.getQuantity(), item.getPrice(), item.getDosage(), item.getInstruction());
    }

    public boolean update(PrescriptionItem item) {
        String sql = "UPDATE prescription_details SET prescription_id = ?, medicine_id = ?, quantity = ?, " +
                "price = ?, dosage = ?, instruction = ? WHERE id = ?";
        return executeUpdate(sql, item.getPrescriptionId(), item.getMedicineId(),
                item.getQuantity(), item.getPrice(), item.getDosage(), item.getInstruction(), item.getId());
    }

    public boolean softDelete(int id) {
        // Prescription details table has no soft delete columns, so we do hard delete
        String sql = "DELETE FROM prescription_details WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
