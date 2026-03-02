package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.PrescriptionItem;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PrescriptionItemDAO extends BaseDAO<PrescriptionItem> {

    @Override
    protected PrescriptionItem mapResultSet(ResultSet rs) throws SQLException {
        PrescriptionItem item = new PrescriptionItem();
        item.setPrescriptionId(rs.getInt("prescription_id"));
        item.setMedicineId(rs.getInt("medicine_id"));
        item.setQuantity(rs.getInt("quantity"));
        item.setDosage(rs.getString("dosage"));
        item.setInstructions(rs.getString("instructions"));
        return item;
    }

    public boolean insert(PrescriptionItem item) {
        String sql = "INSERT INTO prescription_items (prescription_id, medicine_id, quantity, dosage, instructions) VALUES (?, ?, ?, ?, ?)";
        return executeUpdate(sql, item.getPrescriptionId(), item.getMedicineId(), item.getQuantity(), item.getDosage(),
                item.getInstructions());
    }

    public boolean update(PrescriptionItem item) {
        String sql = "UPDATE prescription_items SET quantity=?, dosage=?, instructions=? WHERE prescription_id=? AND medicine_id=?";
        return executeUpdate(sql, item.getQuantity(), item.getDosage(), item.getInstructions(),
                item.getPrescriptionId(), item.getMedicineId());
    }

    public boolean delete(PrescriptionItem item) {
        return executeUpdate("DELETE FROM prescription_items WHERE prescription_id=? AND medicine_id=?",
                item.getPrescriptionId(), item.getMedicineId());
    }

    public List<PrescriptionItem> findByPrescription(int prescriptionId) {
        return executeQuery("SELECT * FROM prescription_items WHERE prescription_id=?", prescriptionId);
    }

    public List<PrescriptionItem> findAll() {
        return executeQuery("SELECT * FROM prescription_items");
    }
}
