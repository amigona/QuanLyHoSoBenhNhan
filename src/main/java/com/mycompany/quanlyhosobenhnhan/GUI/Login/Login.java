package com.mycompany.quanlyhosobenhnhan.GUI.Login;

import net.miginfocom.swing.MigLayout;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.mycompany.quanlyhosobenhnhan.DAO.auth.UserDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.AdminDashboard;

public class Login extends javax.swing.JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblLogo;
    private JLabel lblTitle;
    private JLabel lblUsername;
    private JLabel lblPassword;
    private JPanel mainPanel;
    private JPanel formPanel;

    private UserDAO userDAO;

    public Login() {
        userDAO = new UserDAO();
        initComponents();
    }

    private void initComponents() {
        setTitle("Đăng nhập - Quản lý Hồ sơ Bệnh nhân");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel với MigLayout
        mainPanel = new JPanel(new MigLayout("fill, insets 25", "[350!][400]", "fill"));
        mainPanel.setBackground(Color.WHITE);

        // Left Panel - Logo
        JPanel leftPanel = new JPanel(new MigLayout("fill, insets 20", "center", "center"));
        leftPanel.setBackground(new Color(0, 122, 204));

        // Logo
        try {
            ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/Logo.png"));
            Image img = logoIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            lblLogo = new JLabel(new ImageIcon(img));
        } catch (Exception e) {
            lblLogo = new JLabel("🏥");
            lblLogo.setFont(new Font("Arial", Font.PLAIN, 80));
        }
        lblLogo.setForeground(Color.WHITE);

        JLabel lblHospitalName = new JLabel("BỆNH VIỆN");
        lblHospitalName.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblHospitalName.setForeground(Color.WHITE);

        JLabel lblHospitalName2 = new JLabel("QUANG VINH");
        lblHospitalName2.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblHospitalName2.setForeground(Color.WHITE);

        leftPanel.add(lblLogo, "wrap, gapbottom 20");
        leftPanel.add(lblHospitalName, "wrap, gapbottom 5");
        leftPanel.add(lblHospitalName2);

        // Right Panel - Form đăng nhập
        formPanel = new JPanel(new MigLayout("fill, insets 40", "[80!][grow,fill]", ""));
        formPanel.setBackground(Color.WHITE);

        // Title
        lblTitle = new JLabel("ĐĂNG NHẬP");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(new Color(0, 122, 204));
        formPanel.add(lblTitle, "span 2, wrap, gapbottom 30");

        // Username
        lblUsername = new JLabel("Tên đăng nhập:");
        lblUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(lblUsername, "");

        txtUsername = new JTextField(20);
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.setPreferredSize(new Dimension(250, 40));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        formPanel.add(txtUsername, "wrap, gapbottom 20");

        // Password
        lblPassword = new JLabel("Mật khẩu:");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(lblPassword, "");

        txtPassword = new JPasswordField(20);
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setPreferredSize(new Dimension(250, 40));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        txtPassword.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
        formPanel.add(txtPassword, "wrap, gapbottom 30");

        // Login Button
        btnLogin = new JButton("ĐĂNG NHẬP");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(new Color(0, 122, 204));
        btnLogin.setPreferredSize(new Dimension(250, 45));
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

        // Hover effect
        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(new Color(0, 102, 180));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(new Color(0, 122, 204));
            }
        });

        formPanel.add(btnLogin, "span 2, center");

        // Add panels to main panel
        mainPanel.add(leftPanel, "hmin 350");
        mainPanel.add(formPanel, "hmin 400");

        add(mainPanel);
    }

    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập tên đăng nhập và mật khẩu!",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            User user = userDAO.authenticate(username, password);
            if (user != null) {
                // Lưu user vào session
                SessionContext.setUser(user);
                
                JOptionPane.showMessageDialog(this, 
                    "Đăng nhập thành công! Xin chào " + user.getFullName(), 
                    "Thành công", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Mở Admin Dashboard
                this.dispose();
                AdminDashboard dashboard = new AdminDashboard();
                dashboard.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Tên đăng nhập hoặc mật khẩu không đúng!",
                        "Lỗi đăng nhập",
                        JOptionPane.ERROR_MESSAGE);
                txtPassword.setText("");
                txtPassword.requestFocus();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi kết nối database: " + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }
}
