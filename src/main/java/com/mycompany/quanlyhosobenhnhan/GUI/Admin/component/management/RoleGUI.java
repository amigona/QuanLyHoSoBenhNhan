package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import com.mycompany.quanlyhosobenhnhan.BUS.auth.RoleBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class RoleGUI extends JPanel {

    private final RoleBUS roleBUS = new RoleBUS();

    private FormMode mode = FormMode.ADD;

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField searchField;

    private JTextField txtId;
    private JTextField txtCode;
    private JTextField txtName;
    private JTextField txtDescription;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnSearch;

    public RoleGUI() {

        initUI();
        loadTable();
        setMode(FormMode.ADD);
    }

    private void initUI() {

        setLayout(new MigLayout(
                "fill, insets 10",
                "[grow][150!]",
                "[]10[grow]"));

        txtId = new JTextField();
        txtCode = new JTextField();
        txtName = new JTextField();
        txtDescription = new JTextField();

        txtId.setEditable(false);

        JPanel formPanel = new JPanel(new MigLayout(
                "fillx, insets 10",
                "[right][grow,fill][right][grow,fill]",
                "[]10[]"));

        formPanel.setBorder(BorderFactory.createTitledBorder("Role detail"));

        formPanel.add(new JLabel("ID"));
        formPanel.add(txtId);

        formPanel.add(new JLabel("Code"));
        formPanel.add(txtCode, "wrap");

        formPanel.add(new JLabel("Name"));
        formPanel.add(txtName);

        formPanel.add(new JLabel("Description"));
        formPanel.add(txtDescription);

        add(formPanel, "cell 0 0, growx");

        JPanel actionPanel = new JPanel(new MigLayout(
                "fillx, insets 10",
                "[grow]",
                "[]10[]10[]10[]5[]10[]10[]"));

        actionPanel.setBorder(BorderFactory.createTitledBorder("Action"));

        btnAdd = new JButton("ADD");
        btnEdit = new JButton("EDIT");
        btnDelete = new JButton("DELETE");
        btnRefresh = new JButton("REFRESH");

        searchField = new JTextField();
        btnSearch = new JButton("Search");

        actionPanel.add(btnAdd, "growx, wrap");
        actionPanel.add(btnEdit, "growx, wrap");
        actionPanel.add(btnDelete, "growx, wrap");
        actionPanel.add(btnRefresh, "growx, wrap");

        actionPanel.add(new JLabel("Search"), "gaptop 15, wrap");
        actionPanel.add(searchField, "growx, wrap");
        actionPanel.add(btnSearch, "growx, wrap");

        add(actionPanel, "cell 1 0, grow");

        tableModel = new DefaultTableModel(
                new String[] { "ID", "Code", "Name", "Description" },
                0);

        table = new JTable(tableModel);
        table.setRowHeight(28);

        add(new JScrollPane(table), "cell 0 1, span 2, grow");

        btnAdd.addActionListener(e -> addRole());
        btnEdit.addActionListener(e -> editRole());
        btnDelete.addActionListener(e -> deleteRole());

        btnRefresh.addActionListener(e -> {
            loadTable();
            clearDetail();
            setMode(FormMode.ADD);
        });

        btnSearch.addActionListener(e -> searchTable(searchField.getText()));

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                loadSelectedRow();
                setMode(FormMode.EDIT);
            }

        });
    }

    private void setMode(FormMode newMode) {

        this.mode = newMode;

        boolean editable = (mode == FormMode.ADD || mode == FormMode.EDIT);

        txtCode.setEditable(editable);
        txtName.setEditable(editable);
        txtDescription.setEditable(editable);

        if (mode == FormMode.ADD) {

            btnAdd.setEnabled(true);
            btnEdit.setEnabled(false);
            btnDelete.setEnabled(false);

        } else {

            btnAdd.setEnabled(false);
            btnEdit.setEnabled(true);
            btnDelete.setEnabled(true);

        }
    }

    private void loadTable() {

        tableModel.setRowCount(0);

        List<Role> roles = roleBUS.getAllRoles();

        for (Role r : roles) {

            tableModel.addRow(new Object[] {
                    r.getId(),
                    r.getCode(),
                    r.getName(),
                    r.getDescription()
            });
        }
    }

    private void searchTable(String keyword) {

        tableModel.setRowCount(0);

        for (Role r : roleBUS.getAllRoles()) {

            if (keyword.isEmpty()
                    || r.getCode().toLowerCase().contains(keyword.toLowerCase())
                    || r.getName().toLowerCase().contains(keyword.toLowerCase())) {

                tableModel.addRow(new Object[] {
                        r.getId(),
                        r.getCode(),
                        r.getName(),
                        r.getDescription()
                });
            }
        }
    }

    private void loadSelectedRow() {

        int row = table.getSelectedRow();

        if (row < 0)
            return;

        txtId.setText(tableModel.getValueAt(row, 0).toString());
        txtCode.setText(tableModel.getValueAt(row, 1).toString());
        txtName.setText(tableModel.getValueAt(row, 2).toString());
        txtDescription.setText(tableModel.getValueAt(row, 3).toString());
    }

    private void clearDetail() {

        txtId.setText("");
        txtCode.setText("");
        txtName.setText("");
        txtDescription.setText("");
    }

    private void addRole() {

        try {

            Role role = new Role();

            role.setCode(txtCode.getText().trim());
            role.setName(txtName.getText().trim());
            role.setDescription(txtDescription.getText().trim());

            if (roleBUS.addRole(role)) {

                JOptionPane.showMessageDialog(this, "Add role thành công");

                loadTable();
                clearDetail();
                setMode(FormMode.ADD);
            }

        } catch (ValidationException ex) {

            JOptionPane.showMessageDialog(this, String.join("\n", ex.getErrors()));

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void editRole() {

        int row = table.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn role để edit");
            return;
        }

        try {

            Role role = new Role();

            role.setId(Integer.parseInt(txtId.getText()));
            role.setCode(txtCode.getText().trim());
            role.setName(txtName.getText().trim());
            role.setDescription(txtDescription.getText().trim());

            if (roleBUS.updateRole(role)) {

                JOptionPane.showMessageDialog(this, "Update thành công");
                loadTable();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteRole() {

        int row = table.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn role");
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xóa role?",
                "Confirm",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {

            if (roleBUS.deleteRole(id)) {

                JOptionPane.showMessageDialog(this, "Xóa thành công");

                loadTable();
                clearDetail();
                setMode(FormMode.ADD);
            }
        }
    }
}