package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class DoctorGUI extends JPanel {

    private final DoctorBUS doctorBUS = new DoctorBUS();

    private FormMode mode = FormMode.ADD;

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField searchField;

    private JTextField txtId;
    private JTextField txtUserId;
    private JTextField txtSpecializationId;
    private JTextField txtLicenseNumber;

    private JComboBox<DoctorStatus> cbStatus;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnRefresh;

    public DoctorGUI() {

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
        txtUserId = new JTextField();
        txtSpecializationId = new JTextField();
        txtLicenseNumber = new JTextField();

        txtId.setEditable(false);

        cbStatus = new JComboBox<>(DoctorStatus.values());

        JPanel formPanel = new JPanel(new MigLayout(
                "fillx, insets 10",
                "[right][grow,fill][right][grow,fill]",
                "[]10[]"));

        formPanel.setBorder(BorderFactory.createTitledBorder("Doctor Detail"));

        formPanel.add(new JLabel("ID"));
        formPanel.add(txtId);

        formPanel.add(new JLabel("User ID"));
        formPanel.add(txtUserId, "wrap");

        formPanel.add(new JLabel("Specialization ID"));
        formPanel.add(txtSpecializationId);

        formPanel.add(new JLabel("Status"));
        formPanel.add(cbStatus, "wrap");

        formPanel.add(new JLabel("License"));
        formPanel.add(txtLicenseNumber);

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
                new String[] { "ID", "UserID", "Specialization", "License", "Status" },
                0);

        table = new JTable(tableModel);
        table.setRowHeight(28);

        add(new JScrollPane(table), "cell 0 1, span 2, grow");

        btnAdd.addActionListener(e -> addDoctor());
        btnEdit.addActionListener(e -> editDoctor());
        btnDelete.addActionListener(e -> deleteDoctor());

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

        txtUserId.setEditable(editable);
        txtSpecializationId.setEditable(editable);
        txtLicenseNumber.setEditable(editable);
        cbStatus.setEnabled(editable);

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

        List<Doctor> doctors = doctorBUS.getAllDoctors();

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

    private void searchTable(String keyword) {

        tableModel.setRowCount(0);

        for (Doctor d : doctorBUS.getAllDoctors()) {

            if (keyword.isEmpty()
                    || d.getLicenseNumber().toLowerCase().contains(keyword.toLowerCase())) {

                tableModel.addRow(new Object[] {
                        d.getId(),
                        d.getUserId(),
                        d.getSpecializationId(),
                        d.getLicenseNumber(),
                        d.getStatus()
                });
            }
        }
    }

    private Doctor getFormData() {

        try {

            Doctor doctor = new Doctor();

            if (!txtId.getText().isEmpty())
                doctor.setId(Integer.parseInt(txtId.getText()));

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

            if (doctor != null && doctorBUS.addDoctor(doctor)) {

                JOptionPane.showMessageDialog(this, "Add doctor thành công");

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

    private void editDoctor() {

        try {

            Doctor doctor = getFormData();

            if (doctor != null && doctorBUS.updateDoctor(doctor)) {

                JOptionPane.showMessageDialog(this, "Update thành công");
                loadTable();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteDoctor() {

        int row = table.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn doctor");
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xóa doctor?",
                "Confirm",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {

            if (doctorBUS.deleteDoctor(id)) {

                JOptionPane.showMessageDialog(this, "Xóa thành công");

                loadTable();
                clearDetail();
                setMode(FormMode.ADD);
            }
        }
    }

    private void clearDetail() {

        txtId.setText("");
        txtUserId.setText("");
        txtSpecializationId.setText("");
        txtLicenseNumber.setText("");

        cbStatus.setSelectedIndex(0);
    }

    private void loadSelectedRow() {

        int row = table.getSelectedRow();

        if (row < 0)
            return;

        txtId.setText(tableModel.getValueAt(row, 0).toString());
        txtUserId.setText(tableModel.getValueAt(row, 1).toString());
        txtSpecializationId.setText(tableModel.getValueAt(row, 2).toString());
        txtLicenseNumber.setText(tableModel.getValueAt(row, 3).toString());

        cbStatus.setSelectedItem(tableModel.getValueAt(row, 4));
    }
}