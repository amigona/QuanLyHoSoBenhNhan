package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class SupplierDAO extends BaseDAO<Supplier> {

    @Override
    protected Supplier mapResultSet(ResultSet rs) throws SQLException {
        Supplier supplier = new Supplier();
        supplier.setId(rs.getInt("id"));
        supplier.setSupplierName(rs.getString("supplier_name"));
        supplier.setPhone(rs.getString("phone"));
        supplier.setAddress(rs.getString("address"));
        supplier.setCreatedAt(
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null);
        supplier.setUpdatedAt(
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null);
        supplier.setIsDeleted(rs.getBoolean("is_deleted"));
        supplier.setDeletedAt(
                rs.getTimestamp("deleted_at") != null ? rs.getTimestamp("deleted_at").toLocalDateTime() : null);
        return supplier;
    }

    public List<Supplier> findAll() {
        String sql = "SELECT * FROM suppliers WHERE is_deleted = false";
        return executeQuery(sql);
    }

    public Supplier findById(int id) {
        String sql = "SELECT * FROM suppliers WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Supplier findByName(String supplierName) {
        String sql = "SELECT * FROM suppliers WHERE supplier_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, supplierName);
    }

    public Long insert(Supplier supplier) {
        String sql = "INSERT INTO suppliers (supplier_name, phone, address, created_at, is_deleted) " +
                "VALUES (?, ?, ?, NOW(), false)";
        return executeInsertAndReturnId(sql, supplier.getSupplierName(), supplier.getPhone(), supplier.getAddress());
    }

    public boolean update(Supplier supplier) {
        String sql = "UPDATE suppliers SET supplier_name = ?, phone = ?, address = ?, " +
                "updated_at = NOW() WHERE id = ?";
        return executeUpdate(sql, supplier.getSupplierName(), supplier.getPhone(), supplier.getAddress(),
                supplier.getId());
    }

    public boolean softDelete(int id) {
        String sql = "UPDATE suppliers SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        return executeUpdate(sql, id);
    }
}
