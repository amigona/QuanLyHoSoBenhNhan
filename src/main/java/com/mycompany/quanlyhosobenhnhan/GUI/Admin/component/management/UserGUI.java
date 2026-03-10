package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import com.mycompany.quanlyhosobenhnhan.BUS.auth.UserBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.enums.UserStatus;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class UserGUI extends JFrame {

    private JTextField txtId, txtUsername, txtPassword, txtFullName, txtEmail, txtRoleId;
    private JComboBox<UserStatus> cbStatus;

    private JTable table;
    private DefaultTableModel tableModel;

    private final UserBUS userBUS = new UserBUS();

    public UserGUI() {
        initUI();
        loadTable();
    }

    private void initUI() {

        setTitle("User Management");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new MigLayout(
                "fill",
                "[grow]",
                "[][][]"
        ));

        // ===== FORM =====
        JPanel formPanel = new JPanel(
                new MigLayout("wrap 2", "[right][grow,fill]")
        );

        formPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        formPanel.add(txtUsername);

        formPanel.add(new JLabel("Password:"));
        txtPassword = new JTextField();
        formPanel.add(txtPassword);

        formPanel.add(new JLabel("Full Name:"));
        txtFullName = new JTextField();
        formPanel.add(txtFullName);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Role ID:"));
        txtRoleId = new JTextField();
        formPanel.add(txtRoleId);

        formPanel.add(new JLabel("Status:"));
        cbStatus = new JComboBox<>(UserStatus.values());
        formPanel.add(cbStatus);

        add(formPanel, "cell 0 0, grow");

        // ===== BUTTON =====
        JPanel buttonPanel = new JPanel(
                new MigLayout("insets 0, gap 10", "[]10[]10[]10[]"));

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnFindId = new JButton("Find ID");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnFindId);
        buttonPanel.add(btnClear);

        add(buttonPanel, "cell 0 1, center");

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Username", "Full Name", "Email", "Role ID", "Status"},
                0
        );

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);

        add(scroll, "cell 0 2, grow");

        // ===== ACTION =====
        btnAdd.addActionListener(e -> addUser());
        btnUpdate.addActionListener(e -> updateUser());
        btnDelete.addActionListener(e -> deleteUser());
        btnFindId.addActionListener(e -> findUser());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }

    // ===== LOAD TABLE =====
    private void loadTable() {

        tableModel.setRowCount(0);

        List<User> list = userBUS.getAllUsers();

        for (User u : list) {

            tableModel.addRow(new Object[]{
                    u.getId(),
                    u.getUsername(),
                    u.getFullName(),
                    u.getEmail(),
                    u.getRoleId(),
                    u.getStatus() != null ? u.getStatus().name() : ""
            });

        }
    }

    // ===== GET FORM DATA =====
    private User getFormData() {

        try {

            User u = new User();

            if (!txtId.getText().trim().isEmpty()) {
                u.setId(Integer.parseInt(txtId.getText()));
            }

            u.setUsername(txtUsername.getText().trim());
            u.setPasswordHash(txtPassword.getText().trim());
            u.setFullName(txtFullName.getText().trim());
            u.setEmail(txtEmail.getText().trim());
            u.setRoleId(Integer.parseInt(txtRoleId.getText().trim()));
            u.setStatus((UserStatus) cbStatus.getSelectedItem());

            return u;

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Invalid input data");

            return null;
        }
    }

    // ===== ADD =====
    private void addUser() {

        try {

            User u = getFormData();

            if (u != null && userBUS.addUser(u)) {

                JOptionPane.showMessageDialog(this, "Added successfully");

                loadTable();

                clearForm();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== UPDATE =====
    private void updateUser() {

        try {

            User u = getFormData();

            if (u != null && userBUS.updateUser(u)) {

                JOptionPane.showMessageDialog(this, "Updated successfully");

                loadTable();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== DELETE =====
    private void deleteUser() {

        try {

            if (txtId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please select a user");

                return;
            }

            int id = Integer.parseInt(txtId.getText());

            if (userBUS.deleteUser(id)) {

                JOptionPane.showMessageDialog(this, "Deleted successfully");

                loadTable();

                clearForm();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== FIND =====
    private void findUser() {

        try {

            if (txtId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please enter ID");

                return;
            }

            int id = Integer.parseInt(txtId.getText());

            User u = userBUS.getUserById(id);

            if (u != null) {

                txtUsername.setText(u.getUsername());
                txtPassword.setText(u.getPasswordHash());
                txtFullName.setText(u.getFullName());
                txtEmail.setText(u.getEmail());
                txtRoleId.setText(String.valueOf(u.getRoleId()));

                cbStatus.setSelectedItem(u.getStatus());

            } else {

                JOptionPane.showMessageDialog(this, "User not found");

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== CLEAR =====
    private void clearForm() {

        txtId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtFullName.setText("");
        txtEmail.setText("");
        txtRoleId.setText("");

        cbStatus.setSelectedIndex(0);
    }

    // ===== LOAD ROW =====
    private void loadSelectedRow() {

        int row = table.getSelectedRow();

        if (row >= 0) {

            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtUsername.setText(tableModel.getValueAt(row, 1).toString());
            txtFullName.setText(tableModel.getValueAt(row, 2).toString());
            txtEmail.setText(tableModel.getValueAt(row, 3).toString());
            txtRoleId.setText(tableModel.getValueAt(row, 4).toString());

            cbStatus.setSelectedItem(
                    UserStatus.valueOf(
                            tableModel.getValueAt(row, 5).toString()
                    )
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new UserGUI().setVisible(true)
        );
    }
}