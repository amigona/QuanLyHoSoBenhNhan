package com.mycompany.test;

import java.sql.SQLException;

import com.mycompany.infrastructure.DatabaseInit;
import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class TestDB {
    public static void main(String[] args) {
        DatabaseInit.init();
        try {
            System.out.println(DBConnection.getConnection());
            System.out.println("Kết nối DB thành công");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
