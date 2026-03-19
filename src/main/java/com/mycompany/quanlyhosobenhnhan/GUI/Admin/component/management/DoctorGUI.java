package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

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
import com.mycompany.quanlyhosobenhnhan.DTO.DepartmentDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.DoctorDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.SpecializationDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.UserDTO;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class DoctorGUI extends DashboardContentPanel {

    private JTextField txtId, txtLicense;
    private JComboBox<Object> cbStatus;
    private JComboBox<String> cbUser;
    private JComboBox<String> cbDepartment;
    private JComboBox<String> cbSpecialization;
    private JTextField txtSearch;

    JButton btnAdd = new JButton("Thêm");
    JButton btnUpdate = new JButton("Sửa");
    JButton btnDelete = new JButton("Xóa");
    JButton btnRefresh = new JButton("Làm mới");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final Map<String, Integer> userMap = new LinkedHashMap<>();
    private final Map<String, Integer> specializationMap = new LinkedHashMap<>();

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
        cbUser = new JComboBox<>();
        cbDepartment = new JComboBox<>();
        cbSpecialization = new JComboBox<>();
        cbStatus = new JComboBox<>();

        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        panel.add(new JLabel("Người dùng:"));
        panel.add(cbUser, "growx");

        panel.add(new JLabel("Khoa:"));
        panel.add(cbDepartment, "growx");

        panel.add(new JLabel("Chuyên khoa:"));
        panel.add(cbSpecialization, "growx");

        panel.add(new JLabel("Số giấy phép:"));
        panel.add(txtLicense, "growx");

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

        // Enter key on txtSearch triggers search
        txtSearch.addActionListener(e -> search());

        return panel;

    }

    private JScrollPane createTablePanel() {
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Người dùng", "Khoa", "Chuyên khoa", "Số giấy phép", "Trạng thái" }, 0);
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách bác sĩ"));
        return scroll;
    }

    private void loadCombos() {
        loadUsers();
        loadDepartments();
        loadSpecializations(null);
        loadStatuses();
    }

    private void loadUsers() {
        cbUser.removeAllItems();
        userMap.clear();
        cbUser.addItem("ALL");
        List<UserDTO> users = userBUS.getAllDTO();
        for (UserDTO u : users) {
            String display = u.getUsername() + " (" + u.getFullName() + ")";
            cbUser.addItem(display);
            userMap.put(display, u.getId());
        }
    }

    private void loadDepartments() {
        cbDepartment.removeAllItems();
        cbDepartment.addItem("ALL");
        List<DepartmentDTO> departments = departmentBUS.getAllDTO();
        for (DepartmentDTO department : departments) {
            cbDepartment.addItem(department.getCode() + " - " + department.getName());
        }
        cbDepartment.addActionListener(e -> {
            Object selected = cbDepartment.getSelectedItem();
            String departmentCode = null;
            if (selected instanceof String selectedValue && !"ALL".equals(selectedValue) && selectedValue.contains(" - ")) {
                departmentCode = selectedValue.split(" - ", 2)[0];
            }
            loadSpecializations(departmentCode);
        });
    }

    private void loadSpecializations(String departmentCode) {
        cbSpecialization.removeAllItems();
        specializationMap.clear();
        cbSpecialization.addItem("ALL");
        List<SpecializationDTO> specs = specializationBUS.getAllDTO();
        for (SpecializationDTO s : specs) {
            if (departmentCode == null || departmentCode.equals(s.getDepartmentCode())) {
                String display = s.getCode() + " - " + s.getName();
                cbSpecialization.addItem(display);
                specializationMap.put(display, s.getId());
            }
        }
    }

    private void loadStatuses() {
        cbStatus.removeAllItems();
        cbStatus.addItem("ALL");
        for (DoctorStatus s : DoctorStatus.values()) {
            cbStatus.addItem(s);
        }
    }

    private void loadTable() {
        loadTable(doctorBUS.getAllDTO());
    }

    private void loadTable(List<DoctorDTO> list) {
        tableModel.setRowCount(0);
        for (DoctorDTO d : list) {
            tableModel.addRow(new Object[] {
                    d.getId(),
                    d.getUserDisplayName(),
                    d.getDepartmentCode() + " - " + d.getDepartmentName(),
                    d.getSpecializationCode() + " - " + d.getSpecializationName(),
                    d.getLicenseNumber(),
                    d.getStatus()
            });
        }
        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private Doctor getFormData() {
        try {
            Doctor d = new Doctor();
            if (!txtId.getText().isEmpty()) {
                d.setId(Integer.parseInt(txtId.getText()));
            }
            String userDisplay = (String) cbUser.getSelectedItem();
            String specializationDisplay = (String) cbSpecialization.getSelectedItem();
            d.setUserId(userDisplay != null ? userMap.getOrDefault(userDisplay, 0) : 0);
            d.setSpecializationId(specializationDisplay != null ? specializationMap.getOrDefault(specializationDisplay, 0) : 0);
            d.setLicenseNumber(txtLicense.getText());
            d.setStatus((DoctorStatus) cbStatus.getSelectedItem());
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
        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận cập nhật bác sĩ với license '" + d.getLicenseNumber() + "' (ID: " + d.getId() + ")?",
                "Xác nhận cập nhật",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (doctorBUS.update(d)) {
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
        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận xóa bác sĩ có ID: " + id + "?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        if (doctorBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim();
        String userDisplay = (String) cbUser.getSelectedItem();
        String departmentDisplay = (String) cbDepartment.getSelectedItem();
        String specializationDisplay = (String) cbSpecialization.getSelectedItem();
        Object selectedStatus = cbStatus.getSelectedItem();

        Integer userId = null;
        String departmentCode = null;
        Integer specializationId = null;
        DoctorStatus status = null;

        if (userDisplay != null && !"ALL".equals(userDisplay)) {
            userId = userMap.get(userDisplay);
        }

        if (departmentDisplay != null && !"ALL".equals(departmentDisplay) && departmentDisplay.contains(" - ")) {
            departmentCode = departmentDisplay.split(" - ", 2)[0];
        }

        if (specializationDisplay != null && !"ALL".equals(specializationDisplay)) {
            specializationId = specializationMap.get(specializationDisplay);
        }

        if (selectedStatus instanceof DoctorStatus doctorStatus) {
            status = doctorStatus;
        }
        List<DoctorDTO> list = doctorBUS.searchDTO(keyword, userId, departmentCode, specializationId, status);
        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;
        txtId.setText(table.getValueAt(row, 0).toString());
        txtLicense.setText(table.getValueAt(row, 4).toString());
        cbStatus.setSelectedItem(table.getValueAt(row, 5));
        cbUser.setSelectedItem(table.getValueAt(row, 1).toString());
        cbDepartment.setSelectedItem(table.getValueAt(row, 2));
        cbSpecialization.setSelectedItem(table.getValueAt(row, 3).toString());
    }

    private void reset() {
        txtId.setText("");
        txtLicense.setText("");
        if (cbUser.getItemCount() > 0) {
            cbUser.setSelectedIndex(0);
        }
        cbDepartment.setSelectedIndex(0);
        if (cbSpecialization.getItemCount() > 0) {
            cbSpecialization.setSelectedIndex(0);
        }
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
                cbUser.setEnabled(true);
                cbDepartment.setEnabled(true);
                cbSpecialization.setEnabled(true);
                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
                break;
            case EDIT:
                txtId.setEditable(false);
                txtLicense.setEditable(true);
                cbUser.setEnabled(true);
                cbDepartment.setEnabled(true);
                cbSpecialization.setEnabled(true);
                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
                break;
        }
    }
}
