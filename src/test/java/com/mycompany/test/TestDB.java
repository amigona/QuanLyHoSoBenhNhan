package com.mycompany.test;

import java.sql.SQLException;

import com.mycompany.infrastructure.DatabaseInitializer;
import com.mycompany.quanlyhosobenhnhan.util.DBConnection;

public class TestDB {
    public static void main(String[] args) {
        DatabaseInitializer.init();
        try {
            // UserDAO dao = new UserDAO();
            System.out.println(DBConnection.getConnection());
            System.out.println("Kết nối DB thành công");

            // dao.findAll().forEach(
            //         pt -> System.out
            //                 .println(pt.getId() + " - " + pt.getUsername() + " - " + pt.getPasswordHash() + " - "
            //                         + pt.getRoleId()));
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
