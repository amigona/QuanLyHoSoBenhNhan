package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MedicineBatchDAO extends BaseDAO<MedicineBatch> {

    @Override
    protected MedicineBatch mapResultSet(ResultSet rs) throws SQLException {
        MedicineBatch mb = new MedicineBatch();
        mb.setId(rs.getInt("id"));
        mb.setMedicineId(rs.getInt("medicine_id"));
        mb.setBatchNumber(rs.getString("batch_number"));
        mb.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
        mb.setQuantity(rs.getInt("quantity"));
        return mb;
    }

    public boolean insert(MedicineBatch mb) {
        String sql = "INSERT INTO medicine_batches (medicine_id, batch_number, expiry_date, quantity) VALUES (?, ?, ?, ?)";
        return executeUpdate(sql, mb.getMedicineId(), mb.getBatchNumber(), mb.getExpiryDate(), mb.getQuantity());
    }

    public boolean update(MedicineBatch mb) {
        String sql = "UPDATE medicine_batches SET medicine_id=?, batch_number=?, expiry_date=?, quantity=? WHERE id=?";
        return executeUpdate(sql, mb.getMedicineId(), mb.getBatchNumber(), mb.getExpiryDate(), mb.getQuantity(),
                mb.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate("DELETE FROM medicine_batches WHERE id=?", id);
    }

    public MedicineBatch findById(int id) {
        return executeQuerySingle("SELECT * FROM medicine_batches WHERE id=?", id);
    }

    public List<MedicineBatch> findAll() {
        return executeQuery("SELECT * FROM medicine_batches");
    }
}
