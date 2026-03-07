package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.ServiceOrder;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ServiceOrderDAO extends BaseDAO<ServiceOrder> {

    private static final String TABLE = "service_orders";

    @Override
    protected ServiceOrder mapResultSet(ResultSet rs) throws SQLException {
        ServiceOrder order = new ServiceOrder();
        order.setId(rs.getInt("id"));
        order.setMedicalRecordId(rs.getInt("medical_record_id"));
        order.setStatus(rs.getString("status"));
        order.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return order;
    }

    public ServiceOrder findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<ServiceOrder> findByMedicalRecordId(int medicalRecordId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE medical_record_id = ? ORDER BY id";
        return executeQuery(sql, medicalRecordId);
    }

    public List<ServiceOrder> findByStatus(String status) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE status = ? ORDER BY id";
        return executeQuery(sql, status);
    }

    public List<ServiceOrder> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " ORDER BY id";
        return executeQuery(sql);
    }

    public int insert(ServiceOrder order) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (medical_record_id, status, created_at) " +
                "VALUES (?, ?, NOW())";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                order.getMedicalRecordId(),
                order.getStatus()));
    }

    public void updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET status = ? WHERE id = ?";
        executeUpdate(sql, status, id);
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";
        executeUpdate(sql, id);
    }
}
