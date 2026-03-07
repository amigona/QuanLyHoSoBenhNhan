package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.ServiceOrderDetail;

public class ServiceOrderDetailDAO extends BaseDAO<ServiceOrderDetail> {

    private static final String TABLE = "service_order_details";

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

    public ServiceOrderDetail findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";
        return executeQuerySingle(sql, id);
    }

    public List<ServiceOrderDetail> findByServiceOrderId(int serviceOrderId) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE service_order_id = ? ORDER BY id";
        return executeQuery(sql, serviceOrderId);
    }

    public List<ServiceOrderDetail> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " ORDER BY id";
        return executeQuery(sql);
    }

    public int insert(ServiceOrderDetail detail) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (service_order_id, service_id, price, status) " +
                "VALUES (?, ?, ?, ?)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                detail.getServiceOrderId(),
                detail.getServiceId(),
                detail.getPrice(),
                detail.getStatus()));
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
