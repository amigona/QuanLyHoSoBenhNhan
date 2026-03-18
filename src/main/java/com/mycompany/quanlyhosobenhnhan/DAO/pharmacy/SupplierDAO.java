package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.SupplierDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;

public class SupplierDAO extends BaseDAO<Supplier> {

    private SupplierDTO mapToDTO(ResultSet rs) throws SQLException {
        SupplierDTO dto = new SupplierDTO();
        dto.setId(rs.getInt("id"));
        dto.setSupplierName(rs.getString("supplier_name"));
        dto.setPhone(rs.getString("phone"));
        dto.setAddress(rs.getString("address"));
        return dto;
    }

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
                addNotDeletedCondition("SELECT * FROM suppliers WHERE id=?"),
                id);
    }

    public Supplier findBySupplierName(String supplierName) {

        return executeQuerySingle(
                addNotDeletedCondition("SELECT * FROM suppliers WHERE supplier_name=?"),
                supplierName);
    }

    public List<Supplier> findAll() {
        String sql = "SELECT * FROM suppliers";
        sql = addNotDeletedCondition(sql);
        sql += " ORDER BY id";

        return executeQuery(sql);
    }

    public List<SupplierDTO> findAllDTO() {
        String sql = "SELECT * FROM suppliers";
        sql = addNotDeletedCondition(sql) + " ORDER BY id ASC";
        return executeQuery(sql, this::mapToDTO);
    }

    public List<SupplierDTO> searchDTO(String keyword) {
        StringBuilder sql = new StringBuilder("""
                SELECT *
                FROM suppliers
                WHERE deleted_at IS NULL
                """);
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (supplier_name LIKE ? OR phone LIKE ? OR address LIKE ?)");
            String like = "%" + keyword + "%";
            params.add(like);
            params.add(like);
            params.add(like);
        }

        sql.append(" ORDER BY id");

        return executeQuery(sql.toString(), this::mapToDTO, params.toArray());
    }

}
