package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import net.miginfocom.swing.MigLayout;

import com.mycompany.quanlyhosobenhnhan.BUS.patient.PatientBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.PatientDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import java.time.LocalDate;

public class PatientGUI extends JPanel {

    private JTextField txtId, txtFullName, txtDob, txtEmail, txtPhone, txtAddress;
    private JComboBox cbGender, cbStatus;
    private JTextField txtSearch;

    JButton btnAdd = new JButton("Add");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    JButton btnRefresh = new JButton("Refresh");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final PatientBUS patientBUS = new PatientBUS();

    public PatientGUI() {
        initUI();
        loadCombos();
        loadTable();
        setMode(FormMode.ADD);
    }

    private void initUI() {
        setLayout(new MigLayout("fill, insets 10", "[grow][right]", "[][][grow]"));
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
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin bệnh nhân"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtFullName = new JTextField();
        txtDob = new JTextField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();
        txtAddress = new JTextField();
        cbGender = new JComboBox();
        cbStatus = new JComboBox();

        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        panel.add(new JLabel("Họ tên:"));
        panel.add(txtFullName, "growx");

        panel.add(new JLabel("Ngày sinh (yyyy-MM-dd):"));
        panel.add(txtDob, "growx");

        panel.add(new JLabel("Giới tính:"));
        panel.add(cbGender, "growx");

        panel.add(new JLabel("Email:"));
        panel.add(txtEmail, "growx");

        panel.add(new JLabel("Điện thoại:"));
        panel.add(txtPhone, "growx");

        panel.add(new JLabel("Địa chỉ:"));
        panel.add(txtAddress, "growx");

        panel.add(new JLabel("Trạng thái:"));
        panel.add(cbStatus, "growx");

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 1, fillx, insets 10", "[grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Tương tác"));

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
        panel.setBorder(BorderFactory.createTitledBorder("Tìm kiếm"));

        txtSearch = new JTextField();
        JButton btnSearch = new JButton("Find");

        panel.add(new JLabel("Từ khóa:"));
        panel.add(txtSearch, "growx");
        panel.add(btnSearch);

        btnSearch.addActionListener(e -> search());

        txtSearch.addActionListener(e -> search());

        return panel;

    }

    private JScrollPane createTablePanel() {
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Họ tên", "Ngày sinh", "Giới tính", "Email", "Điện thoại", "Địa chỉ",
                        "Trạng thái" },
                0);
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách bệnh nhân"));
        return scroll;
    }

    private void loadCombos() {
        cbGender.removeAllItems();
        cbGender.addItem("ALL");
        cbGender.addItem("Nam");
        cbGender.addItem("Nữ");

        cbStatus.removeAllItems();
        cbStatus.addItem("ALL");
        for (PatientStatus s : PatientStatus.values()) {
            cbStatus.addItem(s);
        }
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        List<PatientDTO> list = patientBUS.getAllDTO();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (PatientDTO p : list) {
            tableModel.addRow(new Object[] {
                    p.getId(),
                    p.getFullName(),
                    p.getDateOfBirth() != null ? sdf.format(java.sql.Date.valueOf(p.getDateOfBirth())) : "",
                    p.getGender() == 0 ? "Nam" : "Nữ",
                    p.getEmail(),
                    p.getPhone(),
                    p.getAddress(),
                    p.getStatus()
            });
        }
    }

    private void loadTable(List<PatientDTO> list) {
        tableModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (PatientDTO p : list) {
            tableModel.addRow(new Object[] {
                    p.getId(),
                    p.getFullName(),
                    p.getDateOfBirth() != null ? sdf.format(java.sql.Date.valueOf(p.getDateOfBirth())) : "",
                    p.getGender() == 0 ? "Nam" : "Nữ",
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
            if (!txtId.getText().isEmpty()) {
                p.setId(Integer.parseInt(txtId.getText()));
            }
            p.setFullName(txtFullName.getText());
            if (!txtDob.getText().isEmpty()) {
                p.setDateOfBirth(LocalDate.parse(txtDob.getText()));
            }
            String genderStr = (String) cbGender.getSelectedItem();
            p.setGender("Nam".equals(genderStr) ? 0 : 1);
            p.setEmail(txtEmail.getText());
            p.setPhone(txtPhone.getText());
            p.setAddress(txtAddress.getText());
            Object statusObj = cbStatus.getSelectedItem();
            p.setStatus(statusObj instanceof PatientStatus ? (PatientStatus) statusObj : null);
            return p;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ: " + e.getMessage());
            return null;
        }
    }

    private void insert() {
        Patient p = getFormData();
        if (p == null)
            return;
        try {
            if (patientBUS.addPatient(p)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                reset();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void update() {
        if (mode != FormMode.EDIT)
            return;
        Patient p = getFormData();
        if (p == null)
            return;
        try {
            if (patientBUS.updatePatient(p)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void delete() {
        if (mode != FormMode.EDIT || txtId.getText().isEmpty())
            return;
        int id = Integer.parseInt(txtId.getText());
        if (patientBUS.deletePatient(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().toLowerCase();
        Object statusObj = cbStatus.getSelectedItem();
        PatientStatus status = statusObj instanceof PatientStatus ? (PatientStatus) statusObj : null;
        List<PatientDTO> list = patientBUS.searchDTO(keyword, status);
        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;
        txtId.setText(table.getValueAt(row, 0).toString());
        txtFullName.setText(table.getValueAt(row, 1).toString());
        txtDob.setText(table.getValueAt(row, 2).toString());
        String genderDisplay = table.getValueAt(row, 3).toString();
        if ("Nam".equals(genderDisplay)) {
            cbGender.setSelectedIndex(2);
        } else if ("Nữ".equals(genderDisplay)) {
            cbGender.setSelectedIndex(3);
        } else {
            cbGender.setSelectedIndex(0);
        }
        txtEmail.setText(table.getValueAt(row, 4).toString());
        txtPhone.setText(table.getValueAt(row, 5).toString());
        txtAddress.setText(table.getValueAt(row, 6).toString());
        cbStatus.setSelectedItem(table.getValueAt(row, 7));
    }

    private void reset() {
        txtId.setText("");
        txtFullName.setText("");
        txtDob.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtAddress.setText("");
        cbGender.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        txtSearch.setText("");
        table.clearSelection();
        loadTable();
    }

    private void setMode(FormMode newMode) {
        mode = newMode;
        switch (mode) {
            case ADD:
                txtId.setEditable(false);
                txtFullName.setEditable(true);
                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
                break;
            case EDIT:
                txtId.setEditable(false);
                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
                break;
        }
    }
}
