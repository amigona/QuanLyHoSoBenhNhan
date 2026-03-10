package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.PrescriptionItem;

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

    public Long insertAndReturnId(PrescriptionItem item) {
        String sql = """
            INSERT INTO prescription_details (prescription_id, medicine_id, quantity, price, dosage, instruction)
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        return executeInsertAndReturnId(
            sql,
            item.getPrescriptionId(),
            item.getMedicineId(),
            item.getQuantity(),
            item.getPrice(),
            item.getDosage(),
            item.getInstruction()
        );
    }

    public boolean insert(PrescriptionItem item) {
        String sql = """
            INSERT INTO prescription_details (prescription_id, medicine_id, quantity, price, dosage, instruction)
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        return executeUpdate(
            sql,
            item.getPrescriptionId(),
            item.getMedicineId(),
            item.getQuantity(),
            item.getPrice(),
            item.getDosage(),
            item.getInstruction()
        );
    }

    public boolean update(PrescriptionItem item) {
        String sql = """
            UPDATE prescription_details
            SET quantity=?, price=?, dosage=?, instruction=?
            WHERE id=?
        """;
        return executeUpdate(
            sql,
            item.getQuantity(),
            item.getPrice(),
            item.getDosage(),
            item.getInstruction(),
            item.getId()
        );
    }

    public boolean deleteById(int id) {
        return executeUpdate(
            "DELETE FROM prescription_details WHERE id=?",
            id
        );
    }

    public boolean deleteByPrescriptionId(int prescriptionId) {
        return executeUpdate(
            "DELETE FROM prescription_details WHERE prescription_id=?",
            prescriptionId
        );
    }

    public PrescriptionItem findById(int id) {
        return executeQuerySingle(
            "SELECT * FROM prescription_details WHERE id=?",
            id
        );
    }

    public List<PrescriptionItem> findAll() {
        return executeQuery(
            "SELECT * FROM prescription_details"
        );
    }

    public List<PrescriptionItem> findByPrescriptionId(int prescriptionId) {
        return executeQuery(
            "SELECT * FROM prescription_details WHERE prescription_id=?",
            prescriptionId
        );
    }

    public List<PrescriptionItem> findByMedicineId(int medicineId) {
        return executeQuery(
            "SELECT * FROM prescription_details WHERE medicine_id=?",
            medicineId
        );
    }
}

