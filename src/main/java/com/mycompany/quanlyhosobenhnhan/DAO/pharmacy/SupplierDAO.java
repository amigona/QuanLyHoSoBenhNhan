package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;
import com.mycompany.quanlyhosobenhnhan.enums.SupplierStatus;

public class SupplierDAO extends BaseDAO<Supplier> {

    @Override
    protected Supplier mapResultSet(ResultSet rs) throws SQLException {
        Supplier supplier = new Supplier();
        supplier.setId(rs.getInt("id"));
        supplier.setSupplierName(rs.getString("supplier_name"));
        supplier.setPhone(rs.getString("phone"));
        supplier.setAddress(rs.getString("address"));
        supplier.setStatus(SupplierStatus.fromValue(rs.getInt("status")));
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
                    INSERT INTO suppliers (supplier_name, phone, address, status)
                    VALUES (?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                supplier.getSupplierName(),
                supplier.getPhone(),
                supplier.getAddress(),
                supplier.getStatus().getValue());
    }

    public boolean update(Supplier supplier) {
        String sql = """
                    UPDATE suppliers
                    SET supplier_name=?, phone=?, address=?, status=?, updated_at=CURRENT_TIMESTAMP
                    WHERE id=? AND deleted_at IS NULL
                """;
        return executeUpdate(
                sql,
                supplier.getSupplierName(),
                supplier.getPhone(),
                supplier.getAddress(),
                supplier.getStatus().getValue(),
                supplier.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE suppliers SET deleted_at=CURRENT_TIMESTAMP WHERE id=?",
                id);
    }

    public Supplier findById(int id) {

        return executeQuerySingle(
                addNotDeletedCondition("SELECT id, supplier_name, phone, address, status, created_at, updated_at, deleted_at FROM suppliers WHERE id=?"),
                id);
    }

    public Supplier findBySupplierName(String supplierName) {

        return executeQuerySingle(
                addNotDeletedCondition("SELECT id, supplier_name, phone, address, status, created_at, updated_at, deleted_at FROM suppliers WHERE supplier_name=?"),
                supplierName);
    }

    public List<Supplier> findAll() {
        String sql = "SELECT id, supplier_name, phone, address, status, created_at, updated_at, deleted_at FROM suppliers";
        sql = addNotDeletedCondition(sql);
        sql += " ORDER BY id ASC";

        return executeQuery(sql);
    }

    public List<Supplier> search(String keyword, SupplierStatus status) {
        StringBuilder sql = new StringBuilder("""
                SELECT id, supplier_name, phone, address, status, created_at, updated_at, deleted_at
                FROM suppliers
                WHERE deleted_at IS NULL
                """);
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (supplier_name LIKE ? OR phone LIKE ? OR address LIKE ?)");
            String like = "%" + keyword.trim() + "%";
            params.add(like);
            params.add(like);
            params.add(like);
        }

        if (status != null) {
            sql.append(" AND status = ?");
            params.add(status.getValue());
        }

        sql.append(" ORDER BY id ASC");

        return executeQuery(sql.toString(), params.toArray());
    }

}
