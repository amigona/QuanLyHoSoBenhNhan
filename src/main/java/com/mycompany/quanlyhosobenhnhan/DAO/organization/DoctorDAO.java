package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;

public class DoctorDAO extends BaseDAO<Doctor> {

    private static final String TABLE = "doctors";

    @Override
    protected Doctor mapResultSet(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("id"));
        doctor.setDepartmentId(rs.getInt("department_id"));
        doctor.setLicenseNumber(rs.getString("license_number"));
        return doctor;
    }

    public Doctor findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<Doctor> findByDepartmentId(int departmentId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE department_id = ?";
        return executeQuery(sql, departmentId);
    }

    public List<Doctor> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;
        return executeQuery(sql);
    }

    public int insert(Doctor doctor) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (id, department_id, license_number) " +
                "VALUES (?, ?, ?)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                doctor.getId(),
                doctor.getDepartmentId(),
                doctor.getLicenseNumber()));
    }

    public void update(Doctor doctor) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET department_id = ?, license_number = ? WHERE id = ?";
        executeUpdate(sql,
                doctor.getDepartmentId(),
                doctor.getLicenseNumber(),
                doctor.getId());
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";
        executeUpdate(sql, id);
    }
}
