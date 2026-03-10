package com.mycompany.quanlyhosobenhnhan.DAO.patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;

public class PatientDAO extends BaseDAO<Patient> {

    @Override
    protected Patient mapResultSet(ResultSet rs) throws SQLException {

        Patient patient = new Patient();

        patient.setId(rs.getInt("id"));
        patient.setFullName(rs.getString("full_name"));
        patient.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        patient.setGender(rs.getInt("gender"));
        patient.setEmail(rs.getString("email"));
        patient.setAddress(rs.getString("address"));
        int status = rs.getInt("status");

        patient.setStatus(status == 1 
        ? PatientStatus.ACTIVE 
        : PatientStatus.INACTIVE);

        return patient;
    }

    public boolean insert(Patient patient) {

        String sql = """
                INSERT INTO patients 
                (full_name, date_of_birth, gender, email, address, status, created_at)
                VALUES (?, ?, ?, ?, ?, ?, GETDATE())
                """;

        return executeUpdate(
                sql,
                patient.getFullName(),
                java.sql.Date.valueOf(patient.getDateOfBirth()),
                patient.getGender(),
                patient.getEmail(),
                patient.getAddress(),
                patient.getStatus() == PatientStatus.ACTIVE ? 1 : 0);
    }

    public boolean update(Patient patient) {

        String sql = """
                UPDATE patients
                SET full_name=?,
                    date_of_birth=?,
                    gender=?,
                    email=?,
                    address=?,
                    status=?,
                    updated_at = GETDATE()
                WHERE id=? AND deleted_at IS NULL
                """;

        return executeUpdate(
                sql,
                patient.getFullName(),
                java.sql.Date.valueOf(patient.getDateOfBirth()),
                patient.getGender(),
                patient.getEmail(),
                patient.getAddress(),
                patient.getStatus() == PatientStatus.ACTIVE ? 1 : 0,
                patient.getId());
    }

    public boolean deleteById(int id) {

        String sql = """
                UPDATE patients
                SET deleted_at = GETDATE()
                WHERE id=?
                """;

        return executeUpdate(sql, id);
    }

    public Patient findById(int id) {

        String sql = """
                SELECT * 
                FROM patients
                WHERE id=? AND deleted_at IS NULL
                """;

        return executeQuerySingle(sql, id);
    }

    public List<Patient> findAll() {

        String sql = """
                SELECT *
                FROM patients
                WHERE deleted_at IS NULL
                """;

        return executeQuery(sql);
    }

    public List<Patient> findByName(String name) {

        String sql = """
                SELECT *
                FROM patients
                WHERE full_name LIKE ?
                AND deleted_at IS NULL
                """;

        return executeQuery(sql, "%" + name + "%");
    }
}
