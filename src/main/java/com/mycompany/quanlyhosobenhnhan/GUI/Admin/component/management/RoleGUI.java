package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.auth.RoleBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Role;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class RoleGUI extends JPanel {

    private JTextField txtId, txtCode, txtName;
    private JTextArea txtDescription;

    private JTextField txtSearch;

    JButton btnAdd = new JButton("Add");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    JButton btnRefresh = new JButton("Refresh");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final RoleBUS roleBUS = new RoleBUS();

    public RoleGUI() {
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
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin Role"));

        txtId = new JTextField();
        txtId.setEditable(false);

        txtCode = new JTextField();
        txtName = new JTextField();
        txtDescription = new JTextArea(3, 20);

        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        panel.add(new JLabel("Code:"));
        panel.add(txtCode, "growx");

        panel.add(new JLabel("Name:"));
        panel.add(txtName, "growx");

        panel.add(new JLabel("Description:"));
        panel.add(new JScrollPane(txtDescription), "growx");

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
                new String[] { "ID", "Code", "Name", "Description" }, 0);

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách Role"));

        return scroll;
    }

    private void createTitle(JPanel panel, String title) {
        panel.setBorder(BorderFactory.createTitledBorder(title));
    }

    // =====================================================
    // ===================== LOAD ===========================
    // =====================================================

    private void loadTable() {
        loadTable(roleBUS.getAll());

        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private void loadTable(List<Role> list) {
        tableModel.setRowCount(0);

        for (Role r : list) {
            tableModel.addRow(new Object[] {
                    r.getId(),
                    r.getCode(),
                    r.getName(),
                    r.getDescription()
            });
        }

    }

    // =====================================================
    // ===================== FORM DATA ======================
    // =====================================================

    private Role getFormData() {
        try {
            Role r = new Role();

            if (!txtId.getText().isEmpty()) {
                r.setId(Integer.parseInt(txtId.getText()));
            }

            r.setCode(txtCode.getText());
            r.setName(txtName.getText());
            r.setDescription(txtDescription.getText());

            return r;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    // =====================================================
    // ===================== CRUD ===========================
    // =====================================================

    private void insert() {
        Role r = getFormData();
        if (r == null)
            return;

        try {
            if (roleBUS.insert(r)) {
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

        Role r = getFormData();
        if (r == null)
            return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận cập nhật Role '" + r.getCode() + " - " + r.getName() + "' (ID: " + r.getId() + ")?",
                "Xác nhận cập nhật",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (roleBUS.update(r)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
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
        Role r = getFormData();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận xóa Role '" + r.getCode() + " - " + r.getName() + "' (ID: " + id + ")?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (roleBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    // =====================================================
    // ===================== SEARCH =========================
    // =====================================================

    private void search() {
        String keyword = txtSearch.getText().trim().toLowerCase();

        List<Role> list = roleBUS.getAll();

        list = list.stream()
                .filter(r -> r.getCode().toLowerCase().contains(keyword)
                        || r.getName().toLowerCase().contains(keyword))
                .toList();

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
    }

    // =====================================================
    // ===================== RESET ==========================
    // =====================================================

    private void reset() {
        txtId.setText("");
        txtCode.setText("");
        txtName.setText("");
        txtDescription.setText("");
        txtSearch.setText("");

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