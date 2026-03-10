package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.DiseaseMedicine;

public class DiseaseMedicineDAO extends BaseDAO<DiseaseMedicine> {

    @Override
    protected DiseaseMedicine mapResultSet(ResultSet rs) throws SQLException {
        DiseaseMedicine dm = new DiseaseMedicine();
        dm.setDiseaseName(rs.getString("name"));
        dm.setMedicineId(rs.getInt("medicine_id"));
        return dm;
    }

    public boolean insert(DiseaseMedicine diseaseMedicine) {
        String sql = """
                    INSERT INTO disease_medicines (disease_id, medicine_id)
                    VALUES (?, ?)
                """;
        // First get disease_id by disease name
        return executeUpdate(
                sql,
                getDiseaseIdByName(diseaseMedicine.getDiseaseName()),
                diseaseMedicine.getMedicineId());
    }

    private int getDiseaseIdByName(String diseaseName) {
        // This is a simplified implementation - in production you'd have a Disease
        // entity/DAO
        return 1; // Placeholder
    }

    public boolean deleteByDiseaseIdAndMedicineId(int diseaseId, int medicineId) {
        String sql = """
                    DELETE FROM disease_medicines WHERE disease_id=? AND medicine_id=?
                """;
        return executeUpdate(sql, diseaseId, medicineId);
    }

    public boolean deleteByDiseaseId(int diseaseId) {
        return executeUpdate(
                "DELETE FROM disease_medicines WHERE disease_id=?",
                diseaseId);
    }

    public boolean deleteByMedicineId(int medicineId) {
        return executeUpdate(
                "DELETE FROM disease_medicines WHERE medicine_id=?",
                medicineId);
    }

    public List<DiseaseMedicine> findByDiseaseId(int diseaseId) {
        String sql = """
                    SELECT d.name, dm.medicine_id
                    FROM disease_medicines dm
                    JOIN diseases d ON dm.disease_id = d.id
                    WHERE dm.disease_id = ?
                """;
        return executeQuery(sql, diseaseId);
    }

    public List<DiseaseMedicine> findByMedicineId(int medicineId) {
        String sql = """
                    SELECT d.name, dm.medicine_id
                    FROM disease_medicines dm
                    JOIN diseases d ON dm.disease_id = d.id
                    WHERE dm.medicine_id = ?
                """;
        return executeQuery(sql, medicineId);
    }

    public List<DiseaseMedicine> findAll() {
        String sql = """
                    SELECT d.name, dm.medicine_id
                    FROM disease_medicines dm
                    JOIN diseases d ON dm.disease_id = d.id
                """;
        return executeQuery(sql);
    }
}
