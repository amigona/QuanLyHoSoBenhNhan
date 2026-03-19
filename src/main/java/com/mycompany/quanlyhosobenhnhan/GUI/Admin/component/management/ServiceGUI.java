package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

import java.math.BigDecimal;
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

import com.mycompany.quanlyhosobenhnhan.BUS.billing.ServiceBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.ServiceDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.enums.ServiceStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class ServiceGUI extends DashboardContentPanel {

    private JTextField txtId, txtServiceName, txtPrice, txtDescription;
    private JComboBox<Object> cbStatus;
    private JTextField txtSearch;

    JButton btnAdd = new JButton("Thêm");
    JButton btnUpdate = new JButton("Sửa");
    JButton btnDelete = new JButton("Xóa");
    JButton btnRefresh = new JButton("Làm mới");

    private JTable table;
    private DefaultTableModel tableModel;
    private FormMode mode = FormMode.ADD;

    private final ServiceBUS serviceBUS = new ServiceBUS();

    public ServiceGUI() {
        initUI();
        loadStatuses();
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
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin dịch vụ"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtServiceName = new JTextField();
        txtPrice = new JTextField();
        txtDescription = new JTextField();
        cbStatus = new JComboBox<>();

        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        panel.add(new JLabel("Tên dịch vụ:"));
        panel.add(txtServiceName, "growx");

        panel.add(new JLabel("Giá:"));
        panel.add(txtPrice, "growx");

        panel.add(new JLabel("Mô tả:"));
        panel.add(txtDescription, "growx");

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
                new String[] { "ID", "Tên dịch vụ", "Giá", "Mô tả", "Trạng thái" },
                0);
        table = new JTable(tableModel);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách dịch vụ"));
        return scroll;
    }

    private void loadStatuses() {
        cbStatus.removeAllItems();
        cbStatus.addItem("ALL");
        for (ServiceStatus status : ServiceStatus.values()) {
            cbStatus.addItem(status);
        }
    }

    private void loadTable() {
        loadTable(serviceBUS.getAllDTO());
    }

    private void loadTable(List<ServiceDTO> list) {
        tableModel.setRowCount(0);

        for (ServiceDTO service : list) {
            tableModel.addRow(new Object[] {
                    service.getId(),
                    service.getServiceName(),
                    service.getPrice(),
                    service.getDescription(),
                    service.getStatus()
            });
        }

        table.clearSelection();
        setMode(FormMode.ADD);
    }

    private Service getFormData() {
        try {
            Service service = new Service();

            if (!txtId.getText().isEmpty()) {
                service.setId(Integer.parseInt(txtId.getText()));
            }

            service.setServiceName(txtServiceName.getText());
            service.setPrice(new BigDecimal(txtPrice.getText().trim()));
            service.setDescription(txtDescription.getText());
            service.setStatus((ServiceStatus) cbStatus.getSelectedItem());

            return service;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void insert() {
        Service service = getFormData();
        if (service == null) {
            return;
        }

        try {
            if (serviceBUS.insert(service)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void update() {
        if (mode != FormMode.EDIT) {
            return;
        }

        Service service = getFormData();
        if (service == null) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xác nhận cập nhật dịch vụ '" + service.getServiceName() + "' (ID: " + service.getId() + ")?",
                "Xác nhận cập nhật",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (serviceBUS.update(service)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadTable();
                reset();
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void delete() {
        if (mode != FormMode.EDIT || txtId.getText().isEmpty()) {
            return;
        }

        int id = Integer.parseInt(txtId.getText());
        String serviceName = txtServiceName.getText();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xác nhận xóa dịch vụ '" + serviceName + "' (ID: " + id + ")?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (serviceBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim();
        Object selectedStatus = cbStatus.getSelectedItem();
        ServiceStatus status = null;

        if (selectedStatus instanceof ServiceStatus serviceStatus) {
            status = serviceStatus;
        }

        loadTable(serviceBUS.searchDTO(keyword, status));
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return;
        }

        txtId.setText(table.getValueAt(row, 0).toString());
        txtServiceName.setText(table.getValueAt(row, 1).toString());
        txtPrice.setText(table.getValueAt(row, 2).toString());
        Object description = table.getValueAt(row, 3);
        txtDescription.setText(description != null ? description.toString() : "");
        cbStatus.setSelectedItem(table.getValueAt(row, 4));
    }

    private void reset() {
        txtId.setText("");
        txtServiceName.setText("");
        txtPrice.setText("");
        txtDescription.setText("");
        cbStatus.setSelectedIndex(0);
        txtSearch.setText("");

        table.clearSelection();
        loadTable();
    }

    private void setMode(FormMode newMode) {
        mode = newMode;
        switch (mode) {
            case ADD -> {
                txtId.setEditable(false);
                txtServiceName.setEditable(true);
                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
            }
            case EDIT -> {
                txtId.setEditable(false);
                txtServiceName.setEditable(true);
                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            }
        }
    }
}
