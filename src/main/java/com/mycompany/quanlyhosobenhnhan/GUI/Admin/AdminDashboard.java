/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.quanlyhosobenhnhan.GUI.Admin;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

/**
 *
 * @author phamq
 */
public class AdminDashboard extends JFrame {

    private JPanel contentPanel;
    // ===== THEME COLOR =====
    private static final Color SIDEBAR_BG = new Color(195, 230, 255, 255);
    private static final Color SIDEBAR_HOVER = new Color(138, 191, 248);
    private static final Color CONTENT_BG = new Color(231, 237, 246);
    private static final Color TOPBAR_BG = new Color(255, 255, 255, 255);
    private static final Color TEXT_MAIN = new Color(44, 44, 44);

    public AdminDashboard() {
        initUI();
    }

    private Color lerp(Color c1, Color c2, float t) {
        t = Math.max(0, Math.min(1, t));
        int r = (int) (c1.getRed()   + (c2.getRed()   - c1.getRed())   * t);
        int g = (int) (c1.getGreen() + (c2.getGreen() - c1.getGreen()) * t);
        int b = (int) (c1.getBlue()  + (c2.getBlue()  - c1.getBlue())  * t);
        return new Color(r, g, b);
    }



    private void initUI() {
        setTitle("Admin");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Layout tổng
        setLayout(new MigLayout(
                "insets 0",
                "[160!][grow]",
                "[grow]"
        ));

        // Sidebar
        JPanel sideBar = createSideBar();

        // Top bar
        JPanel topBar = createTopBar();


        // Content
        contentPanel = new JPanel(
                new MigLayout("insets 0, fill", "[grow]", "[grow]")
        );
        contentPanel.setBackground(CONTENT_BG);
        contentPanel.setOpaque(true);

        JPanel mainContent = new JPanel(new MigLayout("insets 16, fill", "[grow]", "[grow]"));
        mainContent.setBackground(CONTENT_BG);
        mainContent.setOpaque(true);

        contentPanel.add(mainContent, "grow");

        JPanel rightPanel = new JPanel(
                new MigLayout("insets 0, fill")
        );
        rightPanel.setBackground(CONTENT_BG);
        rightPanel.setOpaque(true);

        rightPanel.add(topBar, "growx, dock north");
        rightPanel.add(contentPanel, "grow, dock center");

        add(sideBar, "spany 2, grow, push");   // sidebar bên trái
        add(rightPanel, "grow"); // phần bên phải

    }

    // ===== TOP BAR =====
    private JPanel createTopBar() {
        JPanel panel = new JPanel(new MigLayout(
                "insets 15, fillx",
                "[grow][pref][pref][pref][pref][pref]",
                "[pref]"
        ));
        panel.setBackground(TOPBAR_BG);
        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 0, Color.GRAY));
        panel.add(new JLabel(), "growx");
        JPanel searchWrapper = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(245, 245, 245));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
            }
        };

        searchWrapper.setOpaque(false);
        searchWrapper.setPreferredSize(new Dimension(170, 36));
        searchWrapper.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 8));


        JTextField search = new JTextField();
        search.setBorder(null);
        search.setOpaque(false);
        search.setText("Tìm kiếm...");
        search.setForeground(Color.GRAY);

        JLabel icon = new JLabel("🔍");
        icon.setForeground(Color.GRAY);
        icon.setCursor(new Cursor(Cursor.HAND_CURSOR));
        icon.setToolTipText("Tìm kiếm");

        JLabel lblBell = new JLabel("🔔");
        lblBell.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblBell.setFont(new Font("",Font.PLAIN, 16));
        lblBell.setForeground(Color.GRAY);

        JLabel lblLogout = new JLabel("🚪");
        lblLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblLogout.setFont(new Font("",Font.PLAIN, 16));
        lblLogout.setForeground(Color.GRAY);

        // Dấu gạch đứng |
        JLabel lblSeparator = new JLabel("|");
        lblSeparator.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblSeparator.setForeground(Color.GRAY);

        JLabel title = new JLabel("ADMIN");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_MAIN);

        panel.add(searchWrapper, "aligny center, gapright 10"); // Tìm kiếm
        panel.add(lblBell,       "aligny center, gapright 10"); // 🔔
        panel.add(lblLogout,     "aligny center, gapright 10");
        panel.add(lblSeparator,  "aligny center, gapright 10"); // |
        panel.add(title,         "aligny center");              // ADMIN
        // ADMIN


        icon.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String keyword = search.getText().trim();

                if (!keyword.isEmpty() && !keyword.equals("Tìm kiếm...")) {
                    System.out.println("Đang tìm: " + keyword);
                    // 👉 GỌI HÀM TÌM KIẾM Ở ĐÂY
                    // timKiem(keyword);
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                icon.setForeground(Color.BLACK);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                icon.setForeground(Color.GRAY);
            }
        });


        searchWrapper.add(search, BorderLayout.CENTER);
        searchWrapper.add(icon, BorderLayout.EAST);

        search.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (search.getText().equals("Tìm kiếm...")) {
                    search.setText("");
                    search.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (search.getText().isEmpty()) {
                    search.setText("Tìm kiếm...");
                    search.setForeground(Color.GRAY);
                }
            }
        });
        search.addActionListener(e -> {
            String keyword = search.getText().trim();
            if (!keyword.isEmpty() && !keyword.equals("Tìm kiếm...")) {
                System.out.println("Đang tìm: " + keyword);
                // timKiem(keyword);
            }
        });

        lblBell.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                lblBell.setForeground(Color.BLACK);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblBell.setForeground(Color.GRAY);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("Click chuông thông báo");
                // mở popup / menu thông báo ở đây
            }
        });

        lblLogout.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                lblLogout.setForeground(Color.RED);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblLogout.setForeground(Color.GRAY);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("Đăng xuất");
                // xử lý logout ở đây
            }
        });

        return panel;
    }

    // ===== SIDEBAR =====
    private JPanel createSideBar() {
        JPanel panel = new JPanel(new MigLayout(
                "insets 0, wrap 1",
                "[grow]",
                ""
        ));

        panel.setBackground(SIDEBAR_BG);
        panel.setMinimumSize(new Dimension(180, 0));
        panel.add(createLogoPanel(), "grow, wrap");
        panel.add(createMenuButton("Quản lý kho thuốc"), "growx");
        panel.add(createMenuButton("Quản lý khoa"), "growx");
        panel.add(createMenuButton("Quản lý bác sĩ"), "growx");
        panel.add(createMenuButton("Quản lý bệnh nhân"), "growx");
        panel.add(createMenuButton("Quản lý hồ sơ bệnh án"), "growx");
        panel.add(createMenuButton("Quản lý lịch hẹn"), "growx");
        panel.add(createMenuButton("Quản lý nhân viên"), "growx");
        panel.add(createMenuButton("Quản lý tài khoản"), "growx");
        panel.add(createMenuButton("Quản lý hóa đơn"), "growx");
        panel.add(createMenuButton("Quản lý dịch vụ"), "growx");
        return panel;
    }

    private JButton createMenuButton(String text) {

        JButton btn = new JButton(text);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setPreferredSize(new Dimension(160, 48));
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btn.setBackground(SIDEBAR_BG);
        btn.setForeground(TEXT_MAIN);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Border normalBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, new Color(0,0,0,0)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        );

        Border hoverBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 3, 0, new Color(33,150,243)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        );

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
        return btn;
    }

    private JPanel createLogoPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 1", "[grow]", "[]10[]"));
        panel.setOpaque(false);

        URL url = getClass().getResource("/icon/logo1.png");
        if (url == null) {
            System.err.println("❌ Không tìm thấy logo: /icon/logo1.png");
            return panel;
        }

        ImageIcon icon = new ImageIcon(url);
        Image img = icon.getImage().getScaledInstance(130, 122, Image.SCALE_SMOOTH);

        JLabel logo = new JLabel(new ImageIcon(img));
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("Go Dashboard");
                // showDashboardPanel();
            }
        });
        panel.add(logo, "align center");
        return panel;
    }



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */

    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents

/**    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 400, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 300, Short.MAX_VALUE));

        pack();
    }// </editor-fold>//GEN-END:initComponents   **/

    /**
     * @param args the command line arguments
     */


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboard().setVisible(true));
    }
}

        /* Set the Nimbus look and feel */
        // <editor-fold defaultstate="collapsed" desc=" Look and feel setting code
        // (optional) ">
        /*
         * If Nimbus (introduced in Java SE 6) is not available, stay with the default
         * look and feel.
         * For details see
         * http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
         */

/**
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AdminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        }
        // </editor-fold>
        // </editor-fold>
**/

        /* Create and display the form */
/**
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
**/