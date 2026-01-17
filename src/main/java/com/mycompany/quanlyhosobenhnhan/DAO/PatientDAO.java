package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class PatientDAO extends BaseDAO {

    // ===============================
    // THÊM BỆNH NHÂN
    // ===============================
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

    // ===============================
    // CẬP NHẬT BỆNH NHÂN
    // ===============================
    public boolean update(Patient patient) {
        String sql = """
                UPDATE patients
                SET patient_name = ?, gender = ?, date_of_birth = ?, phone = ?, address = ?, status = ?
                WHERE id = ?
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

    // ===============================
    // XÓA LOGIC (SOFT DELETE)
    // ===============================
    public boolean delete(int id) {
        String sql = "UPDATE patients SET is_deleted = 1 WHERE id = ?";
        return executeUpdate(sql, id);
    }

    // ===============================
    // TÌM THEO ID
    // ===============================
    public Patient findById(int id) {
        String sql = "SELECT * FROM patients WHERE id = ? AND is_deleted = 0";

        try (Connection conn = DBConnection.getConnection();
                ResultSet rs = executeQuery(conn, sql, id)) {

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            logError(e);
        }

        return null;
    }

    // ===============================
    // LẤY DANH SÁCH BỆNH NHÂN
    // ===============================
    public List<Patient> findAll() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patients WHERE is_deleted = 0";

        try (Connection conn = DBConnection.getConnection();
                ResultSet rs = executeQuery(conn, sql)) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            logError(e);
        }

        return list;
    }

    // ===============================
    // MAP RESULTSET → ENTITY
    // ===============================
    private Patient mapRow(ResultSet rs) throws SQLException {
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
}
