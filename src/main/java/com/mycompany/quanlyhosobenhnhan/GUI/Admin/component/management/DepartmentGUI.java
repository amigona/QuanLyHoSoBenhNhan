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
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class DepartmentGUI extends JPanel {

    private JTextField txtId, txtCode, txtName;
    private JTextArea txtDescription;
    private JComboBox<Object> cbStatus;

    private JTextField txtSearch;

    JButton btnAdd = new JButton("Add");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    JButton btnRefresh = new JButton("Refresh");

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

    // =====================================================
    // ===================== FORM ===========================
    // =====================================================

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx, insets 10, align center", "[right][grow, fill]"));
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin Khoa"));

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

        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        panel.add(new JLabel("Mã:"));
        panel.add(txtCode, "growx");

        panel.add(new JLabel("Tên:"));
        panel.add(txtName, "growx");

        panel.add(new JLabel("Mô tả:"));
        panel.add(new JScrollPane(txtDescription), "growx");

        panel.add(new JLabel("Trạng thái:"));
        panel.add(cbStatus, "growx");

        return panel;
    }

    // =====================================================
    // ===================== ACTION =========================
    // =====================================================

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

    // =====================================================
    // ===================== SEARCH =========================
    // =====================================================

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new MigLayout("insets 5", "[][grow][]"));
        createTitle(panel, "Tìm kiếm");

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

    // =====================================================
    // ===================== TABLE ==========================
    // =====================================================

    private JScrollPane createTablePanel() {
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Code", "Name", "Description", "Status" }, 0);

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách Khoa"));

        return scroll;
    }

    private void createTitle(JPanel panel, String title) {
        panel.setBorder(BorderFactory.createTitledBorder(title));
    }

    // =====================================================
    // ===================== LOAD ===========================
    // =====================================================

    private void loadTable() {
        loadTable(departmentBUS.getAll());
        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private void loadTable(List<Department> list) {
        tableModel.setRowCount(0);

        for (Department d : list) {
            tableModel.addRow(new Object[] {
                    d.getId(),
                    d.getCode(),
                    d.getName(),
                    d.getDescription(),
                    d.getStatus()
            });
        }
    }

    // =====================================================
    // ===================== FORM DATA ======================
    // =====================================================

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

    // =====================================================
    // ===================== CRUD ===========================
    // =====================================================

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
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void update() {
        if (mode != FormMode.EDIT)
            return;
        Department d = getFormData();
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
        } catch (Exception ex) {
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

    // =====================================================
    // ===================== SEARCH =========================
    // =====================================================

    private void search() {
        String keyword = txtSearch.getText().trim();
        DepartmentStatus status = null;
        Object selectedStatus = cbStatus.getSelectedItem();
        if (!"ALL".equals(selectedStatus) && selectedStatus instanceof DepartmentStatus) {
            status = (DepartmentStatus) selectedStatus;
        }
        List<Department> list = departmentBUS.search(keyword, null, status);
        loadTable(list);
    }

    // =====================================================
    // ===================== TABLE SELECT ===================
    // =====================================================

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;

        txtId.setText(table.getValueAt(row, 0).toString());
        txtCode.setText(table.getValueAt(row, 1).toString());
        txtName.setText(table.getValueAt(row, 2).toString());
        txtDescription.setText(table.getValueAt(row, 3).toString());
        cbStatus.setSelectedItem(table.getValueAt(row, 4));
    }

    // =====================================================
    // ===================== RESET ==========================
    // =====================================================

    private void reset() {
        txtId.setText("");
        txtCode.setText("");
        txtName.setText("");
        txtDescription.setText("");
        cbStatus.setSelectedIndex(0);
        txtSearch.setText("");

        cbStatus.setSelectedIndex(0);
        table.clearSelection();
        loadTable();
    }

    // =====================================================
    // ===================== MODE ===========================
    // =====================================================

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
