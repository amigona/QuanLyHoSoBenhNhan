/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quanlyhosobenhnhan;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management.MedicineGUI;
import com.mycompany.quanlyhosobenhnhan.GUI.Login.Login;

/**
 *
 * @author phamq
 */
public class QuanLyHoSoBenhNhan {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Quan Ly Ho So Benh Nhan - Role Management");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setLocationRelativeTo(null);

            // frame.add(new MedicineGUI());
            // frame.setVisible(true);
            new Login().setVisible(true);
        });
    }
}
