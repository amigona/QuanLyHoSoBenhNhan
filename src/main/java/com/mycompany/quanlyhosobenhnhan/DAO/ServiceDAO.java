package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;

public class ServiceDAO extends BaseDAO<Service> {

    @Override
    protected Service mapResultSet(ResultSet rs) throws SQLException {
        Service service = new Service();
        service.setId(rs.getInt("id"));
        service.setServiceName(rs.getString("service_name"));
        service.setPrice(rs.getBigDecimal("price"));
        service.setDescription(rs.getString("description"));
        service.setActive(rs.getBoolean("is_active"));
        return service;
    }

    public boolean insert(Service service) {
        String sql = """
                    INSERT INTO services (service_name, price, description, is_active)
                    VALUES (?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                service.getServiceName(),
                service.getPrice(),
                service.getDescription(),
                service.isActive());
    }

    public boolean update(Service service) {
        String sql = """
                    UPDATE services
                    SET service_name=?, price=?, description=?, is_active=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                service.getServiceName(),
                service.getPrice(),
                service.getDescription(),
                service.isActive(),
                service.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE services SET is_deleted=1 WHERE id=?",
                id);
    }

    public Service findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM services WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Service> findAll() {
        return executeQuery(
                "SELECT * FROM services WHERE is_deleted=0");
    }
}