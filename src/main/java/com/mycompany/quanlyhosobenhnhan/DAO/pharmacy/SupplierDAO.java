package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;

public class SupplierDAO extends BaseDAO<Supplier> {

    @Override
    protected Supplier mapResultSet(ResultSet rs) throws SQLException {

        Supplier s = new Supplier();

        s.setId(rs.getInt("id"));
        s.setSupplierName(rs.getString("supplier_name"));
        s.setPhone(rs.getString("phone"));
        s.setAddress(rs.getString("address"));

        return s;
    }

    // INSERT
    public boolean insert(Supplier s) {

        String sql = """
                INSERT INTO suppliers (supplier_name, phone, address)
                VALUES (?, ?, ?)
                """;

        return executeUpdate(
                sql,
                s.getSupplierName(),
                s.getPhone(),
                s.getAddress()
        );
    }

    // UPDATE
    public boolean update(Supplier s) {

        String sql = """
                UPDATE suppliers
                SET supplier_name=?, phone=?, address=?, updated_at=GETDATE()
                WHERE id=?
                """;

        return executeUpdate(
                sql,
                s.getSupplierName(),
                s.getPhone(),
                s.getAddress(),
                s.getId()
        );
    }

    // DELETE
    public boolean deleteById(int id) {

        String sql = "DELETE FROM suppliers WHERE id=?";

        return executeUpdate(sql, id);
    }

    // FIND BY ID
    public Supplier findById(int id) {

        String sql = "SELECT * FROM suppliers WHERE id=?";

        return executeQuerySingle(sql, id);
    }

    // FIND ALL
    public List<Supplier> findAll() {

        String sql = "SELECT * FROM suppliers";

        return executeQuery(sql);
    }
}

