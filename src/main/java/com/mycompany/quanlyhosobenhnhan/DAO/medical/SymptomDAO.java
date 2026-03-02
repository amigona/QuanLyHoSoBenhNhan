package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.Symptom;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class SymptomDAO extends BaseDAO<Symptom> {

    @Override
    protected Symptom mapResultSet(ResultSet rs) throws SQLException {
        Symptom s = new Symptom();
        s.setId(rs.getInt("id"));
        s.setName(rs.getString("name"));
        s.setDescription(rs.getString("description"));
        return s;
    }

    public boolean insert(Symptom s) {
        String sql = "INSERT INTO symptoms (name, description) VALUES (?, ?)";
        return executeUpdate(sql, s.getName(), s.getDescription());
    }

    public boolean update(Symptom s) {
        String sql = "UPDATE symptoms SET name=?, description=? WHERE id=? AND is_deleted=0";
        return executeUpdate(sql, s.getName(), s.getDescription(), s.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate("UPDATE symptoms SET is_deleted=1 WHERE id=?", id);
    }

    public Symptom findById(int id) {
        return executeQuerySingle("SELECT * FROM symptoms WHERE id=? AND is_deleted=0", id);
    }

    public List<Symptom> findAll() {
        return executeQuery("SELECT * FROM symptoms WHERE is_deleted=0");
    }
}
