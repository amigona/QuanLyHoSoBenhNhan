package com.mycompany.quanlyhosobenhnhan.DAO.billing;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.BillingItems;
import com.mycompany.quanlyhosobenhnhan.enums.BillingItemsStatus;

public class BillingItemsDAO extends BaseDAO<BillingItems> {

    @Override
    protected BillingItems mapResultSet(ResultSet rs) throws SQLException {
        BillingItems item = new BillingItems();
        item.setId(rs.getInt("id"));
        item.setServiceId(rs.getInt("service_id")); // int theo schema (NOT NULL)
        item.setBillingRecordId(rs.getInt("billing_record_id"));
        item.setItemType(rs.getInt("item_type"));
        item.setItemName(rs.getString("item_name"));
        item.setPrice(rs.getBigDecimal("price"));
        item.setStatus(rs.getInt("status"));
        item.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            item.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        return item;
    }

    public Long insertAndReturnId(BillingItems item) {
        String sql = """
                    INSERT INTO billing_items (service_id, billing_record_id, item_type, item_name, price, status)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeInsertAndReturnId(
                sql,
                item.getServiceId(),
                item.getBillingRecordId(),
                item.getItemType(),
                item.getItemName(),
                item.getPrice(),
                item.getStatus());
    }

    public boolean insert(BillingItems item) {
        String sql = """
                    INSERT INTO billing_items (service_id, billing_record_id, item_type, item_name, price, status)
                    VALUES (?, ?, ?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                item.getServiceId(),
                item.getBillingRecordId(),
                item.getItemType(),
                item.getItemName(),
                item.getPrice(),
                item.getStatus());
    }

    public boolean update(BillingItems item) {
        String sql = """
                    UPDATE billing_items
                    SET service_id=?, item_type=?, item_name=?, price=?, status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=?
                """;
        return executeUpdate(
                sql,
                item.getServiceId(),
                item.getItemType(),
                item.getItemName(),
                item.getPrice(),
                item.getStatus(),
                item.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "DELETE FROM billing_items WHERE id=?",
                id);
    }

    public boolean deleteByBillingRecordId(int billingRecordId) {
        return executeUpdate(
                "DELETE FROM billing_items WHERE billing_record_id=?",
                billingRecordId);
    }

    public BillingItems findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM billing_items WHERE id=?",
                id);
    }

    public List<BillingItems> findAll() {
        return executeQuery(
                "SELECT * FROM billing_items ORDER BY created_at DESC");
    }

    public List<BillingItems> findByBillingRecordId(int billingRecordId) {
        return executeQuery(
                "SELECT * FROM billing_items WHERE billing_record_id=? ORDER BY id",
                billingRecordId);
    }

    public List<BillingItems> findByStatus(int status) {
        return executeQuery(
                "SELECT * FROM billing_items WHERE status=? ORDER BY created_at DESC",
                status);
    }

    public boolean updateStatus(int itemId, BillingItemsStatus status) {
        String sql = """
                    UPDATE billing_items
                    SET status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=?
                """;
        return executeUpdate(sql, status.getValue(), itemId);
    }
}
