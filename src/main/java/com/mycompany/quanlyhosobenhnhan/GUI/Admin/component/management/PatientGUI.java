package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.patient.PatientBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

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

        panel.add(new JLabel("Ngày sinh (dd/MM/yyyy):"));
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
        // Gender - exact RoleGUI style (no ALL)
        cbGender.removeAllItems();
        cbGender.addItem("Nam");
        cbGender.addItem("Nữ");

        // Status - exact RoleGUI (enum values only, no ALL)
        cbStatus.removeAllItems();
        for (PatientStatus s : PatientStatus.values()) {
            cbStatus.addItem(s);
        }
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        List<Patient> list = patientBUS.getAll();
        SimpleDateFormat sdfOutput = new SimpleDateFormat("dd/MM/yyyy");
        for (Patient p : list) {
            String dobDisplay = p.getDateOfBirth() != null ? sdfOutput.format(java.sql.Date.valueOf(p.getDateOfBirth()))
                    : "";
            tableModel.addRow(new Object[] {
                    p.getId(),
                    p.getFullName(),
                    dobDisplay,
                    p.getGender() == 0 ? "Nam" : "Nữ",
                    p.getEmail(),
                    p.getPhone(),
                    p.getAddress(),
                    p.getStatus()
            });
        }
    }

    private void loadTable(List<Patient> list) {
        tableModel.setRowCount(0);
        SimpleDateFormat sdfOutput = new SimpleDateFormat("dd/MM/yyyy");
        for (Patient p : list) {
            String dobDisplay = p.getDateOfBirth() != null ? sdfOutput.format(java.sql.Date.valueOf(p.getDateOfBirth()))
                    : "";
            tableModel.addRow(new Object[] {
                    p.getId(),
                    p.getFullName(),
                    dobDisplay,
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
            p.setFullName(txtFullName.getText().trim());

            // Parse dd/MM/yyyy
            String dobStr = txtDob.getText().trim();
            if (!dobStr.isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                p.setDateOfBirth(LocalDate.parse(dobStr, formatter));
            }

            String genderStr = (String) cbGender.getSelectedItem();
            p.setGender("Nam".equals(genderStr) ? 0 : 1);

            p.setEmail(txtEmail.getText().trim());
            p.setPhone(txtPhone.getText().trim());
            p.setAddress(txtAddress.getText().trim());
            p.setStatus((PatientStatus) cbStatus.getSelectedItem());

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
            if (patientBUS.insert(p)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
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
        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận cập nhật bệnh nhân '" + p.getFullName() + "' (ID: " + p.getId() + ")?",
                "Xác nhận cập nhật",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (patientBUS.update(p)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void delete() {
        if (mode != FormMode.EDIT || txtId.getText().isEmpty())
            return;
        int id = Integer.parseInt(txtId.getText());
        String fullName = txtFullName.getText();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận xóa bệnh nhân '" + fullName + "' (ID: " + id + ")?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        if (patientBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim().toLowerCase();
        PatientStatus status = (PatientStatus) cbStatus.getSelectedItem();
        List<Patient> list = patientBUS.search(keyword, status);
        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;
        txtId.setText(table.getValueAt(row, 0).toString());
        txtFullName.setText(table.getValueAt(row, 1).toString());

        // Format LocalDate to dd/MM/yyyy for input
        String dobDisplay = table.getValueAt(row, 2).toString();
        SimpleDateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
        if (!dobDisplay.isEmpty()) {
            try {
                java.util.Date utilDate = inputFormat.parse(dobDisplay);
                txtDob.setText(dobDisplay);
            } catch (Exception e) {
                txtDob.setText("");
            }
        } else {
            txtDob.setText("");
        }

        String genderDisplay = table.getValueAt(row, 3).toString();
        cbGender.setSelectedItem(genderDisplay);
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
        this.mode = newMode;
        switch (mode) {
            case ADD -> {
                txtId.setEditable(false);
                txtFullName.setEditable(true);
                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
            }
            case EDIT -> {
                txtId.setEditable(false);
                txtFullName.setEditable(false);
                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            }
        }
    }
}
