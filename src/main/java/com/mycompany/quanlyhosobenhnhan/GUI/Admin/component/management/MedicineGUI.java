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

import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.MedicineBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineBatchDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.enums.FormMode;
import com.mycompany.quanlyhosobenhnhan.enums.MedicineStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class MedicineGUI extends DashboardContentPanel {

    private JTextField txtId, txtMedicineName, txtUnit, txtPrice, txtDescription;
    private JComboBox<Object> cbStatus;
    private JTextField txtSearch;

    JButton btnAdd = new JButton("Thêm");
    JButton btnUpdate = new JButton("Sửa");
    JButton btnDelete = new JButton("Xóa");
    JButton btnRefresh = new JButton("Làm mới");

    private JTable medicineTable;
    private DefaultTableModel medicineTableModel;
    private JTable batchTable;
    private DefaultTableModel batchTableModel;
    private FormMode mode = FormMode.ADD;

    private final MedicineBUS medicineBUS = new MedicineBUS();

    public MedicineGUI() {
        initUI();
        loadStatuses();
        loadMedicineTable();
        clearBatchTable();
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
        add(createTablesPanel(), "cell 0 2 2 1, grow");

        medicineTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && medicineTable.getSelectedRow() >= 0) {
                loadSelectedMedicineRow();
                loadSelectedMedicineBatches();
                setMode(FormMode.EDIT);
            }
        });
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx, insets 10, align center", "[right][grow, fill]"));
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin thuốc"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtMedicineName = new JTextField();
        txtUnit = new JTextField();
        txtPrice = new JTextField();
        txtDescription = new JTextField();
        cbStatus = new JComboBox<>();

        panel.add(new JLabel("ID:"));
        panel.add(txtId, "growx");

        panel.add(new JLabel("Tên thuốc:"));
        panel.add(txtMedicineName, "growx");

        panel.add(new JLabel("Đơn vị:"));
        panel.add(txtUnit, "growx");

        panel.add(new JLabel("Giá hiện tại:"));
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

    private JPanel createTablesPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 1, fill, insets 0", "[grow]", "[grow][grow]"));
        panel.add(createMedicineTablePanel(), "grow");
        panel.add(createBatchTablePanel(), "grow");
        return panel;
    }

    private JScrollPane createMedicineTablePanel() {
        medicineTableModel = new DefaultTableModel(
                new String[] { "ID", "Tên thuốc", "Đơn vị", "Giá hiện tại", "Mô tả", "Trạng thái" },
                0);
        medicineTable = new JTable(medicineTableModel);

        JScrollPane scroll = new JScrollPane(medicineTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách thuốc"));
        return scroll;
    }

    private JScrollPane createBatchTablePanel() {
        batchTableModel = new DefaultTableModel(
                new String[] { "Batch ID", "Mã lô", "Hạn dùng", "Số lượng", "Đã giữ", "Khả dụng", "Giá nhập" },
                0);
        batchTable = new JTable(batchTableModel);

        JScrollPane scroll = new JScrollPane(batchTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách batch của thuốc đang chọn"));
        return scroll;
    }

    private void loadStatuses() {
        cbStatus.removeAllItems();
        cbStatus.addItem("ALL");
        for (MedicineStatus status : MedicineStatus.values()) {
            cbStatus.addItem(status);
        }
    }

    private void loadMedicineTable() {
        loadMedicineTable(medicineBUS.getAllDTO());
    }

    private void loadMedicineTable(List<MedicineDTO> list) {
        medicineTableModel.setRowCount(0);

        for (MedicineDTO medicine : list) {
            medicineTableModel.addRow(new Object[] {
                    medicine.getId(),
                    medicine.getMedicineName(),
                    medicine.getUnit(),
                    medicine.getCurrentPrice(),
                    medicine.getDescription(),
                    medicine.getStatus()
            });
        }

        medicineTable.clearSelection();
        setMode(FormMode.ADD);
    }

    private void loadBatchTable(List<MedicineBatchDTO> list) {
        batchTableModel.setRowCount(0);

        for (MedicineBatchDTO batch : list) {
            batchTableModel.addRow(new Object[] {
                    batch.getId(),
                    batch.getBatchNumber(),
                    batch.getExpiryDate(),
                    batch.getQuantity(),
                    batch.getReservedQuantity(),
                    batch.getAvailableQuantity(),
                    batch.getImportPrice()
            });
        }
    }

    private void clearBatchTable() {
        batchTableModel.setRowCount(0);
    }

    private Medicine getFormData() {
        try {
            Medicine medicine = new Medicine();

            if (!txtId.getText().isEmpty()) {
                medicine.setId(Integer.parseInt(txtId.getText()));
            }

            medicine.setMedicineName(txtMedicineName.getText());
            medicine.setUnit(txtUnit.getText());
            medicine.setCurrentPrice(new BigDecimal(txtPrice.getText().trim()));
            medicine.setDescription(txtDescription.getText());
            medicine.setStatus((MedicineStatus) cbStatus.getSelectedItem());

            return medicine;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ");
            return null;
        }
    }

    private void insert() {
        Medicine medicine = getFormData();
        if (medicine == null) {
            return;
        }

        try {
            if (medicineBUS.insert(medicine)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công");
                loadMedicineTable();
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

        Medicine medicine = getFormData();
        if (medicine == null) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xác nhận cập nhật thuốc '" + medicine.getMedicineName() + "' (ID: " + medicine.getId() + ")?",
                "Xác nhận cập nhật",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (medicineBUS.update(medicine)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                loadMedicineTable();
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
        String medicineName = txtMedicineName.getText();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xác nhận xóa thuốc '" + medicineName + "' (ID: " + id + ")?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (medicineBUS.delete(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công");
            loadMedicineTable();
            reset();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim();
        Object selectedStatus = cbStatus.getSelectedItem();
        MedicineStatus status = null;

        if (selectedStatus instanceof MedicineStatus medicineStatus) {
            status = medicineStatus;
        }

        loadMedicineTable(medicineBUS.searchDTO(keyword, status));
        clearBatchTable();
    }

    private void loadSelectedMedicineRow() {
        int row = medicineTable.getSelectedRow();
        if (row < 0) {
            return;
        }

        txtId.setText(medicineTable.getValueAt(row, 0).toString());
        txtMedicineName.setText(medicineTable.getValueAt(row, 1).toString());
        txtUnit.setText(medicineTable.getValueAt(row, 2).toString());
        txtPrice.setText(medicineTable.getValueAt(row, 3).toString());
        Object description = medicineTable.getValueAt(row, 4);
        txtDescription.setText(description != null ? description.toString() : "");
        cbStatus.setSelectedItem(medicineTable.getValueAt(row, 5));
    }

    private void loadSelectedMedicineBatches() {
        int row = medicineTable.getSelectedRow();
        if (row < 0) {
            clearBatchTable();
            return;
        }

        int medicineId = Integer.parseInt(medicineTable.getValueAt(row, 0).toString());
        loadBatchTable(medicineBUS.getBatchDTOByMedicineId(medicineId));
    }

    private void reset() {
        txtId.setText("");
        txtMedicineName.setText("");
        txtUnit.setText("");
        txtPrice.setText("");
        txtDescription.setText("");
        cbStatus.setSelectedIndex(0);
        txtSearch.setText("");

        medicineTable.clearSelection();
        clearBatchTable();
        loadMedicineTable();
    }

    private void setMode(FormMode newMode) {
        mode = newMode;
        switch (mode) {
            case ADD -> {
                txtId.setEditable(false);
                txtMedicineName.setEditable(true);
                btnAdd.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
            }
            case EDIT -> {
                txtId.setEditable(false);
                txtMedicineName.setEditable(true);
                btnAdd.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            }
        }
    }
}
