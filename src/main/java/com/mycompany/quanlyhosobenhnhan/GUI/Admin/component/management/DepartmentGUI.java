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
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DepartmentBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.DepartmentDTO;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class DepartmentGUI extends DashboardContentPanel {

    private JTextField txtId, txtCode, txtName;
    private JTextArea txtDescription;

    private JComboBox<Object> cbStatus;
    private JTextField txtSearch;

    JButton btnAdd = new JButton("Thêm");
    JButton btnUpdate = new JButton("Sửa");
    JButton btnDelete = new JButton("Xóa");
    JButton btnRefresh = new JButton("Làm mới");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final DepartmentBUS departmentBUS = new DepartmentBUS();

    public DepartmentGUI() {
        initUI();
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
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin chi tiết"));

        txtId = new JTextField();
        txtId.setEditable(false);

        txtCode = new JTextField();
        txtName = new JTextField();
        txtDescription = new JTextArea(3, 20);
        cbStatus = new JComboBox<>();
        cbStatus.addItem("ALL");
        for (DepartmentStatus s : DepartmentStatus.values()) {
            cbStatus.addItem(s);
        }

        // ID
        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        // Code
        panel.add(new JLabel("Mã:"));
        panel.add(txtCode, "growx");

        // Name
        panel.add(new JLabel("Tên:"));
        panel.add(txtName, "growx");

        // Description
        panel.add(new JLabel("Mô tả:"));
        panel.add(new JScrollPane(txtDescription), "growx");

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
        txtSearch.addActionListener(e -> search());

        return panel;

    }

    private JScrollPane createTablePanel() {
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Mã", "Tên", "Mô tả", "Trạng thái" }, 0);

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách Khoa"));

        return scroll;
    }

    private void createTitle(JPanel panel, String title) {
        panel.setBorder(BorderFactory.createTitledBorder(title));
    }

    private void loadTable() {
        loadTable(departmentBUS.getAllDTO());
    }

    private void loadTable(List<DepartmentDTO> list) {
        tableModel.setRowCount(0);

        for (DepartmentDTO d : list) {
            tableModel.addRow(new Object[] {
                    d.getId(),
                    d.getCode(),
                    d.getName(),
                    d.getDescription(),
                    d.getStatus()
            });
        }

        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private Department getFormData() {
        try {
            Department d = new Department();

            if (!txtId.getText().isEmpty()) {
                d.setId(Integer.parseInt(txtId.getText()));
            }

            d.setCode(txtCode.getText());
            d.setName(txtName.getText());
            d.setDescription(txtDescription.getText());
            d.setStatus((DepartmentStatus) cbStatus.getSelectedItem());

            return d;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void insert() {
        Department d = getFormData();
        if (d == null)
            return;

        try {
            if (departmentBUS.insert(d)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void update() {
        Department d = getFormData();
        if (mode != FormMode.EDIT)
            return;
        if (d == null)
            return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận cập nhật khoa '" + d.getCode() + "' (ID: " + d.getId() + ")?",
                "Xác nhận cập nhật",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (departmentBUS.update(d)) {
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
        String code = txtCode.getText();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận xóa khoa '" + code + "' (ID: " + id + ")?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (departmentBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim();
        Object selectedStatus = cbStatus.getSelectedItem();
        DepartmentStatus status = null;

        if (selectedStatus instanceof DepartmentStatus departmentStatus) {
            status = departmentStatus;
        }

        List<DepartmentDTO> list = departmentBUS.searchDTO(keyword, null, status);

        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;

        txtId.setText(table.getValueAt(row, 0).toString());
        txtCode.setText(table.getValueAt(row, 1).toString());
        txtName.setText(table.getValueAt(row, 2).toString());
        Object description = table.getValueAt(row, 3);
        txtDescription.setText(description != null ? description.toString() : "");
        cbStatus.setSelectedItem(table.getValueAt(row, 4));
    }

    private void reset() {
        txtId.setText("");
        txtCode.setText("");
        txtName.setText("");
        txtDescription.setText("");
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

                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
            }

            case EDIT -> {
                txtId.setEditable(false);
                txtCode.setEditable(false);

                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            }
        }
    }
}
