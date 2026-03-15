package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DepartmentBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class DepartmentGUI extends JPanel {

    private JTextField txtId, txtCode, txtName, txtDescription;
    private JComboBox<DepartmentStatus> cbStatus;

    private JTable table;
    private DefaultTableModel tableModel;

    private final DepartmentBUS departmentBUS = new DepartmentBUS();

    public DepartmentGUI() {
        initUI();
        loadTable();
    }

    private void initUI() {
        setLayout(new MigLayout("fill"));

        // ===== FORM =====
        JPanel formPanel = new JPanel(new MigLayout("wrap 2", "[right][grow,fill]"));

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

        formPanel.add(new JLabel("Status:"));
        cbStatus = new JComboBox<>(DepartmentStatus.values());
        formPanel.add(cbStatus);

        add(formPanel, "cell 0 0, grow");

        // ===== BUTTON =====
        JPanel buttonPanel = new JPanel(new MigLayout("insets 0, gap 10", "[]10[]10[]10[]"));

        JButton btnAdd = new JButton("Thêm");
        JButton btnUpdate = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnFindId = new JButton("Tìm ID");
        JButton btnClear = new JButton("Làm mới");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnFindId);
        buttonPanel.add(btnClear);

        add(buttonPanel, "cell 0 1, center");

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Code", "Name", "Description", "Status" },
                0);

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);

        add(scroll, "cell 0 2, grow");

        // ===== ACTION =====
        btnAdd.addActionListener(e -> addDepartment());
        btnUpdate.addActionListener(e -> updateDepartment());
        btnDelete.addActionListener(e -> deleteDepartment());
        btnFindId.addActionListener(e -> findDepartment());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }

    private void loadTable() {
        tableModel.setRowCount(0);

        List<Department> list = departmentBUS.getAll();

        for (Department d : list) {
            tableModel.addRow(new Object[] {
                    d.getId(),
                    d.getCode(),
                    d.getName(),
                    d.getDescription(),
                    d.getStatus()
            });
        }
    }

    private Department getFormData() {
        try {
            Department d = new Department();

            if (!txtId.getText().trim().isEmpty()) {
                d.setId(Integer.parseInt(txtId.getText()));
            }

            d.setCode(txtCode.getText().trim());
            d.setName(txtName.getText().trim());
            d.setDescription(txtDescription.getText().trim());
            d.setStatus((DepartmentStatus) cbStatus.getSelectedItem());

            return d;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void addDepartment() {
        try {
            Department d = getFormData();

            if (d != null && departmentBUS.add(d)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateDepartment() {
        try {
            Department d = getFormData();

            if (d != null && departmentBUS.update(d)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteDepartment() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn khoa");
                return;
            }

            int id = Integer.parseInt(txtId.getText());

            if (departmentBUS.delete(id)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void findDepartment() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập ID");
                return;
            }

            int id = Integer.parseInt(txtId.getText());

            Department d = departmentBUS.getById(id);

            if (d != null) {
                txtCode.setText(d.getCode());
                txtName.setText(d.getName());
                txtDescription.setText(d.getDescription());
                cbStatus.setSelectedItem(d.getStatus());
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
        cbStatus.setSelectedIndex(0);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();

        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtCode.setText(tableModel.getValueAt(row, 1).toString());
            txtName.setText(tableModel.getValueAt(row, 2).toString());
            txtDescription.setText(tableModel.getValueAt(row, 3).toString());
            cbStatus.setSelectedItem(tableModel.getValueAt(row, 4));
        }
    }
}
