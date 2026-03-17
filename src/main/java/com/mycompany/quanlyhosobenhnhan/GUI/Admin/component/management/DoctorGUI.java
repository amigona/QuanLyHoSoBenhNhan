package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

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

import com.mycompany.quanlyhosobenhnhan.BUS.auth.UserBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.DepartmentBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.SpecializationBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.DoctorDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.SpecializationDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.UserDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class DoctorGUI extends JPanel {

    private JTextField txtId, txtLicense;
    private JComboBox cbStatus;
    private JComboBox cbUser;
    private JComboBox cbDepartment;
    private JComboBox cbSpecialization;
    private JTextField txtSearch;

    JButton btnAdd = new JButton("Add");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    JButton btnRefresh = new JButton("Refresh");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final DoctorBUS doctorBUS = new DoctorBUS();
    private final UserBUS userBUS = new UserBUS();
    private final DepartmentBUS departmentBUS = new DepartmentBUS();
    private final SpecializationBUS specializationBUS = new SpecializationBUS();

    public DoctorGUI() {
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
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin bác sĩ"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtLicense = new JTextField();
        cbUser = new JComboBox();
        cbDepartment = new JComboBox();
        cbSpecialization = new JComboBox();
        cbStatus = new JComboBox();

        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        panel.add(new JLabel("User:"));
        panel.add(cbUser, "growx");

        panel.add(new JLabel("Phòng ban:"));
        panel.add(cbDepartment, "growx");

        panel.add(new JLabel("Chuyên khoa:"));
        panel.add(cbSpecialization, "growx");

        panel.add(new JLabel("License:"));
        panel.add(txtLicense, "growx");

        panel.add(new JLabel("Status:"));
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

        // Enter key on txtSearch triggers search
        txtSearch.addActionListener(e -> search());

        return panel;

    }

    private JScrollPane createTablePanel() {
        tableModel = new DefaultTableModel(
                new String[] { "ID", "User", "Department", "Specialization", "License", "Status" }, 0);
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách bác sĩ"));
        return scroll;
    }

    private void loadCombos() {
        // User
        cbUser.removeAllItems();
        List<UserDTO> users = userBUS.getAllDTO();
        for (UserDTO u : users) {
            cbUser.addItem(u.getUsername() + " (" + u.getFullName() + ")");
        }
        // Department
        cbDepartment.removeAllItems();
        List<Department> depts = departmentBUS.getAll();
        for (Department dept : depts) {
            cbDepartment.addItem(dept.getCode() + " - " + dept.getName());
        }
        // Specialization
        cbSpecialization.removeAllItems();
        List<SpecializationDTO> specs = specializationBUS.getAllDTO();
        for (SpecializationDTO s : specs) {
            cbSpecialization.addItem(s.getName());
        }
        // Status
        cbStatus.removeAllItems();
        for (DoctorStatus s : DoctorStatus.values()) {
            cbStatus.addItem(s.name());
        }
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        List<DoctorDTO> list = doctorBUS.getAllDTO();
        for (DoctorDTO d : list) {
            tableModel.addRow(new Object[] {
                    d.getId(),
                    d.getUsername(),
                    d.getDepartmentName(),
                    d.getSpecializationName(),
                    d.getLicenseNumber(),
                    d.getStatus()
            });
        }
    }

    private void loadTable(List<DoctorDTO> list) {
        tableModel.setRowCount(0);
        for (DoctorDTO d : list) {
            tableModel.addRow(new Object[] {
                    d.getId(),
                    d.getUsername(),
                    d.getDepartmentName(),
                    d.getSpecializationName(),
                    d.getLicenseNumber(),
                    d.getStatus()
            });
        }
    }

    private Doctor getFormData() {
        try {
            Doctor d = new Doctor();
            if (!txtId.getText().isEmpty()) {
                d.setId(Integer.parseInt(txtId.getText()));
            }
            d.setUserId(userBUS.getRoleIdByCode((String) cbUser.getSelectedItem())); // adapt
            d.setSpecializationId(specializationBUS.getIdByCode((String) cbSpecialization.getSelectedItem()));
            d.setLicenseNumber(txtLicense.getText());
            d.setStatus(DoctorStatus.valueOf((String) cbStatus.getSelectedItem()));
            return d;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void insert() {
        Doctor d = getFormData();
        if (d == null)
            return;
        try {
            if (doctorBUS.insert(d)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void update() {
        if (mode != FormMode.EDIT)
            return;
        Doctor d = getFormData();
        if (d == null)
            return;
        try {
            if (doctorBUS.update(d)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void delete() {
        if (mode != FormMode.EDIT || txtId.getText().isEmpty())
            return;
        int id = Integer.parseInt(txtId.getText());
        if (doctorBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().toLowerCase();
        DoctorStatus status = cbStatus.getSelectedIndex() > 0
                ? DoctorStatus.valueOf((String) cbStatus.getSelectedItem())
                : null;
        List<DoctorDTO> list = doctorBUS.searchDTO(keyword, status);
        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;
        txtId.setText(table.getValueAt(row, 0).toString());
        txtLicense.setText(table.getValueAt(row, 4).toString());
        cbStatus.setSelectedItem(table.getValueAt(row, 5).toString());
        // Set combos approximate
        cbUser.setSelectedItem(table.getValueAt(row, 1).toString());
        // cbDepartment.setSelectedItem(table.getValueAt(row, 2).toString());
        cbSpecialization.setSelectedItem(table.getValueAt(row, 3).toString());
    }

    private void reset() {
        txtId.setText("");
        txtLicense.setText("");
        cbUser.setSelectedIndex(0);
        cbDepartment.setSelectedIndex(0);
        cbSpecialization.setSelectedIndex(0);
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
                txtLicense.setEditable(true);
                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
                break;
            case EDIT:
                txtId.setEditable(false);
                txtLicense.setEditable(false);
                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
                break;
        }
    }
}
