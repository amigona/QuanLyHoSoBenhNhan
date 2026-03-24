package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.ServiceDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;
import com.mycompany.quanlyhosobenhnhan.enums.ServiceStatus;

public class ServiceDAO extends BaseDAO<Service> {

    private ServiceDTO mapToDTO(ResultSet rs) throws SQLException {
        ServiceDTO dto = new ServiceDTO();
        dto.setId(rs.getInt("id"));
        dto.setServiceName(rs.getString("service_name"));
        dto.setPrice(rs.getBigDecimal("price"));
        dto.setDescription(rs.getString("description"));
        dto.setStatus(ServiceStatus.fromValue(rs.getInt("status")));
        return dto;
    }

    @Override
    protected Service mapResultSet(ResultSet rs) throws SQLException {
        Service service = new Service();
        service.setId(rs.getInt("id"));
        service.setServiceName(rs.getString("service_name"));
        service.setPrice(rs.getBigDecimal("price"));
        service.setDescription(rs.wasNull() ? null : rs.getString("description"));
        service.setStatus(ServiceStatus.fromValue(rs.getInt("status")));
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
                service.getStatus().getValue());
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
                service.getStatus().getValue(),
                service.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE services SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public boolean delete(int id) {
        return deleteById(id);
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

    public List<ServiceDTO> findAllDTO() {
        String sql = "SELECT * FROM services WHERE deleted_at IS NULL ORDER BY id";
        return executeQuery(sql, this::mapToDTO);
    }

    public List<ServiceDTO> searchDTO(String keyword, ServiceStatus status) {
        StringBuilder sql = new StringBuilder("""
                SELECT *
                FROM services
                WHERE deleted_at IS NULL
                """);
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (service_name LIKE ? OR description LIKE ?)");
            String like = "%" + keyword + "%";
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

    public List<Service> searchByKeyword(String keyword) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        if (normalizedKeyword.isEmpty()) {
            return List.of();
        }

        String sql = """
                SELECT id, service_name, price
                FROM services
                WHERE deleted_at IS NULL
                AND service_name LIKE ?
                ORDER BY service_name
                LIMIT 10
                """;
        return executeQuery(sql, "%" + normalizedKeyword + "%");
    }
}
