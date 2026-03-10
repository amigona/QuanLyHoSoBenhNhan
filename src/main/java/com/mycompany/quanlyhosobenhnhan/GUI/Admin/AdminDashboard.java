package com.mycompany.quanlyhosobenhnhan.GUI.Admin;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.Map;

import com.mycompany.quanlyhosobenhnhan.util.PermissionUtil;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;

/**
 *
 * @author phamq
 */
public class AdminDashboard extends JFrame {

    // ===== THEME COLOR =====
    private static final Color SIDEBAR_BG = new Color(195, 230, 255, 255);
    private static final Color SIDEBAR_HOVER = new Color(138, 191, 248);
    private static final Color CONTENT_BG = new Color(231, 237, 246);
    private static final Color LOGO_BG = new Color(0, 122, 204);
    private static final Color LOGOUT_BG = new Color(220, 53, 69);
    private static final Color LOGOUT_HOVER = new Color(200, 35, 51);
    private static final Color TEXT_MAIN = new Color(44, 44, 44);

    // Panel chính
    private JPanel mainPanel;
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JPanel contentPanel;
    private JPanel menuPanel; // Store menu panel as field
    private JLabel lblLogo; // Logo label

    // Map lưu trữ các component và action listener
    private final Map<String, JPanel> componentPanels = new HashMap<>();
    private CardLayout cardLayout;

    public AdminDashboard() {
        initComponents();
        loadUserPermissions();
    }

    private void initComponents() {
        setTitle("Admin - MedicalRecord Application");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Main Panel với 2 cột
        mainPanel = new JPanel(new MigLayout(
                "fill, insets 0",
                "[220!][grow]",
                "[grow]"));
        mainPanel.setBackground(CONTENT_BG);

        // ===== COLUMN 1: LEFT PANEL =====
        leftPanel = createLeftPanel();

        // ===== COLUMN 2: RIGHT PANEL =====
        rightPanel = createRightPanel();

        // Add vào main panel
        mainPanel.add(leftPanel, "grow, pushy");
        mainPanel.add(rightPanel, "grow");

        add(mainPanel);
    }

    // ===== LEFT PANEL (Column 1) =====
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new MigLayout(
                "fill, insets 0, wrap 1",
                "[grow]",
                "[]10[]10[]push"));
        panel.setBackground(SIDEBAR_BG);
        panel.setMinimumSize(new Dimension(220, 0));

        // ===== ROW 1: LOGO =====
        JPanel logoPanel = createLogoPanel();

        // ===== ROW 2: PERMISSION BUTTONS =====
        menuPanel = createMenuPanel();

        // ===== ROW 3: LOGOUT BUTTON =====
        JPanel logoutPanel = createLogoutPanel();

        panel.add(logoPanel, "grow, wrap, h 100!");
        panel.add(menuPanel, "grow, wrap");
        panel.add(logoutPanel, "grow, aligny bottom");

        return panel;
    }

    private JPanel createLogoPanel() {
        JPanel panel = new JPanel(new MigLayout(
                "fill, center",
                "[center]",
                "[center]"));
        panel.setBackground(LOGO_BG);

        // Logo icon từ images/logo.png
        try {
            ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/Logo.png"));
            if (logoIcon.getIconWidth() > 0) {
                Image img = logoIcon.getImage().getScaledInstance(100, -1, Image.SCALE_SMOOTH);
                lblLogo = new JLabel(new ImageIcon(img));
            } else {
                lblLogo = new JLabel("🏥");
                lblLogo.setFont(new Font("Arial", Font.PLAIN, 40));
            }
        } catch (Exception e) {
            lblLogo = new JLabel("🏥");
            lblLogo.setFont(new Font("Arial", Font.PLAIN, 40));
        }
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblTitle = new JLabel("MedicalRecord");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);

        panel.add(lblLogo, "wrap, center");
        panel.add(lblTitle, "center");

        // Click vào logo quay về trang chủ
        lblLogo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showWelcomePanel();
            }
        });

        return panel;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new MigLayout(
                "fillx, insets 5",
                "[grow]",
                "[]0[]"));
        panel.setOpaque(false);

        return panel;
    }

    private JPanel createLogoutPanel() {
        JPanel panel = new JPanel(new MigLayout(
                "fillx, insets 10",
                "[grow]",
                "[]"));
        panel.setOpaque(false);

        JButton btnLogout = new JButton("Đăng xuất");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setBackground(LOGOUT_BG);
        btnLogout.setOpaque(true);
        btnLogout.setBorderPainted(false);
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.setPreferredSize(new Dimension(0, 45));

        // Hover effect
        btnLogout.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnLogout.setBackground(LOGOUT_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnLogout.setBackground(LOGOUT_BG);
            }
        });

        btnLogout.addActionListener(e -> handleLogout());

        panel.add(btnLogout, "grow");

        return panel;
    }

    // ===== RIGHT PANEL (Column 2) =====
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new MigLayout(
                "fill, insets 0",
                "[grow]",
                "[grow]"));
        panel.setBackground(CONTENT_BG);

        // CardLayout để chuyển đổi giữa các panel
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setOpaque(false);

        // Welcome Panel (mặc định)
        JPanel welcomePanel = createWelcomePanel();
        contentPanel.add(welcomePanel, "WELCOME");

        panel.add(contentPanel, "grow");

        // Hiển thị welcome panel mặc định
        cardLayout.show(contentPanel, "WELCOME");

        return panel;
    }

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new MigLayout(
                "fill, center",
                "[center]",
                "[center]"));
        panel.setBackground(CONTENT_BG);

        // Welcome message
        JLabel lblWelcome = new JLabel("Welcome to MedicalRecord Application");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblWelcome.setForeground(LOGO_BG);
        lblWelcome.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblGreeting = new JLabel("Have a good nice day");
        lblGreeting.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblGreeting.setForeground(TEXT_MAIN);
        lblGreeting.setHorizontalAlignment(SwingConstants.CENTER);

        // Hiển thị tên user nếu có
        String userName = "";
        if (SessionContext.getUser() != null) {
            userName = SessionContext.getUser().getFullName();
        }
        JLabel lblUser = new JLabel(userName.isEmpty() ? "" : "Xin chào, " + userName);
        lblUser.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        lblUser.setForeground(Color.GRAY);
        lblUser.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(lblWelcome, "wrap, center, gapbottom 20");
        panel.add(lblGreeting, "wrap, center, gapbottom 10");
        panel.add(lblUser, "center");

        return panel;
    }

    // ===== LOAD USER PERMISSIONS =====
    private void loadUserPermissions() {
        // Xóa tất cả component trong menuPanel
        menuPanel.removeAll();

        // Lấy roleId từ user
        int roleId = 0;
        if (SessionContext.getUser() != null) {
            roleId = SessionContext.getUser().getRoleId();
        }

        // Role 1: ADMIN/DOCTOR - có tất cả quyền
        if (roleId == 1) {
            menuPanel.add(createFunctionButton("Quản lý tài khoản", "USER"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý nhân viên", "ROLE"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý kho thuốc", "PHARMACY"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý dịch vụ", "SERVICE"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý bệnh nhân", "PATIENT"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý hồ sơ bệnh án", "MEDICAL_RECORD"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý lịch hẹn", "APPOINTMENT"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý hóa đơn", "INVOICE"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý khoa", "DEPARTMENT"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý bác sĩ", "DOCTOR"), "growx, wrap, gapbottom 2");
        }
        // Role 2: PHARMACIST - quản lý kho thuốc + phát thuốc
        else if (roleId == 2) {
            menuPanel.add(createFunctionButton("Quản lý kho thuốc", "PHARMACY"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý dịch vụ", "SERVICE"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Phát thuốc", "DISPENSE"), "growx, wrap, gapbottom 2");
        }
        // Role 3: RECEPTIONIST - đặt lịch hẹn + quản lý bệnh nhân
        else if (roleId == 3) {
            menuPanel.add(createFunctionButton("Đặt lịch hẹn", "BOOK_APPOINTMENT"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý lịch hẹn", "APPOINTMENT"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý bệnh nhân", "PATIENT"), "growx, wrap, gapbottom 2");
            menuPanel.add(createFunctionButton("Quản lý hóa đơn", "INVOICE"), "growx, wrap, gapbottom 2");
        }
        // Default: no permissions
        else {
            JLabel lblNoPermission = new JLabel("Bạn không có quyền truy cập");
            lblNoPermission.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lblNoPermission.setForeground(Color.RED);
            menuPanel.add(lblNoPermission);
        }

        menuPanel.revalidate();
        menuPanel.repaint();
    }

    private JButton createFunctionButton(String text, String functionKey) {
        JButton btn = new JButton(text);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setPreferredSize(new Dimension(0, 42));
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));

        btn.setBackground(SIDEBAR_BG);
        btn.setForeground(TEXT_MAIN);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Border normalBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, new Color(0, 0, 0, 0)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12));

        Border hoverBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, LOGO_BG),
                BorderFactory.createEmptyBorder(8, 12, 8, 12));

        btn.setBorder(normalBorder);

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(SIDEBAR_HOVER);
                btn.setBorder(hoverBorder);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(SIDEBAR_BG);
                btn.setBorder(normalBorder);
            }
        });

        // Action listener để chuyển panel
        btn.addActionListener(e -> showComponentPanel(functionKey, text));

        return btn;
    }

    // ===== SHOW COMPONENT PANEL =====
    private void showComponentPanel(String functionKey, String title) {
        JPanel panel = componentPanels.get(functionKey);

        if (panel == null) {
            // Tạo panel mới cho function
            panel = createComponentPanel(functionKey, title);
            componentPanels.put(functionKey, panel);
            contentPanel.add(panel, functionKey);
        }

        cardLayout.show(contentPanel, functionKey);
    }

    private JPanel createComponentPanel(String functionKey, String title) {
        JPanel panel = new JPanel(new MigLayout(
                "fill, insets 20",
                "[grow]",
                "[]10[]"));
        panel.setBackground(CONTENT_BG);

        // Title
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(LOGO_BG);

        // Content placeholder - sẽ được thay thế bằng component thực tế
        JPanel contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(Color.WHITE);
        contentArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel lblContent = new JLabel("Nội dung: " + title);
        lblContent.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblContent.setForeground(Color.GRAY);
        lblContent.setHorizontalAlignment(SwingConstants.CENTER);
        contentArea.add(lblContent, BorderLayout.CENTER);

        panel.add(lblTitle, "wrap");
        panel.add(contentArea, "grow");

        return panel;
    }

    private void showWelcomePanel() {
        cardLayout.show(contentPanel, "WELCOME");
    }

    // ===== LOGOUT =====
    private void handleLogout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn đăng xuất?",
                "Xác nhận đăng xuất",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            SessionContext.clear();
            this.dispose();
            new com.mycompany.quanlyhosobenhnhan.GUI.Login.Login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboard().setVisible(true));
    }
}
