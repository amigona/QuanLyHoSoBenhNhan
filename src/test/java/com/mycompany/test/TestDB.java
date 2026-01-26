package com.mycompany.test;

import java.sql.SQLException;

import com.mycompany.infrastructure.DatabaseReset;
import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class TestDB {
    public static void main(String[] args) {
        DatabaseReset.resetAllTables();
        try {
            System.out.println(DBConnection.getConnection());
            System.out.println("Kết nối DB thành công");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
