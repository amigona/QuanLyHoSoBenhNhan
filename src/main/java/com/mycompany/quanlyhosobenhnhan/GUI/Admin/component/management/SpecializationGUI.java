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

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DepartmentBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.DepartmentDTO;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.SpecializationBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.SpecializationDTO;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Specialization;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.enums.SpecializationStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class SpecializationGUI extends DashboardContentPanel {

    private JTextField txtId, txtCode, txtName, txtDescription;
    private JComboBox<String> cbDepartment;
    private JComboBox<Object> cbStatus;

    private JTextField txtSearch;

    JButton btnAdd = new JButton("Thêm");
    JButton btnUpdate = new JButton("Sửa");
    JButton btnDelete = new JButton("Xóa");
    JButton btnRefresh = new JButton("Làm mới");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final SpecializationBUS specializationBUS = new SpecializationBUS();
    private final DepartmentBUS departmentBUS = new DepartmentBUS();

    public SpecializationGUI() {
        initUI();
        loadDepartments();
        loadTable();
        setMode(FormMode.ADD);
    }

    private void initUI() {
        setLayout(new MigLayout(
                "fill, insets 10",
                "[grow][right]",
                "[][][grow]"));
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
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin chuyên khoa"));

        txtId = new JTextField();
        txtId.setEditable(false);

        txtCode = new JTextField();
        txtName = new JTextField();
        txtDescription = new JTextField();
        cbDepartment = new JComboBox<>();

        cbStatus = new JComboBox<>();
        cbStatus.addItem("ALL");

        for (SpecializationStatus s : SpecializationStatus.values()) {
            cbStatus.addItem(s);
        }

        // ID
        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        // Code
        panel.add(new JLabel("Mã chuyên khoa:"));
        panel.add(txtCode, "growx");

        // Name
        panel.add(new JLabel("Tên chuyên khoa:"));
        panel.add(txtName, "growx");

        // Department
        panel.add(new JLabel("Khoa:"));
        panel.add(cbDepartment, "growx");

        // Description
        panel.add(new JLabel("Mô tả:"));
        panel.add(txtDescription, "growx");

        // Status
        panel.add(new JLabel("Trạng thái:"));
        panel.add(cbStatus, "growx");

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 1, fillx, insets 10", "[grow]"));
        createTitle(panel, "Tương tác");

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
        createTitle(panel, "Tìm kiếm");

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
                new String[] { "ID", "Mã", "Tên", "Khoa", "Mô tả", "Trạng thái" }, 0);

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);

        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách chuyên khoa"));
        return scroll;
    }

    private void createTitle(JPanel panel, String title) {
        panel.setBorder(BorderFactory.createTitledBorder(title));
    }

    private void loadDepartments() {
        cbDepartment.removeAllItems();
        for (DepartmentDTO department : departmentBUS.getAllDTO()) {
            cbDepartment.addItem(department.getCode() + " - " + department.getName());
        }
    }

    private void loadTable() {
        loadTable(specializationBUS.getAllDTO());
    }

    private void loadTable(List<SpecializationDTO> list) {
        tableModel.setRowCount(0);

        for (SpecializationDTO s : list) {
            tableModel.addRow(new Object[] {
                    s.getId(),
                    s.getCode(),
                    s.getName(),
                    s.getDepartmentCode() + " - " + s.getDepartmentName(),
                    s.getDescription(),
                    s.getStatus()
            });
        }

        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private Specialization getFormData() {
        try {
            Specialization s = new Specialization();

            if (!txtId.getText().isEmpty()) {
                s.setId(Integer.parseInt(txtId.getText()));
            }

            s.setCode(txtCode.getText());
            s.setName(txtName.getText());
            String departmentDisplay = (String) cbDepartment.getSelectedItem();
            if (departmentDisplay != null && departmentDisplay.contains(" - ")) {
                String departmentCode = departmentDisplay.split(" - ", 2)[0];
                s.setDepartmentId(departmentBUS.getIdByCode(departmentCode));
            }
            s.setDescription(txtDescription.getText());
            s.setStatus((SpecializationStatus) cbStatus.getSelectedItem());

            return s;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void insert() {

        Specialization s = getFormData();
        if (s == null)
            return;

        try {
            if (specializationBUS.add(s)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void update() {
        Specialization s = getFormData();
        if (mode != FormMode.EDIT)
            return;
        if (s == null)
            return;

        try {
            if (specializationBUS.update(s)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void delete() {
        if (mode != FormMode.EDIT)
            return;
        if (txtId.getText().isEmpty())
            return;

        int id = Integer.parseInt(txtId.getText());

        if (specializationBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim();
        Object selectedStatus = cbStatus.getSelectedItem();
        SpecializationStatus status = null;

        if (selectedStatus instanceof SpecializationStatus spStatus) {
            status = spStatus;
        }

        List<SpecializationDTO> list = specializationBUS.searchDTO(keyword, status);

        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;

        txtId.setText(table.getValueAt(row, 0).toString());
        txtCode.setText(table.getValueAt(row, 1).toString());
        txtName.setText(table.getValueAt(row, 2).toString());
        String departmentDisplay = table.getValueAt(row, 3).toString();
        cbDepartment.setSelectedItem(departmentDisplay);
        Object description = table.getValueAt(row, 4);
        txtDescription.setText(description != null ? description.toString() : "");
        cbStatus.setSelectedItem(table.getValueAt(row, 5));
    }

    private void reset() {
        txtId.setText("");
        txtCode.setText("");
        txtName.setText("");
        txtDescription.setText("");
        if (cbDepartment.getItemCount() > 0) {
            cbDepartment.setSelectedIndex(0);
        }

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
                txtCode.setEditable(true);
                cbDepartment.setEnabled(true);

                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
            }

            case EDIT -> {
                txtId.setEditable(false);
                txtCode.setEditable(false);
                cbDepartment.setEnabled(true);

                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            }
        }
    }

}
