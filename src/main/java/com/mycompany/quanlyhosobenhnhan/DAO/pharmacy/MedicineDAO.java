package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;
import com.mycompany.quanlyhosobenhnhan.enums.MedicineStatus;

public class MedicineDAO extends BaseDAO<Medicine> {

    private MedicineDTO mapToDTO(ResultSet rs) throws SQLException {
        MedicineDTO dto = new MedicineDTO();
        dto.setId(rs.getInt("id"));
        dto.setMedicineName(rs.getString("medicine_name"));
        dto.setUnit(rs.getString("unit"));
        dto.setCurrentPrice(rs.getBigDecimal("current_price"));
        dto.setDescription(rs.getString("description"));
        dto.setStatus(MedicineStatus.fromValue(rs.getInt("status")));
        return dto;
    }

    @Override
    protected Medicine mapResultSet(ResultSet rs) throws SQLException {
        Medicine medicine = new Medicine();
        medicine.setId(rs.getInt("id"));
        medicine.setMedicineName(rs.getString("medicine_name"));
        medicine.setUnit(rs.getString("unit"));
        medicine.setCurrentPrice(rs.getBigDecimal("current_price"));
        medicine.setDescription(rs.getString("description"));
        medicine.setStatus(MedicineStatus.fromValue(rs.getInt("status")));
        medicine.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            medicine.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            medicine.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return medicine;
    }

    public boolean insert(Medicine medicine) {
        String sql = """
            INSERT INTO medicines (medicine_name, unit, current_price, description, status)
            VALUES (?, ?, ?, ?, ?)
        """;
        return executeUpdate(
            sql,
            medicine.getMedicineName(),
            medicine.getUnit(),
            medicine.getCurrentPrice(),
            medicine.getDescription(),
            medicine.getStatus().getValue()
        );
    }

    public boolean update(Medicine medicine) {
        String sql = """
            UPDATE medicines
            SET medicine_name=?, unit=?, current_price=?, description=?, status=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=? AND deleted_at IS NULL
        """;
        return executeUpdate(
            sql,
            medicine.getMedicineName(),
            medicine.getUnit(),
            medicine.getCurrentPrice(),
            medicine.getDescription(),
            medicine.getStatus().getValue(),
            medicine.getId()
        );
    }

    public boolean deleteById(int id) {
        return executeUpdate(
            "UPDATE medicines SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
            id
        );
    }

    public Medicine findById(int id) {
        return executeQuerySingle(
            "SELECT * FROM medicines WHERE id=? AND deleted_at IS NULL",
            id
        );
    }

    public Medicine findByMedicineName(String medicineName) {
        return executeQuerySingle(
            "SELECT * FROM medicines WHERE medicine_name=? AND deleted_at IS NULL",
            medicineName
        );
    }

    public List<Medicine> findAll() {
        return executeQuery(
            "SELECT * FROM medicines WHERE deleted_at IS NULL ORDER BY medicine_name"
        );
    }

    public List<MedicineDTO> findAllDTO() {
        return executeQuery(
            "SELECT * FROM medicines WHERE deleted_at IS NULL ORDER BY id",
            this::mapToDTO
        );
    }

    public List<MedicineDTO> searchDTO(String keyword, MedicineStatus status) {
        StringBuilder sql = new StringBuilder("""
            SELECT *
            FROM medicines
            WHERE deleted_at IS NULL
        """);
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (medicine_name LIKE ? OR unit LIKE ? OR description LIKE ?)");
            String like = "%" + keyword + "%";
            params.add(like);
            params.add(like);
            params.add(like);
        }

        if (status != null) {
            sql.append(" AND status = ?");
            params.add(status.getValue());
        }

        sql.append(" ORDER BY id");

        return executeQuery(sql.toString(), this::mapToDTO, params.toArray());
    }

    public List<Medicine> findByStatus(MedicineStatus status) {
        return executeQuery(
            "SELECT * FROM medicines WHERE status=? AND deleted_at IS NULL ORDER BY medicine_name",
            status.getValue()
        );
    }

    public List<Medicine> searchByName(String name) {
        return executeQuery(
            "SELECT * FROM medicines WHERE medicine_name LIKE ? AND deleted_at IS NULL ORDER BY medicine_name",
            "%" + name + "%"
        );
    }

    public boolean updateStatus(int medicineId, MedicineStatus status) {
        String sql = """
            UPDATE medicines
            SET status=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=? AND deleted_at IS NULL
        """;
        return executeUpdate(sql, status.getValue(), medicineId);
    }

    public boolean updatePrice(int medicineId, java.math.BigDecimal price) {
        String sql = """
            UPDATE medicines
            SET current_price=?, updated_at=CURRENT_TIMESTAMP
            WHERE id=? AND deleted_at IS NULL
        """;
        return executeUpdate(sql, price, medicineId);
    }
}
