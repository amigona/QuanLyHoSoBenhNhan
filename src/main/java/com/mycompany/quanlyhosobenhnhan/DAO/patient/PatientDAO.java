package com.mycompany.quanlyhosobenhnhan.DAO.patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.PatientDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.Gender;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;

public class PatientDAO extends BaseDAO<Patient> {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private PatientDTO mapToDTO(ResultSet rs) throws SQLException {
        PatientDTO dto = new PatientDTO();
        dto.setId(rs.getInt("id"));
        dto.setFullName(rs.getString("full_name"));
        if (rs.getDate("date_of_birth") != null) {
            dto.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate().format(DATE_FORMATTER));
        } else {
            dto.setDateOfBirth("");
        }
        dto.setGender(Gender.fromValue(rs.getInt("gender")));
        dto.setEmail(rs.getString("email"));
        dto.setPhone(rs.getString("phone"));
        dto.setAddress(rs.getString("address"));
        dto.setStatus(PatientStatus.fromValue(rs.getInt("status")));
        return dto;
    }

    @Override
    protected Patient mapResultSet(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setId(rs.getInt("id"));
        patient.setFullName(rs.getString("full_name"));
        if (rs.getDate("date_of_birth") != null) {
            patient.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        }
        patient.setGender(Gender.fromValue(rs.getInt("gender")));
        patient.setEmail(rs.getString("email"));
        patient.setPhone(rs.getString("phone"));
        patient.setAddress(rs.getString("address"));
        patient.setStatus(PatientStatus.fromValue(rs.getInt("status")));
        patient.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            patient.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            patient.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return patient;
    }

    public boolean insert(Patient patient) {
        String sql = """
                    INSERT INTO patients (full_name, date_of_birth, gender, email, phone, address, status)
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                patient.getFullName(),
                patient.getDateOfBirth(),
                patient.getGender().getValue(),
                patient.getEmail(),
                patient.getPhone(),
                patient.getAddress(),
                patient.getStatus().getValue());
    }

    public boolean update(Patient patient) {
        String sql = """
                    UPDATE patients
                    SET full_name=?, date_of_birth=?, gender=?, email=?, phone=?, address=?, status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                patient.getFullName(),
                patient.getDateOfBirth(),
                patient.getGender().getValue(),
                patient.getEmail(),
                patient.getPhone(),
                patient.getAddress(),
                patient.getStatus().getValue(),
                patient.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE patients SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Patient findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM patients WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Patient findByEmail(String email) {
        return executeQuerySingle(
                "SELECT * FROM patients WHERE email=? AND deleted_at IS NULL",
                email);
    }

    public Patient findByPhone(String phone) {
        return executeQuerySingle(
                "SELECT * FROM patients WHERE phone=? AND deleted_at IS NULL",
                phone);
    }

    public List<Patient> findAll() {
        String sql = "SELECT * FROM patients";
        sql = addNotDeletedCondition(sql) + " ORDER BY id ASC";
        return executeQuery(sql);
    }

    public List<PatientDTO> findAllDTO() {
        String sql = "SELECT * FROM patients";
        sql = addNotDeletedCondition(sql) + " ORDER BY id ASC";
        return executeQuery(sql, this::mapToDTO);
    }

    public List<Patient> findByStatus(PatientStatus status) {
        return executeQuery(
                "SELECT * FROM patients WHERE status=? AND deleted_at IS NULL ORDER BY id",
                status.getValue());
    }

    public List<Patient> search(String keyword, Gender gender, PatientStatus status) {
        StringBuilder sql = new StringBuilder("""
                SELECT * FROM patients WHERE deleted_at IS NULL
                """);
        List<Object> params = new java.util.ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND full_name LIKE ?");
            params.add("%" + keyword + "%");
        }
        if (gender != null) {
            sql.append(" AND gender = ?");
            params.add(gender.getValue());
        }
        if (status != null) {
            sql.append(" AND status = ?");
            params.add(status.getValue());
        }
        sql.append(" ORDER BY id");

        return executeQuery(sql.toString(), params.toArray());
    }

    public List<PatientDTO> searchDTO(String keyword, Gender gender, PatientStatus status) {
        StringBuilder sql = new StringBuilder("""
                SELECT * FROM patients WHERE deleted_at IS NULL
                """);
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (full_name LIKE ? OR email LIKE ? OR phone LIKE ? OR address LIKE ?)");
            String like = "%" + keyword + "%";
            params.add(like);
            params.add(like);
            params.add(like);
            params.add(like);
        }
        if (gender != null) {
            sql.append(" AND gender = ?");
            params.add(gender.getValue());
        }
        if (status != null) {
            sql.append(" AND status = ?");
            params.add(status.getValue());
        }
        sql.append(" ORDER BY id");

        return executeQuery(sql.toString(), this::mapToDTO, params.toArray());
    }

    public boolean existsByEmail(String email, Integer excludeId) {
        String sql = "SELECT COUNT(*) FROM patients WHERE email = ? AND deleted_at IS NULL";
        List<Object> params = new java.util.ArrayList<>();
        params.add(email.trim());
        if (excludeId != null) {
            sql += " AND id != ?";
            params.add(excludeId);
        }
        Long count = executeScalar(sql, params.toArray());
        return count != null && count > 0;
    }

    public boolean existsByPhone(String phone, Integer excludeId) {
        String sql = "SELECT COUNT(*) FROM patients WHERE phone = ? AND deleted_at IS NULL";
        List<Object> params = new java.util.ArrayList<>();
        params.add(phone.trim());
        if (excludeId != null) {
            sql += " AND id != ?";
            params.add(excludeId);
        }
        Long count = executeScalar(sql, params.toArray());
        return count != null && count > 0;
    }

    public List<Patient> searchByName(String name) {
        return executeQuery(
                "SELECT * FROM patients WHERE full_name LIKE ? AND deleted_at IS NULL ORDER BY id",
                "%" + name + "%");
    }

    public boolean updateStatus(int patientId, PatientStatus status) {
        String sql = """
                    UPDATE patients
                    SET status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(sql, status.getValue(), patientId);
    }
}
