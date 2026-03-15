package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;

public class SupplierDAO extends BaseDAO<Supplier> {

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
        if (rs.getTimestamp("deleted_at") != null) {
            supplier.setDeletedAt(rs.getTimestamp("deleted_at").toLocalDateTime());
        }
        return supplier;
    }

    public boolean insert(Supplier supplier) {
        String sql = """
                    INSERT INTO suppliers (supplier_name, phone, address)
                    VALUES (?, ?, ?)
                """;
        return executeUpdate(
                sql,
                supplier.getSupplierName(),
                supplier.getPhone(),
                supplier.getAddress());
    }

    public boolean update(Supplier supplier) {
        String sql = """
                    UPDATE suppliers
                    SET supplier_name=?, phone=?, address=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                supplier.getSupplierName(),
                supplier.getPhone(),
                supplier.getAddress(),
                supplier.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE suppliers SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Supplier findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM suppliers WHERE id=? AND deleted_at IS NULL",
                id);
    }

    public Supplier findBySupplierName(String supplierName) {
        return executeQuerySingle(
                "SELECT * FROM suppliers WHERE supplier_name=? AND deleted_at IS NULL",
                supplierName);
    }

    public List<Supplier> findAll() {
        return executeQuery(
                "SELECT * FROM suppliers WHERE deleted_at IS NULL ORDER BY supplier_name");
    }

    public List<Supplier> searchByName(String name) {
        return executeQuery(
                "SELECT * FROM suppliers WHERE supplier_name LIKE ? AND deleted_at IS NULL ORDER BY supplier_name",
                "%" + name + "%");
    }
}
