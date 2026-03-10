package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import com.mycompany.quanlyhosobenhnhan.BUS.auth.RoleBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class RoleGUI extends JFrame {

    private JTextField txtId, txtCode, txtName, txtDescription;

    private JTable table;
    private DefaultTableModel tableModel;

    private final RoleBUS roleBUS = new RoleBUS();

    public RoleGUI() {
        initUI();
        loadTable();
    }

    private void initUI() {

        setTitle("Role Management");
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

        formPanel.add(new JLabel("Code:"));
        txtCode = new JTextField();
        formPanel.add(txtCode);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Description:"));
        txtDescription = new JTextField();
        formPanel.add(txtDescription);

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
                new String[]{"ID", "Code", "Name", "Description"},
                0
        );

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);

        add(scroll, "cell 0 2, grow");

        // ===== ACTION =====
        btnAdd.addActionListener(e -> addRole());
        btnUpdate.addActionListener(e -> updateRole());
        btnDelete.addActionListener(e -> deleteRole());
        btnFindId.addActionListener(e -> findRole());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }

    // ===== LOAD TABLE =====
    private void loadTable() {

        tableModel.setRowCount(0);

        List<Role> list = roleBUS.getAllRoles();

        for (Role r : list) {

            tableModel.addRow(new Object[]{
                    r.getId(),
                    r.getCode(),
                    r.getName(),
                    r.getDescription()
            });
        }
    }

    // ===== GET FORM DATA =====
    private Role getFormData() {

        try {

            Role r = new Role();

            if (!txtId.getText().trim().isEmpty()) {
                r.setId(Integer.parseInt(txtId.getText()));
            }

            r.setCode(txtCode.getText().trim());
            r.setName(txtName.getText().trim());
            r.setDescription(txtDescription.getText().trim());

            return r;

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Invalid input data");

            return null;
        }
    }

    // ===== ADD =====
    private void addRole() {

        try {

            Role r = getFormData();

            if (r != null && roleBUS.addRole(r)) {

                JOptionPane.showMessageDialog(this, "Added successfully");

                loadTable();

                clearForm();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== UPDATE =====
    private void updateRole() {

        try {

            Role r = getFormData();

            if (r != null && roleBUS.updateRole(r)) {

                JOptionPane.showMessageDialog(this, "Updated successfully");

                loadTable();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== DELETE =====
    private void deleteRole() {

        try {

            if (txtId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please select a role");

                return;
            }

            int id = Integer.parseInt(txtId.getText());

            if (roleBUS.deleteRole(id)) {

                JOptionPane.showMessageDialog(this, "Deleted successfully");

                loadTable();

                clearForm();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== FIND =====
    private void findRole() {

        try {

            if (txtId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please enter ID");

                return;
            }

            int id = Integer.parseInt(txtId.getText());

            Role r = roleBUS.getRoleById(id);

            if (r != null) {

                txtCode.setText(r.getCode());
                txtName.setText(r.getName());
                txtDescription.setText(r.getDescription());

            } else {

                JOptionPane.showMessageDialog(this, "Role not found");

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ===== CLEAR =====
    private void clearForm() {

        txtId.setText("");
        txtCode.setText("");
        txtName.setText("");
        txtDescription.setText("");
    }

    // ===== LOAD ROW =====
    private void loadSelectedRow() {

        int row = table.getSelectedRow();

        if (row >= 0) {

            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtCode.setText(tableModel.getValueAt(row, 1).toString());
            txtName.setText(tableModel.getValueAt(row, 2).toString());
            txtDescription.setText(tableModel.getValueAt(row, 3).toString());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new RoleGUI().setVisible(true)
        );
    }
}