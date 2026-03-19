package com.mycompany.quanlyhosobenhnhan.GUI.Login;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingWorker;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.UserDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.AdminDashboard;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;

import net.miginfocom.swing.MigLayout;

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

    private final UserDAO userDAO = new UserDAO();
    private boolean isLoggingIn = false; // Prevent duplicate login calls

    public Login() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Đăng nhập - Quản lý Hồ sơ Bệnh nhân");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel với MigLayout
        mainPanel = new JPanel(new MigLayout(
                "fill, insets 0",
                "[350!][grow]",
                "fill"));
        mainPanel.setBackground(Color.WHITE);

        // Left Panel - Logo - matching SIDEBAR_BG from AdminDashboard
        JPanel leftPanel = new JPanel(
                new MigLayout(
                        "fill, insets 30",
                        "[center]",
                        "push[]20[]push"));
        leftPanel.setBackground(new Color(195, 230, 255));

        // Logo
        try {
            ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/Logo.png"));
            Image img = logoIcon.getImage().getScaledInstance(220, -1, Image.SCALE_SMOOTH);

            lblLogo = new JLabel(new ImageIcon(img));
        } catch (Exception e) {
            lblLogo = new JLabel("🏥");
            lblLogo.setFont(new Font("Arial", Font.PLAIN, 80));
        }
        lblLogo.setForeground(Color.WHITE);

        JLabel lblIntro = new JLabel("Welcome to my Application");
        lblIntro.setFont(new Font("Segoe UI", Font.BOLD, 25));
        lblIntro.setForeground(Color.BLACK);

        leftPanel.add(lblLogo, "wrap, gapbottom 10, grow");
        leftPanel.add(lblIntro, "wrap, grow");

        // Right Panel - Form đăng nhập
        formPanel = new JPanel(new MigLayout(
                "fillx, insets 40",
                "[right 120][grow,fill]",
                "[]20[]15[]25[]"));
        formPanel.setBackground(Color.WHITE);

        // Title
        lblTitle = new JLabel("Đăng nhập");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 50));
        lblTitle.setForeground(new Color(0, 122, 204));
        formPanel.add(lblTitle, "span 2, center, wrap, gapbottom 25");
        // Username
        lblUsername = new JLabel("Tên đăng nhập:");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formPanel.add(lblUsername, "aligny center");

        txtUsername = new JTextField(20);
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtUsername.setPreferredSize(new Dimension(250, 40));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        formPanel.add(txtUsername, "growx, aligny center, wrap");

        // Password
        lblPassword = new JLabel("Mật khẩu:");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formPanel.add(lblPassword, "aligny center, left");

        txtPassword = new JPasswordField(20);
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPassword.setPreferredSize(new Dimension(250, 40));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        txtPassword.addActionListener(e -> handleLogin());

        formPanel.add(txtPassword, "growx, left, aligny center, wrap");

        // Login Button
        btnLogin = new JButton("Đăng nhập");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(new Color(0, 122, 204));
        btnLogin.setPreferredSize(new Dimension(250, 45));
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        txtPassword.addActionListener(e -> handleLogin());

        // Hover effect
        addHoverEffect(btnLogin, new Color(0, 122, 204), new Color(0, 102, 180));

        // Add action listener for login button click
        btnLogin.addActionListener(e -> handleLogin());

        formPanel.add(btnLogin, "span 2, growx, h 45!");
        // Add panels to main panel
        mainPanel.add(leftPanel, "hmin 500");
        mainPanel.add(formPanel, "hmin 400");

        add(mainPanel);
    }

    private void addHoverEffect(JButton button, Color normal, Color hover) {
        button.setBackground(normal);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(hover);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(normal);
            }
        });
    }

    private void handleLogin() {
        // Prevent duplicate login calls
        if (isLoggingIn) {
            return;
        }

        final String username = txtUsername.getText().trim();
        final String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập tên đăng nhập và mật khẩu!",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        isLoggingIn = true;

        // Disable UI during login
        btnLogin.setEnabled(false);
        txtUsername.setEnabled(false);
        txtPassword.setEnabled(false);

        // Use SwingWorker to run login in background thread
        SwingWorker<User, Void> worker = new SwingWorker<User, Void>() {
            private String errorMessage = null;

            @Override
            protected User doInBackground() throws Exception {
                try {
                    return userDAO.authenticate(username, password);
                } catch (Exception e) {
                    errorMessage = e.getMessage();
                    return null;
                }
            }

            @Override
            protected void done() {
                try {
                    User user = get();

                    if (user != null) {
                        // Lưu user vào session
                        SessionContext.setUser(user);

                        JOptionPane.showMessageDialog(Login.this,
                                "Đăng nhập thành công! Xin chào " + user.getFullName(),
                                "Thành công",
                                JOptionPane.INFORMATION_MESSAGE);

                        // Mở Admin Dashboard
                        Login.this.dispose();
                        AdminDashboard dashboard = new AdminDashboard();
                        dashboard.setVisible(true);
                    } else if (errorMessage != null) {
                        JOptionPane.showMessageDialog(Login.this,
                                "Lỗi kết nối database: " + errorMessage,
                                "Lỗi",
                                JOptionPane.ERROR_MESSAGE);
                        enableLoginFields();
                    } else {
                        JOptionPane.showMessageDialog(Login.this,
                                "Tên đăng nhập hoặc mật khẩu không đúng!",
                                "Lỗi đăng nhập",
                                JOptionPane.ERROR_MESSAGE);
                        txtPassword.setText("");
                        txtPassword.requestFocus();
                        enableLoginFields();
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(Login.this,
                            "Lỗi: " + e.getMessage(),
                            "Lỗi",
                            JOptionPane.ERROR_MESSAGE);
                    enableLoginFields();
                }
            }
        };

        worker.execute();
    }

    private void enableLoginFields() {
        isLoggingIn = false;
        btnLogin.setEnabled(true);
        txtUsername.setEnabled(true);
        txtPassword.setEnabled(true);
        txtPassword.requestFocus();
    }
}
