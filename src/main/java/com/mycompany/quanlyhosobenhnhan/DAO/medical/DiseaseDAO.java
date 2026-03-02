package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.Disease;

public class DiseaseDAO extends BaseDAO<Disease> {

    @Override
    protected Disease mapResultSet(ResultSet rs) throws SQLException {
        Disease disease = new Disease();
        disease.setId(rs.getInt("id"));
        disease.setDiseaseName(rs.getString("disease_name"));
        disease.setDescription(rs.getString("description"));
        return disease;
    }

    public boolean insert(Disease disease) {
        String sql = """
                    INSERT INTO diseases (disease_name, description)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                disease.getDiseaseName(),
                disease.getDescription());
    }

    public boolean update(Disease disease) {
        String sql = """
                    UPDATE diseases
                    SET disease_name=?, description=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                disease.getDiseaseName(),
                disease.getDescription(),
                disease.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE diseases SET is_deleted=1 WHERE id=?",
                id);
    }

    public Disease findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM diseases WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Disease> findAll() {
        return executeQuery(
                "SELECT * FROM diseases WHERE is_deleted=0");
    }
}