package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.DiseaseMedicine;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DiseaseMedicineDAO extends BaseDAO<DiseaseMedicine> {

    @Override
    protected DiseaseMedicine mapResultSet(ResultSet rs) throws SQLException {
        DiseaseMedicine dm = new DiseaseMedicine();
        dm.setDiseaseName(rs.getString("disease_name"));
        dm.setMedicineId(rs.getInt("medicine_id"));
        return dm;
    }

    public List<DiseaseMedicine> findAll() {
        String sql = "SELECT * FROM disease_medicines";
        return executeQuery(sql);
    }

    public List<DiseaseMedicine> findByDiseaseName(String diseaseName) {
        String sql = "SELECT * FROM disease_medicines WHERE disease_name = ?";
        return executeQuery(sql, diseaseName);
    }

    public List<DiseaseMedicine> findByMedicineId(int medicineId) {
        String sql = "SELECT * FROM disease_medicines WHERE medicine_id = ?";
        return executeQuery(sql, medicineId);
    }

    public DiseaseMedicine findById(int medicineId) {
        // For composite key tables, this is placeholder
        return null;
    }

    public Long insert(DiseaseMedicine dm) {
        String sql = "INSERT INTO disease_medicines (disease_name, medicine_id) VALUES (?, ?)";
        executeInsertAndReturnId(sql, dm.getDiseaseName(), dm.getMedicineId());
        return null; // No generated ID for composite keys
    }

    public boolean update(DiseaseMedicine dm) {
        // Cannot update composite key
        return false;
    }

    public boolean softDelete(int medicineId) {
        String sql = "DELETE FROM disease_medicines WHERE medicine_id = ?";
        return executeUpdate(sql, medicineId);
    }

    public boolean deleteByDiseaseAndMedicine(String diseaseName, int medicineId) {
        String sql = "DELETE FROM disease_medicines WHERE disease_name = ? AND medicine_id = ?";
        return executeUpdate(sql, diseaseName, medicineId);
    }
}
