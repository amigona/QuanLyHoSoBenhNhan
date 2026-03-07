package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ServiceDAO extends BaseDAO<Service> {

    private static final String TABLE = "services";

    @Override
    protected Service mapResultSet(ResultSet rs) throws SQLException {
        Service service = new Service();
        service.setId(rs.getInt("id"));
        service.setServiceName(rs.getString("service_name"));
        service.setPrice(rs.getBigDecimal("price"));
        service.setDescription(rs.getString("description"));
        service.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            service.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        service.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            service.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return service;
    }

    public Service findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public List<Service> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY id";
        return executeQuery(sql);
    }

    public int insert(Service service) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (service_name, price, description, created_at, is_deleted) " +
                "VALUES (?, ?, ?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                service.getServiceName(),
                service.getPrice(),
                service.getDescription()));
    }

    public void update(Service service) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET service_name = ?, price = ?, description = ?, updated_at = NOW() " +
                "WHERE id = ? AND is_deleted = false";
        executeUpdate(sql,
                service.getServiceName(),
                service.getPrice(),
                service.getDescription(),
                service.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}
