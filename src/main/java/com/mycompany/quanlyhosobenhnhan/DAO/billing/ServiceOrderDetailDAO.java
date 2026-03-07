package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.ServiceOrderDetail;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

public class ServiceOrderDetailDAO extends BaseDAO<ServiceOrderDetail> {

    @Override
    protected ServiceOrderDetail mapResultSet(ResultSet rs) throws SQLException {
        ServiceOrderDetail detail = new ServiceOrderDetail();
        detail.setId(rs.getInt("id"));
        detail.setServiceOrderId(rs.getInt("service_order_id"));
        detail.setServiceId(rs.getInt("service_id"));
        detail.setPrice(rs.getBigDecimal("price"));
        detail.setStatus(rs.getString("status"));
        return detail;
    }

    public List<ServiceOrderDetail> findAll() {
        String sql = "SELECT * FROM service_order_details";
        return executeQuery(sql);
    }

    public ServiceOrderDetail findById(int id) {
        String sql = "SELECT * FROM service_order_details WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<ServiceOrderDetail> findByServiceOrderId(int serviceOrderId) {
        String sql = "SELECT * FROM service_order_details WHERE service_order_id = ?";
        return executeQuery(sql, serviceOrderId);
    }

    public List<ServiceOrderDetail> findByServiceId(int serviceId) {
        String sql = "SELECT * FROM service_order_details WHERE service_id = ?";
        return executeQuery(sql, serviceId);
    }

    public Long insert(ServiceOrderDetail detail) {
        String sql = "INSERT INTO service_order_details (service_order_id, service_id, price, status) " +
                "VALUES (?, ?, ?, ?)";
        return executeInsertAndReturnId(sql, detail.getServiceOrderId(), detail.getServiceId(),
                detail.getPrice(), detail.getStatus());
    }

    public boolean update(ServiceOrderDetail detail) {
        String sql = "UPDATE service_order_details SET service_order_id = ?, service_id = ?, price = ?, status = ? WHERE id = ?";
        return executeUpdate(sql, detail.getServiceOrderId(), detail.getServiceId(),
                detail.getPrice(), detail.getStatus(), detail.getId());
    }

    public boolean softDelete(int id) {
        // Service order details table has no soft delete columns, so we do hard delete
        String sql = "DELETE FROM service_order_details WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
