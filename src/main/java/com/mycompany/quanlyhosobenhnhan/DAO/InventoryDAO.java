package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Inventory;

public class InventoryDAO extends BaseDAO<Inventory> {

    @Override
    protected Inventory mapResultSet(ResultSet rs) throws SQLException {
        Inventory inventory = new Inventory();
        inventory.setId(rs.getInt("id"));
        inventory.setMedicineId(rs.getInt("medicine_id"));
        inventory.setQuantityInStock(rs.getInt("quantity_in_stock"));
        inventory.setLastUpdated(rs.getTimestamp("last_updated").toLocalDateTime());
        return inventory;
    }

    public boolean insert(Inventory inventory) {
        String sql = """
                    INSERT INTO inventories (medicine_id, quantity_in_stock, last_updated)
                    VALUES (?, ?, ?)
                """;
        return executeUpdate(
                sql,
                inventory.getMedicineId(),
                inventory.getQuantityInStock(),
                inventory.getLastUpdated());
    }

    public boolean update(Inventory inventory) {
        String sql = """
                    UPDATE inventories
                    SET medicine_id=?, quantity_in_stock=?, last_updated=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                inventory.getMedicineId(),
                inventory.getQuantityInStock(),
                inventory.getLastUpdated(),
                inventory.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE inventories SET is_deleted=1 WHERE id=?",
                id);
    }

    public Inventory findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM inventories WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Inventory> findAll() {
        return executeQuery(
                "SELECT * FROM inventories WHERE is_deleted=0");
    }
}