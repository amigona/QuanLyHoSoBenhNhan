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

import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.SupplierBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.SupplierDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.enums.SupplierStatus;
import com.mycompany.quanlyhosobenhnhan.util.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class SupplierGUI extends DashboardContentPanel {

    private JTextField txtId, txtSupplierName, txtPhone;
    private JTextArea txtAddress;
    private JComboBox<SupplierStatus> cbStatus;

    private JTextField txtSearch;
    private JComboBox<Object> cbSearchStatus;

    JButton btnAdd = new JButton("Thêm");
    JButton btnUpdate = new JButton("Sửa");
    JButton btnDelete = new JButton("Xóa");
    JButton btnRefresh = new JButton("Làm mới");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final SupplierBUS supplierBUS = new SupplierBUS();

    public SupplierGUI() {
        initUI();
        // loadCombos();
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
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin nhà cung cấp"));

        txtId = new JTextField();
        txtId.setEditable(false);

        txtSupplierName = new JTextField();
        txtPhone = new JTextField();
        txtAddress = new JTextArea(3, 20);
        cbStatus = new JComboBox<>(SupplierStatus.values());

        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        panel.add(new JLabel("Tên nhà cung cấp:"));
        panel.add(txtSupplierName, "growx");

        panel.add(new JLabel("Điện thoại:"));
        panel.add(txtPhone, "growx");

        panel.add(new JLabel("Địa chỉ:"));
        panel.add(new JScrollPane(txtAddress), "growx");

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
        JPanel panel = new JPanel(new MigLayout("insets 5", "[][grow][][][]"));
        panel.setBorder(BorderFactory.createTitledBorder("Tìm kiếm"));

        txtSearch = new JTextField();
        cbSearchStatus = new JComboBox<>();
        cbSearchStatus.addItem("Tất cả");
        for (SupplierStatus s : SupplierStatus.values()) {
            cbSearchStatus.addItem(s);
        }
        
        JButton btnSearch = new JButton("Tìm kiếm");

        panel.add(new JLabel("Từ khóa:"));
        panel.add(txtSearch, "growx");
        panel.add(new JLabel("Trạng thái:"));
        panel.add(cbSearchStatus);
        panel.add(btnSearch);

        btnSearch.addActionListener(e -> search());

        txtSearch.addActionListener(e -> search());
        cbSearchStatus.addActionListener(e -> search());

        return panel;

    }

    private JScrollPane createTablePanel() {
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Tên nhà cung cấp", "Điện thoại", "Địa chỉ", "Trạng thái" }, 0);

        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách nhà cung cấp"));

        return scroll;
    }

    private void loadTable() {
        loadTable(supplierBUS.getAllDTO());
    }

    private void loadTable(List<SupplierDTO> list) {
        tableModel.setRowCount(0);
        for (SupplierDTO s : list) {
            tableModel.addRow(new Object[] {
                    s.getId(),
                    s.getSupplierName(),
                    s.getPhone(),
                    s.getAddress(),
                    s.getStatus() != null && s.getStatus() == SupplierStatus.ACTIVE ? "Hoạt động" : "Ngừng hoạt động"
            });
        }

        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private Supplier getFormData() {
        try {
            Supplier s = new Supplier();
            if (!txtId.getText().isEmpty()) {
                s.setId(Integer.parseInt(txtId.getText()));
            }
            s.setSupplierName(txtSupplierName.getText());
            s.setPhone(txtPhone.getText());
            s.setAddress(txtAddress.getText());
            s.setStatus((SupplierStatus) cbStatus.getSelectedItem());
            return s;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void insert() {
        Supplier s = getFormData();
        if (s == null)
            return;
        try {
            if (supplierBUS.insert(s)) {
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
        Supplier s = getFormData();
        if (s == null)
            return;
        try {
            if (supplierBUS.update(s)) {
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
        if (supplierBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim().toLowerCase();
        SupplierStatus status = null;
        if (cbSearchStatus.getSelectedIndex() > 0) {
            status = (SupplierStatus) cbSearchStatus.getSelectedItem();
        }
        List<SupplierDTO> list = supplierBUS.searchDTO(keyword, status);
        loadTable(list);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0)
            return;

        txtId.setText(table.getValueAt(row, 0).toString());
        txtSupplierName.setText(table.getValueAt(row, 1).toString());
        txtPhone.setText(table.getValueAt(row, 2).toString());
        Object address = table.getValueAt(row, 3);
        txtAddress.setText(address != null ? address.toString() : "");
        
        Object statusObj = table.getValueAt(row, 4);
        if (statusObj != null) {
            cbStatus.setSelectedItem(statusObj.toString().equals("Hoạt động") ? SupplierStatus.ACTIVE : SupplierStatus.INACTIVE);
        }
    }

    private void reset() {
        txtId.setText("");
        txtSupplierName.setText("");
        txtPhone.setText("");
        txtAddress.setText("");
        txtSearch.setText("");
        cbStatus.setSelectedIndex(0);
        if (cbSearchStatus != null) cbSearchStatus.setSelectedIndex(0);

        table.clearSelection();
        loadTable();
    }

    private void setMode(FormMode newMode) {
        mode = newMode;
        switch (mode) {
            case ADD:
                txtId.setEditable(false);
                txtSupplierName.setEditable(true);
                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
                break;
            case EDIT:
                txtId.setEditable(false);
                txtSupplierName.setEditable(false);
                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
                break;
        }
    }
}
