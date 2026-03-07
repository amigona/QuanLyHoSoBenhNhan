package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.DiseaseMedicine;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DiseaseMedicineDAO extends BaseDAO<DiseaseMedicine> {

    private static final String TABLE = "disease_medicines";

    @Override
    protected DiseaseMedicine mapResultSet(ResultSet rs) throws SQLException {
        DiseaseMedicine dm = new DiseaseMedicine();
        dm.setDiseaseName(rs.getString("disease_name"));
        dm.setMedicineId(rs.getInt("medicine_id"));
        return dm;
    }

    public List<DiseaseMedicine> findByDiseaseName(String diseaseName) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE disease_name = ? ORDER BY medicine_id";
        return executeQuery(sql, diseaseName);
    }

    public List<DiseaseMedicine> findByMedicineId(int medicineId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE medicine_id = ? ORDER BY disease_name";
        return executeQuery(sql, medicineId);
    }

    public List<DiseaseMedicine> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " ORDER BY disease_name, medicine_id";
        return executeQuery(sql);
    }

    public DiseaseMedicine findByDiseaseAndMedicine(String diseaseName, int medicineId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE disease_name = ? AND medicine_id = ?";
        return executeQuerySingle(sql, diseaseName, medicineId);
    }

    public void insert(DiseaseMedicine dm) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (disease_name, medicine_id) VALUES (?, ?)";
        executeUpdate(sql, dm.getDiseaseName(), dm.getMedicineId());
    }

    public void delete(String diseaseName, int medicineId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE disease_name = ? AND medicine_id = ?";
        executeUpdate(sql, diseaseName, medicineId);
    }

    public void deleteByDiseaseName(String diseaseName) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE disease_name = ?";
        executeUpdate(sql, diseaseName);
    }

    public void deleteByMedicineId(int medicineId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE medicine_id = ?";
        executeUpdate(sql, medicineId);
    }
}
