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
        patient.setPatientName(rs.getString("patient_name"));
        patient.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        patient.setGender(rs.getString("gender"));
        patient.setPhone(rs.getString("phone"));
        patient.setAddress(rs.getString("address"));
        patient.setStatus(PatientStatus.valueOf(rs.getString("status")));
        return patient;
    }

    public boolean insert(Patient patient) {
        String sql = """
                    INSERT INTO patients (patient_name, gender, date_of_birth, phone, address, status)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                patient.getPatientName(),
                patient.getGender(),
                patient.getDateOfBirth(),
                patient.getPhone(),
                patient.getAddress(),
                patient.getStatus().name());
    }

    public boolean update(Patient patient) {
        String sql = """
                    UPDATE patients
                    SET patient_name=?, gender=?, date_of_birth=?, phone=?, address=?, status=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                patient.getPatientName(),
                patient.getGender(),
                patient.getDateOfBirth(),
                patient.getPhone(),
                patient.getAddress(),
                patient.getStatus().name(),
                patient.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE patients SET is_deleted=1 WHERE id=?",
                id);
    }

    public Patient findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM patients WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Patient> findAll() {
        return executeQuery(
                "SELECT * FROM patients WHERE is_deleted=0");
    }
}
