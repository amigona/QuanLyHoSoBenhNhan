package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class ServiceDAO extends BaseDAO<Service> {

    @Override
    protected Service mapResultSet(ResultSet rs) throws SQLException {
        Service service = new Service();
        service.setId(rs.getInt("id"));
        service.setServiceName(rs.getString("service_name"));
        service.setPrice(rs.getBigDecimal("price"));
        service.setDescription(rs.getString("description"));
        service.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        service.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        service.setIsDeleted(rs.getBoolean("is_deleted"));
        service.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return service;
    }

    public List<Service> findAll() {
        String sql = "SELECT * FROM services WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Service findById(int id) {
        String sql = "SELECT * FROM services WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Service findByName(String serviceName) {
        String sql = "SELECT * FROM services WHERE service_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, serviceName);
    }

    public Long insert(Service service) {
        String sql = "INSERT INTO services (service_name, price, description, created_at, is_deleted) " +
                "VALUES (?, ?, ?, NOW(), false)";
        return executeInsertAndReturnId(sql, service.getServiceName(), service.getPrice(), service.getDescription());
    }

    public boolean update(Service service) {
        String sql = "UPDATE services SET service_name = ?, price = ?, description = ?, " +
                "updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, service.getServiceName(), service.getPrice(), service.getDescription(),
                service.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE services SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
