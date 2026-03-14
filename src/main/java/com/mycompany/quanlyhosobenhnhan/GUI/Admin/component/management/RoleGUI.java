package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import com.mycompany.quanlyhosobenhnhan.BUS.auth.RoleBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class RoleGUI extends JPanel {

    private JTextField txtId, txtCode, txtName, txtDescription;
    private JTable table;
    private DefaultTableModel tableModel;
    private final RoleBUS roleBUS = new RoleBUS();

    public RoleGUI() {
        initUI();
        loadTable();
    }

    private void initUI() {
        setLayout(new MigLayout("fill"));

        // ===== FORM =====
        JPanel formPanel = new JPanel(new MigLayout("wrap 2", "[right][grow,fill]"));

        formPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        txtId.setEditable(false);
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

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new MigLayout("insets 0, gap 10", "[]10[]10[]10[]"));

        JButton btnAdd = new JButton("Thêm");
        JButton btnUpdate = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnFind = new JButton("Tìm ID");
        JButton btnClear = new JButton("Làm mới");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnFind);
        buttonPanel.add(btnClear);

        add(buttonPanel, "cell 0 1, center");

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Code", "Name", "Description" }, 0);
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, "cell 0 2, grow");

        // ===== EVENTS =====
        btnAdd.addActionListener(e -> addRole());
        btnUpdate.addActionListener(e -> updateRole());
        btnDelete.addActionListener(e -> deleteRole());
        btnFind.addActionListener(e -> findRole());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        List<Role> roles = roleBUS.getAll();
        for (Role r : roles) {
            tableModel.addRow(new Object[] {
                    r.getId(),
                    r.getCode(),
                    r.getName(),
                    r.getDescription()
            });
        }
    }

    private Role getFormData() {
        try {
            Role role = new Role();
            if (!txtId.getText().trim().isEmpty()) {
                role.setId(Integer.parseInt(txtId.getText()));
            }
            role.setCode(txtCode.getText().trim());
            role.setName(txtName.getText().trim());
            role.setDescription(txtDescription.getText().trim());
            return role;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void addRole() {
        try {
            Role role = getFormData();
            if (role != null && roleBUS.add(role)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateRole() {
        try {
            Role role = getFormData();
            if (role != null && roleBUS.update(role)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteRole() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Chọn role cần xóa");
                return;
            }
            int id = Integer.parseInt(txtId.getText());
            if (roleBUS.delete(id)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void findRole() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nhập ID");
                return;
            }
            int id = Integer.parseInt(txtId.getText());
            Role role = roleBUS.getById(id);
            if (role != null) {
                txtCode.setText(role.getCode());
                txtName.setText(role.getName());
                txtDescription.setText(role.getDescription());
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtCode.setText("");
        txtName.setText("");
        txtDescription.setText("");
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtCode.setText(tableModel.getValueAt(row, 1).toString());
            txtName.setText(tableModel.getValueAt(row, 2).toString());
            txtDescription.setText(tableModel.getValueAt(row, 3).toString());
        }
    }
}
