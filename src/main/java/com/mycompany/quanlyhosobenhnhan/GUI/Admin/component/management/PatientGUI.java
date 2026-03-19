package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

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
import com.mycompany.quanlyhosobenhnhan.DTO.PatientDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.enums.Gender;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class PatientGUI extends DashboardContentPanel {

    private JTextField txtId, txtFullName, txtDob, txtEmail, txtPhone, txtAddress;
    private JComboBox<Object> cbGender;
    private JComboBox<Object> cbStatus;
    private JTextField txtSearch;

    JButton btnAdd = new JButton("Thêm");
    JButton btnUpdate = new JButton("Sửa");
    JButton btnDelete = new JButton("Xóa");
    JButton btnRefresh = new JButton("Làm mới");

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
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin chi tiết"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtFullName = new JTextField();
        txtDob = new JTextField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();
        txtAddress = new JTextField();
        cbGender = new JComboBox<>();
        cbStatus = new JComboBox<>();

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
        JButton btnSearch = new JButton("Tìm kiếm");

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
        for (Gender gender : Gender.values()) {
            cbGender.addItem(gender);
        }

        cbStatus.removeAllItems();
        cbStatus.addItem("ALL");
        for (PatientStatus s : PatientStatus.values()) {
            cbStatus.addItem(s);
        }
    }

    private void loadTable() {
        loadTable(patientBUS.getAllDTO());
    }

    private void loadTable(List<PatientDTO> list) {
        tableModel.setRowCount(0);
        for (PatientDTO p : list) {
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

        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private Patient getFormData() {
        try {
            Patient p = new Patient();
            if (!txtId.getText().isEmpty()) {
                p.setId(Integer.parseInt(txtId.getText()));
            }
            p.setFullName(txtFullName.getText());

            String dobStr = txtDob.getText().trim();
            if (!dobStr.isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                p.setDateOfBirth(LocalDate.parse(dobStr, formatter));
            }

            p.setGender((Gender) cbGender.getSelectedItem());

            p.setEmail(txtEmail.getText());
            p.setPhone(txtPhone.getText());
            p.setAddress(txtAddress.getText());
            p.setStatus((PatientStatus) cbStatus.getSelectedItem());

            return p;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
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
        }
    }

    private void update() {
        Patient p = getFormData();
        if (mode != FormMode.EDIT)
            return;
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
                reset();
            }
        } catch (ValidationException ex) {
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
        String keyword = txtSearch.getText().trim();
        Object selectedGender = cbGender.getSelectedItem();
        Object selectedStatus = cbStatus.getSelectedItem();
        Gender gender = null;
        PatientStatus status = null;

        if (selectedGender instanceof Gender patientGender) {
            gender = patientGender;
        }

        if (selectedStatus instanceof PatientStatus patientStatus) {
            status = patientStatus;
        }

        List<PatientDTO> list = patientBUS.searchDTO(keyword, gender, status);
        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;
        txtId.setText(table.getValueAt(row, 0).toString());
        txtFullName.setText(table.getValueAt(row, 1).toString());

        String dobDisplay = table.getValueAt(row, 2).toString();
        if (!dobDisplay.isEmpty()) {
            txtDob.setText(dobDisplay);
        } else {
            txtDob.setText("");
        }

        cbGender.setSelectedItem(table.getValueAt(row, 3));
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
                txtFullName.setEditable(true);
                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            }
        }
    }
}
