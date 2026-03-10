package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;
import com.mycompany.quanlyhosobenhnhan.enums.MedicineStatus;

public class MedicineDAO extends BaseDAO<Medicine> {

    @Override
    protected Medicine mapResultSet(ResultSet rs) throws SQLException {

        Medicine m = new Medicine();

        m.setId(rs.getInt("id"));
        m.setMedicineName(rs.getString("medicine_name"));
        m.setUnit(rs.getString("unit"));
        m.setCurrentPrice(rs.getBigDecimal("current_price"));
        m.setDescription(rs.getString("description"));
        m.setStatus(rs.getInt("status"));

        return m;
    }

    // ===== INSERT =====
    public boolean insert(Medicine m) {

        String sql = """
                INSERT INTO medicines
                (medicine_name, unit, current_price, description, status)
                VALUES (?, ?, ?, ?, ?)
                """;

        return executeUpdate(
                sql,
                m.getMedicineName(),
                m.getUnit(),
                m.getCurrentPrice(),
                m.getDescription(),
                m.getStatus()
        );
    }

    // ===== UPDATE =====
    public boolean update(Medicine m) {

        String sql = """
                UPDATE medicines
                SET medicine_name=?, unit=?, current_price=?, description=?, status=?, updated_at=GETDATE()
                WHERE id=? AND deleted_at IS NULL
                """;

        return executeUpdate(
                sql,
                m.getMedicineName(),
                m.getUnit(),
                m.getCurrentPrice(),
                m.getDescription(),
                m.getStatus(),
                m.getId()
        );
    }

    // ===== DELETE (SOFT DELETE) =====
    public boolean deleteById(int id) {

        String sql = """
                UPDATE medicines
                SET deleted_at = GETDATE()
                WHERE id = ?
                """;

        return executeUpdate(sql, id);
    }

    // ===== FIND BY ID =====
    public Medicine findById(int id) {

        String sql = """
                SELECT *
                FROM medicines
                WHERE id = ? AND deleted_at IS NULL
                """;

        return executeQuerySingle(sql, id);
    }

    // ===== FIND ALL =====
    public List<Medicine> findAll() {

        String sql = """
                SELECT *
                FROM medicines
                WHERE deleted_at IS NULL
                """;

        return executeQuery(sql);
    }
}

