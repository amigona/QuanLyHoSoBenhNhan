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
                    SET supplier_name=?, phone=?, address=?
                    WHERE id=? AND is_deleted=0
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
                "UPDATE suppliers SET is_deleted=1 WHERE id=?",
                id);
    }

    public Supplier findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM suppliers WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Supplier> findAll() {
        return executeQuery(
                "SELECT * FROM suppliers WHERE is_deleted=0");
    }
}