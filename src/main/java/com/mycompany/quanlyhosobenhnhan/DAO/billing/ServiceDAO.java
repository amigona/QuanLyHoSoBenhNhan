package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;

public class ServiceDAO extends BaseDAO<Service> {

    @Override
    protected Service mapResultSet(ResultSet rs) throws SQLException {
        Service service = new Service();
        service.setId(rs.getInt("id"));
        service.setServiceName(rs.getString("service_name"));
        service.setPrice(rs.getBigDecimal("price"));
        service.setDescription(rs.getString("description"));
        service.setStatus(rs.getInt("status")); // Thêm theo schema
        service.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            service.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        if (rs.getTimestamp("deleted_at") != null) {
            service.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return service;
    }

    public boolean insert(Service service) {
        String sql = """
                    INSERT INTO services (service_name, price, description, status)
                    VALUES (?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                service.getServiceName(),
                service.getPrice(),
                service.getDescription(),
                service.getStatus());
    }

    public boolean update(Service service) {
        String sql = """
                    UPDATE services
                    SET service_name=?, price=?, description=?, status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                service.getServiceName(),
                service.getPrice(),
                service.getDescription(),
                service.getStatus(),
                service.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE services SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Service findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM services WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Service findByServiceName(String serviceName) {
        return executeQuerySingle(
                "SELECT * FROM services WHERE service_name=? AND deleted_at IS NULL",
                serviceName);
    }

    public List<Service> findAll() {
        return executeQuery(
                "SELECT * FROM services WHERE deleted_at IS NULL ORDER BY service_name");
    }
}
