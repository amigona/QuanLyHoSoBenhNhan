package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;

public class SupplierDAO extends BaseDAO<Supplier> {

    private static final String TABLE = "suppliers";

    @Override
    protected Supplier mapResultSet(ResultSet rs) throws SQLException {
        Supplier supplier = new Supplier();
        supplier.setId(rs.getInt("id"));
        supplier.setSupplierName(rs.getString("supplier_name"));
        supplier.setPhone(rs.getString("phone"));
        supplier.setAddress(rs.getString("address"));
        supplier.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null) {
            supplier.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }
        supplier.setIsDeleted(rs.getBoolean("is_deleted"));
        if (rs.getTimestamp("deleted_at") != null) {
            supplier.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return supplier;
    }

    public Supplier findById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ? AND is_deleted = false";
        return executeQuerySingle(sql, id);
    }

    public Supplier findByName(String supplierName) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE supplier_name = ? AND is_deleted = false";
        return executeQuerySingle(sql, supplierName);
    }

    public List<Supplier> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE is_deleted = false ORDER BY supplier_name";
        return executeQuery(sql);
    }

    public int insert(Supplier supplier) throws SQLException {
        String sql = "INSERT INTO " + TABLE +
                " (supplier_name, phone, address, created_at, is_deleted) " +
                "VALUES (?, ?, ?, NOW(), false)";
        return Math.toIntExact(executeInsertAndReturnId(sql,
                supplier.getSupplierName(),
                supplier.getPhone(),
                supplier.getAddress()));
    }

    public void update(Supplier supplier) throws SQLException {
        String sql = "UPDATE " + TABLE +
                " SET supplier_name = ?, phone = ?, address = ?, updated_at = NOW() WHERE id = ?";
        executeUpdate(sql,
                supplier.getSupplierName(),
                supplier.getPhone(),
                supplier.getAddress(),
                supplier.getId());
    }

    public void softDelete(int id) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET is_deleted = true, deleted_at = NOW() WHERE id = ?";
        executeUpdate(sql, id);
    }
}