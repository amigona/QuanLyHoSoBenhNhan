package com.mycompany.quanlyhosobenhnhan.GUI.Admin;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;
import com.mycompany.quanlyhosobenhnhan.util.NavigationGuard;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;
import com.mycompany.quanlyhosobenhnhan.util.TableColumnUtils;

import net.miginfocom.swing.MigLayout;

/**
 * Admin Dashboard with dynamic permission-based menu
 */
public class AdminDashboard extends JFrame {

    // ===== THEME COLORS =====
    private static final Color SIDEBAR_BG = new Color(195, 230, 255, 255);
    private static final Color SIDEBAR_HOVER = new Color(138, 191, 248);
    private static final Color SIDEBAR_ACTIVE = Color.WHITE;
    private static final Color CONTENT_BG = new Color(231, 237, 246);
    private static final Color LOGO_BG = new Color(0, 122, 204);
    private static final Color LOGOUT_BG = new Color(220, 53, 69);
    private static final Color LOGOUT_HOVER = new Color(200, 35, 51);
    private static final Color TEXT_MAIN = new Color(44, 44, 44);
    private static final Color TITLE_BG = new Color(195, 230, 255, 255);

    // ===== COMPONENT PACKAGE CONSTANTS =====
    private static final String[] COMPONENT_PACKAGES = {
            "com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management.",
            "com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.",
            "com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.patient.",
            "com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.organization.",
            "com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.medical.",
            "com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.billing.",
            "com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.pharmacy."
    };

    // Panels
    private JPanel mainPanel;
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JPanel contentPanel;
    private JPanel menuPanel;
    private JLabel lblLogo;

    // Cache for loaded components
    private final Map<String, JPanel> componentPanels = new HashMap<>();
    private final Map<String, JButton> menuButtons = new HashMap<>();
    private CardLayout cardLayout;
    private String activeComponentClass;

    public AdminDashboard() {
        initComponents();
        loadUserPermissions();
    }

    private void initComponents() {
        setTitle("Bảng điều khiển");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        mainPanel = new JPanel(new MigLayout(
                "fill, insets 0",
                "[220!]0[grow]",
                "[grow]"));
        mainPanel.setBackground(CONTENT_BG);

        leftPanel = createLeftPanel();
        rightPanel = createRightPanel();

        mainPanel.add(leftPanel, "grow");
        mainPanel.add(rightPanel, "grow");

        add(mainPanel);
    }

    // ===== LEFT PANEL =====
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new MigLayout(
                "fill, insets 0, wrap 1",
                "[grow]",
                "[]3[]3[grow]push"));
        panel.setBackground(SIDEBAR_BG);
        panel.setMinimumSize(new Dimension(220, 0));
        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.BLACK));

        JPanel logoPanel = createLogoPanel();
        JPanel rolePanel = createRolePanel();
        JScrollPane menuScrollPane = createMenuScrollPane();
        JPanel logoutPanel = createLogoutPanel();

        panel.add(logoPanel, "grow, wrap, h 90!");
        panel.add(rolePanel, "grow, wrap");
        panel.add(menuScrollPane, "grow, wrap");
        panel.add(logoutPanel, "grow, aligny bottom");

        return panel;
    }

    private JPanel createLogoPanel() {
        JPanel panel = new JPanel(new MigLayout("fill, center", "[center]", "[center]"));
        panel.setBackground(SIDEBAR_BG);

        try {
            ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/Logo.png"));
            if (logoIcon.getIconWidth() > 0) {
                Image img = logoIcon.getImage().getScaledInstance(180, -1, Image.SCALE_SMOOTH);
                lblLogo = new JLabel(new ImageIcon(img));
            } else {
                lblLogo = new JLabel("🏥");
            }
        } catch (Exception e) {
            lblLogo = new JLabel("🏥");
        }
        lblLogo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.add(lblLogo, "center");

        lblLogo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showWelcomePanel();
            }
        });

        return panel;
    }

    private JPanel createRolePanel() {
        JPanel panel = new JPanel(new MigLayout("fill, center", "[center]", "[center]"));
        panel.setOpaque(false);

        String roleName = "Không xác định";
        if (SessionContext.getUser() != null) {
            int roleId = SessionContext.getUser().getRoleId();
            roleName = switch (roleId) {
                case 1 -> "Quản trị viên";
                case 2 -> "Bác sĩ";
                case 3 -> "Lễ tân";
                case 4 -> "Dược sĩ";
                default -> "Không xác định";
            };
        }

        JLabel lblRole = new JLabel(roleName);
        lblRole.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblRole.setForeground(TEXT_MAIN);
        lblRole.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(lblRole, "center");

        return panel;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 0", "[grow, fill]", "[]0[]"));
        panel.setOpaque(false);
        panel.setBackground(new Color(0, 0, 0, 0));
        return panel;
    }

    private JScrollPane createMenuScrollPane() {
        menuPanel = createMenuPanel();

        JScrollPane scrollPane = new JScrollPane(menuPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setOpaque(false);

        return scrollPane;
    }

    private JPanel createLogoutPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 10", "[grow]", "[]"));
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

    // ===== RIGHT PANEL =====
    private JLabel lblTitle;

    private JPanel createRightPanel() {

        JPanel panel = new JPanel(new MigLayout(
                "fill, insets 0",
                "[grow]",
                "[]0[grow]"));

        panel.setBackground(CONTENT_BG);

        // ===== TITLE =====
        lblTitle = new JLabel("Bảng điều khiển");
        lblTitle.setVisible(false);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 25));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 10));
        lblTitle.setForeground(TEXT_MAIN);
        lblTitle.setBackground(TITLE_BG);
        lblTitle.setOpaque(true);

        panel.add(lblTitle, "growx, wrap");

        // ===== CONTENT =====
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setOpaque(false);

        JPanel welcomePanel = createWelcomePanel();
        contentPanel.add(welcomePanel, "WELCOME");

        panel.add(contentPanel, "grow,push");

        cardLayout.show(contentPanel, "WELCOME");

        return panel;
    }

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new MigLayout("fill, center", "[center]", "[center]"));
        panel.setBackground(CONTENT_BG);

        JLabel lblWelcome = new JLabel(
                "<html><div style='text-align: center;'>Chào mừng đến với<br>Ứng dụng quản lý hồ sơ bệnh nhân</div></html>");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblWelcome.setForeground(LOGO_BG);
        lblWelcome.setHorizontalAlignment(SwingConstants.CENTER);

        String userName = SessionContext.getUser() != null ? SessionContext.getUser().getFullName() : "";
        JLabel lblGreeting = new JLabel(userName.isEmpty() ? "Chúc bạn một ngày làm việc hiệu quả!"
                : "Chúc bạn một ngày làm việc hiệu quả, " + userName + "!");
        lblGreeting.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblGreeting.setForeground(TEXT_MAIN);
        lblGreeting.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(lblWelcome, "wrap, center, gapbottom 20");
        panel.add(lblGreeting, "center");

        return panel;
    }

    // ===== LOAD USER PERMISSIONS =====
    private void loadUserPermissions() {
        menuPanel.removeAll();
        menuButtons.clear();

        List<Permission> perms = SessionContext.getPermissions()
                .stream()
                .filter(p -> p.getComponentClass() != null && !p.getComponentClass().trim().isEmpty())
                .sorted((p1, p2) -> Integer.compare(p1.getDisplayOrder(), p2.getDisplayOrder()))
                .collect(Collectors.toList());

        for (Permission p : perms) {
            menuPanel.add(createFunctionButton(p.getName(), p.getComponentClass()),
                    "growx, wrap, gapbottom 2, gapleft 0");
        }

        if (menuPanel.getComponentCount() == 0) {
            JLabel lblNoPermission = new JLabel("Bạn không có quyền truy cập chức năng nào");
            lblNoPermission.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lblNoPermission.setForeground(Color.RED);
            menuPanel.add(lblNoPermission, "center");
        }

        menuPanel.revalidate();
        menuPanel.repaint();
    }

    private JButton createFunctionButton(String text, String componentClass) {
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
                BorderFactory.createEmptyBorder(8, 0, 8, 12));
        Border hoverBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, LOGO_BG),
                BorderFactory.createEmptyBorder(8, 0, 8, 12));
        Border activeBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, LOGO_BG),
                BorderFactory.createEmptyBorder(8, 0, 8, 12));

        btn.setBorder(normalBorder);

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (componentClass.equals(activeComponentClass)) {
                    return;
                }
                btn.setBackground(SIDEBAR_HOVER);
                btn.setBorder(hoverBorder);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (componentClass.equals(activeComponentClass)) {
                    return;
                }
                btn.setBackground(SIDEBAR_BG);
                btn.setBorder(normalBorder);
            }
        });

        btn.addActionListener(e -> showComponentPanel(componentClass, text));
        menuButtons.put(componentClass, btn);
        return btn;
    }

    private void showComponentPanel(String componentClass, String title) {
        if (!canLeaveCurrentPanel(componentClass)) {
            return;
        }

        lblTitle.setVisible(true);
        lblTitle.setText("Trang " + title);

        JPanel panel = componentPanels.get(componentClass);

        if (panel == null) {
            panel = createComponentPanel(componentClass, title);
            componentPanels.put(componentClass, panel);
            contentPanel.add(panel, componentClass);
        }

        cardLayout.show(contentPanel, componentClass);
        setActiveMenuButton(componentClass);
        JPanel currentPanel = panel;
        javax.swing.SwingUtilities.invokeLater(() -> {
            currentPanel.revalidate();
            currentPanel.repaint();
            TableColumnUtils.applyStandardSizingRecursively(currentPanel);
            currentPanel.revalidate();
            currentPanel.repaint();
        });
    }

    private JPanel createComponentPanel(String componentClass, String title) {
        Exception lastException = null;

        for (String componentPackage : COMPONENT_PACKAGES) {
            try {
                String fullClassName = componentPackage + componentClass;
                Class<?> clazz = Class.forName(fullClassName);
                Object instance = clazz.getDeclaredConstructor().newInstance();

                if (instance instanceof JPanel panel) {
                    panel.setMinimumSize(new Dimension(0, 0));

                    JPanel hostPanel = new JPanel(new MigLayout("fill, insets 0", "[grow, fill]", "[grow, fill]")) {
                        @Override
                        public Dimension getPreferredSize() {
                            if (getParent() != null) {
                                Dimension parentSize = getParent().getSize();
                                if (parentSize.width > 0 && parentSize.height > 0) {
                                    return parentSize;
                                }
                            }
                            return super.getPreferredSize();
                        }
                    };
                    hostPanel.setOpaque(false);
                    hostPanel.setMinimumSize(new Dimension(0, 0));
                    hostPanel.add(panel, "grow, push");
                    return hostPanel;
                }

                throw new IllegalStateException("Component phải kế thừa JPanel");
            } catch (Exception e) {
                lastException = e;
            }
        }

        if (lastException != null) {
            System.err.println("=== REFLECTION ERROR for " + componentClass + " ===");
            lastException.printStackTrace();
            System.err.println("==========================================");
        }

        JPanel panel = new JPanel(new MigLayout("fill, insets 20", "[grow]", "[]10[]"));
        panel.setBackground(CONTENT_BG);
        JLabel lblError = new JLabel("Không tìm thấy màn hình '" + componentClass + "' - check console");
        lblError.setForeground(Color.RED);
        panel.add(lblError);
        return panel;
    }

    private void showWelcomePanel() {
        if (!canLeaveCurrentPanel("WELCOME")) {
            return;
        }

        lblTitle.setVisible(false);
        cardLayout.show(contentPanel, "WELCOME");
        setActiveMenuButton(null);
    }

    private void setActiveMenuButton(String componentClass) {
        activeComponentClass = componentClass;

        Border normalBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, new Color(0, 0, 0, 0)),
                BorderFactory.createEmptyBorder(8, 0, 8, 12));
        Border activeBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, LOGO_BG),
                BorderFactory.createEmptyBorder(8, 0, 8, 12));

        for (Map.Entry<String, JButton> entry : menuButtons.entrySet()) {
            boolean isActive = componentClass != null && componentClass.equals(entry.getKey());
            JButton button = entry.getValue();
            button.setBackground(isActive ? SIDEBAR_ACTIVE : SIDEBAR_BG);
            button.setBorder(isActive ? activeBorder : normalBorder);
        }
    }

    private boolean canLeaveCurrentPanel(String targetCard) {
        for (java.awt.Component component : contentPanel.getComponents()) {
            if (!component.isVisible()) {
                continue;
            }

            String currentCard = getComponentName(component);
            if (targetCard != null && targetCard.equals(currentCard)) {
                return true;
            }

            NavigationGuard guard = findNavigationGuard(component);
            if (guard != null) {
                return guard.canNavigateAway();
            }
            break;
        }
        return true;
    }

    private String getComponentName(java.awt.Component component) {
        for (java.util.Map.Entry<String, JPanel> entry : componentPanels.entrySet()) {
            if (entry.getValue() == component) {
                return entry.getKey();
            }
        }
        return "WELCOME";
    }

    private NavigationGuard findNavigationGuard(java.awt.Component component) {
        if (component instanceof NavigationGuard guard) {
            return guard;
        }
        if (component instanceof java.awt.Container container) {
            for (java.awt.Component child : container.getComponents()) {
                NavigationGuard guard = findNavigationGuard(child);
                if (guard != null) {
                    return guard;
                }
            }
        }
        return null;
    }

    private void handleLogout() {
        if (!canLeaveCurrentPanel(null)) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn đăng xuất?",
                "Xác nhận đăng xuất",
                JOptionPane.YES_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            SessionContext.clear();
            this.dispose();
            new com.mycompany.quanlyhosobenhnhan.GUI.Login.Login().setVisible(true);
        }
    }
}
