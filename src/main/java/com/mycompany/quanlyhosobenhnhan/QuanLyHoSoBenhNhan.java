/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quanlyhosobenhnhan;

import com.mycompany.quanlyhosobenhnhan.GUI.Login.Login;
import javax.swing.SwingUtilities;

/**
 *
 * @author phamq
 */
public class QuanLyHoSoBenhNhan {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}