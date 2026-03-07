package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.ServiceOrder;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ServiceOrderDAO extends BaseDAO<ServiceOrder> {

    @Override
    protected ServiceOrder mapResultSet(ResultSet rs) throws SQLException {
        ServiceOrder order = new ServiceOrder();
        order.setId(rs.getInt("id"));
        order.setMedicalRecordId(rs.getInt("medical_record_id"));
        order.setStatus(rs.getString("status"));
        order.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        return order;
    }

    public List<ServiceOrder> findAll() {
        String sql = "SELECT * FROM service_orders";
        return executeQuery(sql);
    }

    public ServiceOrder findById(int id) {
        String sql = "SELECT * FROM service_orders WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<ServiceOrder> findByMedicalRecordId(int medicalRecordId) {
        String sql = "SELECT * FROM service_orders WHERE medical_record_id = ?";
        return executeQuery(sql, medicalRecordId);
    }

    public List<ServiceOrder> findByStatus(String status) {
        String sql = "SELECT * FROM service_orders WHERE status = ?";
        return executeQuery(sql, status);
    }

    public Long insert(ServiceOrder order) {
        String sql = "INSERT INTO service_orders (medical_record_id, status, created_at) VALUES (?, ?, NOW())";
        return executeInsertAndReturnId(sql, order.getMedicalRecordId(), order.getStatus());
    }

    public boolean update(ServiceOrder order) {
        String sql = "UPDATE service_orders SET medical_record_id = ?, status = ? WHERE id = ?";
        return executeUpdate(sql, order.getMedicalRecordId(), order.getStatus(), order.getId());
    }

    public boolean softDelete(int id) {
        // Service orders table has no soft delete columns, so we do hard delete
        String sql = "DELETE FROM service_orders WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
