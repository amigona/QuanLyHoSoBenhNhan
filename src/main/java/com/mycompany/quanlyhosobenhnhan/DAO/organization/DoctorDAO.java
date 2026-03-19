package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.DoctorDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;

public class DoctorDAO extends BaseDAO<Doctor> {

    // =====================================================
    // ===================== MAP ENTITY =====================
    // =====================================================

    @Override
    protected Doctor mapResultSet(ResultSet rs) throws SQLException {
        Doctor d = new Doctor();

        d.setId(rs.getInt("id"));
        d.setUserId(rs.getInt("user_id"));
        d.setSpecializationId(rs.getInt("specialization_id"));
        d.setLicenseNumber(rs.getString("license_number"));
        d.setStatus(DoctorStatus.fromValue(rs.getInt("status")));

        d.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

        if (rs.getTimestamp("updated_at") != null) {
            d.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }

        if (rs.getTimestamp("deleted_at") != null) {
            d.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }

        return d;
    }

    // =====================================================
    // ===================== MAP DTO ========================
    // =====================================================

    private DoctorDTO mapToDTO(ResultSet rs) throws SQLException {
        DoctorDTO dto = new DoctorDTO();

        dto.setId(rs.getInt("id"));
        dto.setUserId(rs.getInt("user_id"));
        dto.setUsername(rs.getString("username"));
        dto.setUserFullName(rs.getString("user_full_name"));
        dto.setUserDisplayName(rs.getString("user_display_name"));
        dto.setDepartmentCode(rs.getString("department_code"));
        dto.setDepartmentName(rs.getString("department_name"));
        dto.setSpecializationId(rs.getInt("specialization_id"));
        dto.setSpecializationCode(rs.getString("specialization_code"));
        dto.setSpecializationName(rs.getString("specialization_name"));
        dto.setLicenseNumber(rs.getString("license_number"));
        dto.setStatus(DoctorStatus.fromValue(rs.getInt("status")));

        return dto;
    }

    // =====================================================
    // ===================== FIND ===========================
    // =====================================================

    public List<Doctor> findAll() {
        String sql = "SELECT * FROM doctors ORDER BY id";
        sql = addNotDeletedCondition(sql);

        return executeQuery(sql);
    }

    public List<DoctorDTO> findAllDTO() {

        String sql = """
                SELECT d.id,
                       d.user_id,
                       d.specialization_id,
                       u.username,
                       u.full_name AS user_full_name,
                       CONCAT(u.username, ' (', u.full_name, ')') AS user_display_name,
                       de.code AS department_code,
                       de.name AS department_name,
                       s.code AS specialization_code,
                       s.name AS specialization_name,
                       d.license_number,
                       d.status
                FROM doctors d
                JOIN users u ON d.user_id = u.id
                JOIN specializations s ON d.specialization_id = s.id
                JOIN departments de ON s.department_id = de.id
                """;

        sql = addNotDeletedCondition(sql, "d");

        return executeQuery(sql, this::mapToDTO);
    }

    // =====================================================
    // ===================== INSERT =========================
    // =====================================================

    public boolean insert(Doctor d) {
        String sql = """
                INSERT INTO doctors (user_id, specialization_id, license_number, status)
                VALUES (?, ?, ?, ?)
                """;

        return executeUpdate(
                sql,
                d.getUserId(),
                d.getSpecializationId(),
                d.getLicenseNumber(),
                d.getStatus().getValue());
    }

    // =====================================================
    // ===================== UPDATE =========================
    // =====================================================

    public boolean update(Doctor d) {
        String sql = """
                UPDATE doctors
                SET user_id=?, specialization_id=?, license_number=?, status=?, updated_at=CURRENT_TIMESTAMP
                WHERE id=? AND deleted_at IS NULL
                """;

        return executeUpdate(
                sql,
                d.getUserId(),
                d.getSpecializationId(),
                d.getLicenseNumber(),
                d.getStatus().getValue(),
                d.getId());
    }

    // =====================================================
    // ===================== DELETE =========================
    // =====================================================

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE doctors SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    // =====================================================
    // ===================== FIND ONE =======================
    // =====================================================

    public Doctor findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM doctors WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Doctor findByLicenseNumber(String license) {
        return executeQuerySingle(
                "SELECT * FROM doctors WHERE license_number=? AND deleted_at IS NULL",
                license);
    }

    public Doctor findByUserId(int userId) {
        return executeQuerySingle(
                "SELECT * FROM doctors WHERE user_id=? AND deleted_at IS NULL",
                userId);
    }

    public List<Doctor> findByStatus(DoctorStatus status) {
        return executeQuery(
                "SELECT * FROM doctors WHERE status=? AND deleted_at IS NULL ORDER BY id",
                status.getValue());
    }

    // =====================================================
    // ===================== SEARCH =========================
    // =====================================================

    public List<DoctorDTO> searchDTO(String keyword, Integer userId, String departmentCode, Integer specializationId,
            DoctorStatus status) {

        StringBuilder sql = new StringBuilder("""
                SELECT d.id,
                    d.user_id,
                    d.specialization_id,
                    u.username,
                    u.full_name AS user_full_name,
                    CONCAT(u.username, ' (', u.full_name, ')') AS user_display_name,
                    de.code AS department_code,
                    de.name AS department_name,
                    s.code AS specialization_code,
                    s.name AS specialization_name,
                    d.license_number,
                    d.status
                FROM doctors d
                JOIN users u ON d.user_id = u.id
                JOIN specializations s ON d.specialization_id = s.id
                JOIN departments de ON s.department_id = de.id
                WHERE d.deleted_at IS NULL
                """);

        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (u.username LIKE ? OR d.license_number LIKE ?)");
            String like = "%" + keyword + "%";
            params.add(like);
            params.add(like);
        }

        if (userId != null) {
            sql.append(" AND d.user_id = ?");
            params.add(userId);
        }

        if (departmentCode != null && !departmentCode.isEmpty()) {
            sql.append(" AND de.code = ?");
            params.add(departmentCode);
        }

        if (specializationId != null) {
            sql.append(" AND d.specialization_id = ?");
            params.add(specializationId);
        }

        if (status != null) {
            sql.append(" AND d.status = ?");
            params.add(status.getValue());
        }

        return executeQuery(sql.toString(), this::mapToDTO, params.toArray());
    }
}
