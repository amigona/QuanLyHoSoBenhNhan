package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import com.mycompany.quanlyhosobenhnhan.BUS.patient.PatientBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class PatientGUI extends JPanel {

    private JTextField txtId, txtFullName, txtDob, txtEmail, txtPhone, txtAddress;
    private JComboBox<Integer> cbGender;
    private JComboBox<PatientStatus> cbStatus;

    private JTable table;
    private DefaultTableModel tableModel;

    private final PatientBUS patientBUS = new PatientBUS();

    public PatientGUI() {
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

        formPanel.add(new JLabel("Họ tên:"));
        txtFullName = new JTextField();
        formPanel.add(txtFullName);

        formPanel.add(new JLabel("Ngày sinh (dd-MM-yyyy):"));
        txtDob = new JTextField();
        formPanel.add(txtDob);

        formPanel.add(new JLabel("Giới tính:"));
        cbGender = new JComboBox<>(new Integer[] { 0, 1 });
        formPanel.add(cbGender);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Điện thoại:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Địa chỉ:"));
        txtAddress = new JTextField();
        formPanel.add(txtAddress);

        formPanel.add(new JLabel("Trạng thái:"));
        cbStatus = new JComboBox<>(PatientStatus.values());
        formPanel.add(cbStatus);

        add(formPanel, "cell 0 0, grow");

        // ===== BUTTONS =====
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
                new String[] { "ID", "Họ tên", "Ngày sinh", "Giới tính", "Email", "Điện thoại", "Địa chỉ",
                        "Trạng thái" },
                0);

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);

        add(scroll, "cell 0 2, grow");

        // ===== ACTIONS =====
        btnAdd.addActionListener(e -> addPatient());
        btnUpdate.addActionListener(e -> updatePatient());
        btnDelete.addActionListener(e -> deletePatient());
        btnFindId.addActionListener(e -> findPatient());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }

    private void loadTable() {
        tableModel.setRowCount(0);

        List<Patient> list = patientBUS.getAllPatients();

        for (Patient p : list) {
            tableModel.addRow(new Object[] {
                    p.getId(),
                    p.getFullName(),
                    p.getDateOfBirth(),
                    p.getGender(),
                    p.getEmail(),
                    p.getPhone(),
                    p.getAddress(),
                    p.getStatus()
            });
        }
    }

    private Patient getFormData() {
        try {
            Patient p = new Patient();

            if (!txtId.getText().trim().isEmpty()) {
                p.setId(Integer.parseInt(txtId.getText()));
            }

            p.setFullName(txtFullName.getText().trim());
            p.setEmail(txtEmail.getText().trim());
            p.setPhone(txtPhone.getText().trim());
            p.setAddress(txtAddress.getText().trim());
            p.setGender((Integer) cbGender.getSelectedItem());
            p.setStatus((PatientStatus) cbStatus.getSelectedItem());

            return p;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void addPatient() {
        try {
            Patient p = getFormData();

            if (p != null && patientBUS.addPatient(p)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updatePatient() {
        try {
            Patient p = getFormData();

            if (p != null && patientBUS.updatePatient(p)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deletePatient() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn bệnh nhân");
                return;
            }

            int id = Integer.parseInt(txtId.getText());

            if (patientBUS.deletePatient(id)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void findPatient() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập ID");
                return;
            }

            int id = Integer.parseInt(txtId.getText());

            Patient p = patientBUS.getPatientById(id);

            if (p != null) {
                txtFullName.setText(p.getFullName());
                txtEmail.setText(p.getEmail());
                txtPhone.setText(p.getPhone());
                txtAddress.setText(p.getAddress());
                cbGender.setSelectedItem(p.getGender());
                cbStatus.setSelectedItem(p.getStatus());
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtFullName.setText("");
        txtDob.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtAddress.setText("");
        cbGender.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();

        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtFullName.setText(tableModel.getValueAt(row, 1).toString());
            txtDob.setText(tableModel.getValueAt(row, 2).toString());
            cbGender.setSelectedItem(tableModel.getValueAt(row, 3));
            txtEmail.setText(tableModel.getValueAt(row, 4).toString());
            txtPhone.setText(tableModel.getValueAt(row, 5).toString());
            txtAddress.setText(tableModel.getValueAt(row, 6).toString());
            cbStatus.setSelectedItem(tableModel.getValueAt(row, 7));
        }
    }
}
