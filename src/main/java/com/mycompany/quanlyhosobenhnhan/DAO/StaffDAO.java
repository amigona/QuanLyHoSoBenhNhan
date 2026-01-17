package com.mycompany.quanlyhosobenhnhan.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.Entity.user.Staff;

public class StaffDAO extends BaseDAO<Staff> {

    @Override
    protected Staff mapResultSet(ResultSet rs) throws SQLException {
        Staff staff = new Staff();
        staff.setId(rs.getInt("id"));
        staff.setUserId(rs.getInt("user_id"));
        staff.setStaffName(rs.getString("staff_name"));
        staff.setPhone(rs.getString("phone"));
        staff.setEmail(rs.getString("email"));
        return staff;
    }

    public boolean insert(Staff staff) {
        String sql = """
                    INSERT INTO staffs (user_id, staff_name, phone, email)
                    VALUES (?, ?, ?, ?)
                """;
        return executeUpdate(
                sql,
                staff.getUserId(),
                staff.getStaffName(),
                staff.getPhone(),
                staff.getEmail());
    }

    public boolean update(Staff staff) {
        String sql = """
                    UPDATE staffs
                    SET user_id=?, staff_name=?, phone=?, email=?
                    WHERE id=? AND is_deleted=0
                """;
        return executeUpdate(
                sql,
                staff.getUserId(),
                staff.getStaffName(),
                staff.getPhone(),
                staff.getEmail(),
                staff.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "UPDATE staffs SET is_deleted=1 WHERE id=?",
                id);
    }

    public Staff findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM staffs WHERE id=? AND is_deleted=0",
                id);
    }

    public List<Staff> findAll() {
        return executeQuery(
                "SELECT * FROM staffs WHERE is_deleted=0");
    }
}