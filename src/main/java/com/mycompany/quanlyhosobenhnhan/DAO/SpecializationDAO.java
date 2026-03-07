/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author HOANG DUY
 */

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.organization.Specialization;

public class SpecializationDAO extends BaseDAO<Specialization> {

    @Override
    protected Specialization mapResultSet(ResultSet rs) throws SQLException {
        Specialization specialization = new Specialization();
        specialization.setId(rs.getInt("id"));
        specialization.setSpecializationName(rs.getString("specialization_name"));
        specialization.setDepartmentId(rs.getInt("department_id"));
        specialization.setDescription(rs.getString("description"));
        return specialization;
    }

    public boolean insert(Specialization specialization) {
        String sql = """
                    INSERT INTO specializations (specialization_name, department_id, description)
                    VALUES (?, ?, ?)
                """;
        return executeUpdate(
                sql,
                specialization.getSpecializationName(),
                specialization.getDepartmentId(),
                specialization.getDescription());
    }

    public boolean update(Specialization specialization) {
        String sql = """
                    UPDATE specializations
                    SET specialization_name=?, department_id=?, description=?
                    WHERE id=? AND (is_deleted=0 OR is_deleted IS NULL)
                """;
        return executeUpdate(
                sql,
                specialization.getSpecializationName(),
                specialization.getDepartmentId(),
                specialization.getDescription(),
                specialization.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE specializations SET is_deleted=1 WHERE id=?",
                id);
    }

    public Specialization findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM specializations WHERE id=? AND (is_deleted=0 OR is_deleted IS NULL)",
                id);
    }

    public List<Specialization> findAll() {
        return executeQuery(
                "SELECT * FROM specializations WHERE (is_deleted=0 OR is_deleted IS NULL)");
    }
}
