package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class DoctorGUI extends JPanel {

    private JTextField txtId, txtUserId, txtSpecializationId, txtLicenseNumber;
    private JComboBox<String> cbStatus;

    private JTable table;
    private DefaultTableModel tableModel;
    private final DoctorBUS doctorBUS = new DoctorBUS();

    public DoctorGUI() {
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

        formPanel.add(new JLabel("User ID:"));
        txtUserId = new JTextField();
        formPanel.add(txtUserId);

        formPanel.add(new JLabel("Specialization ID:"));
        txtSpecializationId = new JTextField();
        formPanel.add(txtSpecializationId);

        formPanel.add(new JLabel("License Number:"));
        txtLicenseNumber = new JTextField();
        formPanel.add(txtLicenseNumber);

        formPanel.add(new JLabel("Status:"));
        cbStatus = new JComboBox<>(new String[] { "1", "0" });
        formPanel.add(cbStatus);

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
                new String[] { "ID", "User ID", "Specialization ID", "License", "Status" }, 0);
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, "cell 0 2, grow");

        // ===== EVENTS =====
        btnAdd.addActionListener(e -> addDoctor());
        btnUpdate.addActionListener(e -> updateDoctor());
        btnDelete.addActionListener(e -> deleteDoctor());
        btnFind.addActionListener(e -> findDoctor());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        List<Doctor> doctors = doctorBUS.getAll();
        for (Doctor d : doctors) {
            tableModel.addRow(new Object[] {
                    d.getId(),
                    d.getUserId(),
                    d.getSpecializationId(),
                    d.getLicenseNumber(),
                    d.getStatus()
            });
        }
    }

    private Doctor getFormData() {
        try {
            Doctor doctor = new Doctor();
            if (!txtId.getText().trim().isEmpty()) {
                doctor.setId(Integer.parseInt(txtId.getText()));
            }
            doctor.setUserId(Integer.parseInt(txtUserId.getText()));
            doctor.setSpecializationId(Integer.parseInt(txtSpecializationId.getText()));
            doctor.setLicenseNumber(txtLicenseNumber.getText().trim());
            doctor.setStatus((DoctorStatus) cbStatus.getSelectedItem());
            return doctor;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void addDoctor() {
        try {
            Doctor doctor = getFormData();
            if (doctor != null && doctorBUS.add(doctor)) {
                JOptionPane.showMessageDialog(this, "Thêm bác sĩ thành công");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateDoctor() {
        try {
            Doctor doctor = getFormData();
            if (doctor != null && doctorBUS.update(doctor)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteDoctor() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Chọn bác sĩ cần xóa");
                return;
            }
            int id = Integer.parseInt(txtId.getText());
            if (doctorBUS.delete(id)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void findDoctor() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nhập ID");
                return;
            }
            int id = Integer.parseInt(txtId.getText());
            Doctor doctor = doctorBUS.getById(id);
            if (doctor != null) {
                txtUserId.setText(String.valueOf(doctor.getUserId()));
                txtSpecializationId.setText(String.valueOf(doctor.getSpecializationId()));
                txtLicenseNumber.setText(doctor.getLicenseNumber());
                cbStatus.setSelectedItem(String.valueOf(doctor.getStatus()));
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtUserId.setText("");
        txtSpecializationId.setText("");
        txtLicenseNumber.setText("");
        cbStatus.setSelectedIndex(0);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtUserId.setText(tableModel.getValueAt(row, 1).toString());
            txtSpecializationId.setText(tableModel.getValueAt(row, 2).toString());
            txtLicenseNumber.setText(tableModel.getValueAt(row, 3).toString());
            cbStatus.setSelectedItem(tableModel.getValueAt(row, 4));
        }
    }
}
