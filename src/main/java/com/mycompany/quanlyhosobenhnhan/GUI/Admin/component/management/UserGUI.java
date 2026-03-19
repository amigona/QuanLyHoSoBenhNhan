package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.auth.UserBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.UserDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.enums.UserStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class UserGUI extends DashboardContentPanel {

    private JTextField txtId, txtUsername, txtFullName, txtEmail;
    private JPasswordField txtPassword;

    private JComboBox<String> cbRole;
    private JComboBox<Object> cbStatus;

    private JTextField txtSearch;

    JButton btnAdd = new JButton("Thêm");
    JButton btnUpdate = new JButton("Sửa");
    JButton btnDelete = new JButton("Xóa");
    JButton btnRefresh = new JButton("Làm mới");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final UserBUS userBUS = new UserBUS();

    public UserGUI() {
        initUI();
        loadRoles();
        loadTable();
        setMode(FormMode.ADD);
    }

    private void initUI() {
        setLayout(new MigLayout(
                "fill, insets 10",
                "[grow][right]",
                "[][][grow]"));
        add(createFormPanel(), "cell 0 0, growx");
        add(createSearchPanel(), "cell 0 1, growx");
        add(createActionPanel(), "cell 1 0 1 2, aligny center");
        add(createTablePanel(), "cell 0 2 2 1, grow");

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                loadSelectedRow();
                setMode(FormMode.EDIT);
            }
        });
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx, insets 10, align center", "[right][grow, fill]"));
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin chi tiết"));

        txtId = new JTextField();
        txtId.setEditable(false);

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        txtFullName = new JTextField();
        txtEmail = new JTextField();

        cbRole = new JComboBox<>();
        cbStatus = new JComboBox<>();
        cbStatus.addItem("ALL");

        for (UserStatus s : UserStatus.values()) {
            cbStatus.addItem(s);
        }

        // ID
        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        // Username
        panel.add(new JLabel("Tên đăng nhập:"));
        panel.add(txtUsername, "growx");

        // Password
        panel.add(new JLabel("Mật khẩu:"));
        panel.add(txtPassword, "growx");

        // Full Name
        panel.add(new JLabel("Họ và tên:"));
        panel.add(txtFullName, "growx");

        // Email
        panel.add(new JLabel("Email:"));
        panel.add(txtEmail, "growx");

        // Role
        panel.add(new JLabel("Vai trò:"));
        panel.add(cbRole, "growx");

        // Status
        panel.add(new JLabel("Trạng thái:"));
        panel.add(cbStatus, "growx");

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 1, fillx, insets 10", "[grow]"));
        createTitle(panel, "Tương tác");

        panel.add(btnAdd, "growx");
        panel.add(btnUpdate, "growx");
        panel.add(btnDelete, "growx");
        panel.add(btnRefresh, "growx");

        btnAdd.addActionListener(e -> insert());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> delete());
        btnRefresh.addActionListener(e -> reset());

        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new MigLayout("insets 5", "[][grow][]"));
        createTitle(panel, "Tìm kiếm");

        txtSearch = new JTextField();
        JButton btnSearch = new JButton("Tìm kiếm");

        panel.add(new JLabel("Từ khóa:"));
        panel.add(txtSearch, "growx");
        panel.add(btnSearch);

        btnSearch.addActionListener(e -> search());

        // Enter key on txtSearch triggers search
        txtSearch.addActionListener(e -> search());

        return panel;

    }

    private JScrollPane createTablePanel() {
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Tên đăng nhập", "Họ và tên", "Email", "Vai trò", "Trạng thái" }, 0);

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);

        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách tài khoản"));
        return scroll;
    }

    private void createTitle(JPanel panel, String title) {
        panel.setBorder(BorderFactory.createTitledBorder(title));
    }

    private void loadTable() {
        loadTable(userBUS.getAllDTO());
    }

    private void loadTable(List<UserDTO> list) {
        tableModel.setRowCount(0);

        for (UserDTO u : list) {
            tableModel.addRow(new Object[] {
                    u.getId(),
                    u.getUsername(),
                    u.getFullName(),
                    u.getEmail(),
                    u.getRoleCode(),
                    u.getStatus()
            });
        }

        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private void loadRoles() {

        cbRole.removeAllItems();
        cbRole.addItem("Tất cả");

        List<Role> roles = userBUS.getAllRoles();

        for (Role r : roles) {
            cbRole.addItem(r.getCode());
        }
    }

    private User getFormData() {
        try {
            String password = new String(txtPassword.getPassword());
            User u = new User();

            if (!txtId.getText().isEmpty()) {
                u.setId(Integer.parseInt(txtId.getText()));
            }

            u.setUsername(txtUsername.getText());
            if (mode == FormMode.ADD || !password.isEmpty()) {
                u.setPasswordHash(new String(txtPassword.getPassword()));
            }

            u.setFullName(txtFullName.getText());
            u.setEmail(txtEmail.getText());

            u.setRoleId(userBUS.getRoleIdByCode((String) cbRole.getSelectedItem()));
            u.setStatus((UserStatus) cbStatus.getSelectedItem());

            return u;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void insert() {

        User u = getFormData();
        if (u == null)
            return;

        try {
            if (userBUS.insert(u)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void update() {
        User u = getFormData();
        if (mode != FormMode.EDIT)
            return;
        if (u == null)
            return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận cập nhật người dùng '" + u.getUsername() + "' (ID: " + u.getId() + ")?",
                "Xác nhận cập nhật",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (userBUS.update(u)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void delete() {
        if (mode != FormMode.EDIT)
            return;
        if (txtId.getText().isEmpty())
            return;

        int id = Integer.parseInt(txtId.getText());
        String username = txtUsername.getText();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận xóa người dùng '" + username + "' (ID: " + id + ")?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (userBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim();
        String roleCode = (String) cbRole.getSelectedItem();
        Object selectedStatus = cbStatus.getSelectedItem();
        UserStatus status = null;

        if ("Tất cả".equals(roleCode))
            roleCode = null;

        if (selectedStatus instanceof UserStatus userStatus) {
            status = userStatus;
        }

        List<UserDTO> list = userBUS.searchDTO(keyword, roleCode, status);

        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;

        txtId.setText(table.getValueAt(row, 0).toString());
        txtUsername.setText(table.getValueAt(row, 1).toString());
        txtFullName.setText(table.getValueAt(row, 2).toString());
        txtEmail.setText(table.getValueAt(row, 3).toString());

        cbRole.setSelectedItem(table.getValueAt(row, 4));
        cbStatus.setSelectedItem(table.getValueAt(row, 5));

        txtPassword.setText("");
    }

    private void reset() {
        txtId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtFullName.setText("");
        txtEmail.setText("");

        cbRole.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        txtSearch.setText("");

        table.clearSelection();
        loadTable();
    }

    private void setMode(FormMode newMode) {
        this.mode = newMode;

        switch (mode) {
            case ADD -> {
                txtId.setEditable(false);
                txtUsername.setEditable(true);

                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
            }

            case EDIT -> {
                txtId.setEditable(false);
                txtUsername.setEditable(false);

                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            }
        }
    }

}
