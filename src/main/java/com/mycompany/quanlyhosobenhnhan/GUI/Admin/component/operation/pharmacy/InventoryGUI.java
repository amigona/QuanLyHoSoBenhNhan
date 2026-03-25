package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.pharmacy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.InventoryBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.MedicineBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.SupplierBUS;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineBatchDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.SupplierDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceipt;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceiptDetail;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;
import com.mycompany.quanlyhosobenhnhan.util.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class InventoryGUI extends DashboardContentPanel {

    private JComboBox<String> cbSupplier;
    private JTextField txtImportDate;

    private JComboBox<String> cbMedicine;
    private JTextField txtBatchNumber, txtExpiryDate, txtQuantity, txtImportPrice;

    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnAddToList, btnRemoveFromList, btnSaveReceipt;
    private JLabel lblTotalAmount;
    
    private JComboBox<String> cbEditMedicine;
    private JTextField txtEditBatchNumber, txtEditExpiryDate, txtEditQuantity, txtEditImportPrice;
    private JButton btnUpdateListItem;

    private final Map<String, Integer> supplierMap = new LinkedHashMap<>();
    private final Map<String, Integer> medicineMap = new LinkedHashMap<>();
    private final List<ImportReceiptDetail> currentDetails = new ArrayList<>();
    
    private final Map<Integer, String> supplierIdToNameMap = new HashMap<>();
    private final Map<Integer, String> medicineIdToNameMap = new HashMap<>();

    private JTable historyReceiptTable, historyDetailTable;
    private DefaultTableModel historyReceiptTableModel, historyDetailTableModel;

    private final SupplierBUS supplierBUS = new SupplierBUS();
    private final MedicineBUS medicineBUS = new MedicineBUS();
    private final InventoryBUS inventoryBUS = new InventoryBUS();

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public InventoryGUI() {
        initUI();
        loadCombos();
        resetForm();
        loadHistory();
    }

    private void initUI() {
        setLayout(new MigLayout("fill, insets 0"));
        
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Lập phiếu nhập kho", createImportPanel());
        tabbedPane.addTab("Lịch sử nhập kho", createHistoryPanel());
        
        add(tabbedPane, "grow");
    }

    private JPanel createImportPanel() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 10", "[350::400, fill][grow, fill]", "[][][grow, fill][]"));
        panel.add(createReceiptPanel(), "cell 0 0, growx");
        panel.add(createMedicinePanel(), "cell 0 1, growx, aligny top");
        panel.add(createEditMedicinePanel(), "cell 0 2, growx, aligny top");
        panel.add(createTablePanel(), "cell 1 0 1 3, grow");
        panel.add(createActionPanel(), "cell 0 3 2 1, growx");
        return panel;
    }

    private JPanel createReceiptPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx", "[100!][grow, fill]"));
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin phiếu nhập"));

        cbSupplier = new JComboBox<>();
        txtImportDate = new JTextField();

        panel.add(new JLabel("Nhà cung cấp:"));
        panel.add(cbSupplier, "growx, wmin 0");

        panel.add(new JLabel("Ngày nhập:"));
        panel.add(txtImportDate, "growx, wmin 0");
        panel.add(new JLabel("(dd/MM/yyyy)"), "skip 1");

        return panel;
    }

    private JPanel createMedicinePanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx", "[100!][grow, fill]"));
        panel.setBorder(BorderFactory.createTitledBorder("Thêm thuốc vào phiếu"));

        cbMedicine = new JComboBox<>();
        cbMedicine.addActionListener(e -> {
            generateBatchNumber();
            autoFillImportPrice();
        });
        txtBatchNumber = new JTextField();
        txtExpiryDate = new JTextField();
        txtQuantity = new JTextField();
        txtImportPrice = new JTextField();
        btnAddToList = new JButton("Thêm vào danh sách");

        panel.add(new JLabel("Thuốc:"));
        panel.add(cbMedicine, "growx, wmin 0");

        panel.add(new JLabel("Mã lô (Batch):"));
        panel.add(txtBatchNumber, "growx, wmin 0");

        panel.add(new JLabel("Hạn dùng:"));
        panel.add(txtExpiryDate, "growx, wmin 0");
        panel.add(new JLabel("(dd/MM/yyyy)"), "skip 1");

        panel.add(new JLabel("Số lượng:"));
        panel.add(txtQuantity, "growx, wmin 0");

        panel.add(new JLabel("Giá nhập:"));
        panel.add(txtImportPrice, "growx, wmin 0");

        panel.add(btnAddToList, "span 2, gaptop 10");
        btnAddToList.addActionListener(e -> addMedicineToList());

        return panel;
    }

    private JPanel createEditMedicinePanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx", "[100!][grow, fill]"));
        panel.setBorder(BorderFactory.createTitledBorder("Sửa thông tin thuốc đang chọn"));

        cbEditMedicine = new JComboBox<>();
        txtEditBatchNumber = new JTextField();
        txtEditExpiryDate = new JTextField();
        txtEditQuantity = new JTextField();
        txtEditImportPrice = new JTextField();
        btnUpdateListItem = new JButton("Cập nhật thông tin");

        panel.add(new JLabel("Thuốc:"));
        panel.add(cbEditMedicine, "growx, wmin 0");

        panel.add(new JLabel("Mã lô (Batch):"));
        panel.add(txtEditBatchNumber, "growx, wmin 0");

        panel.add(new JLabel("Hạn dùng:"));
        panel.add(txtEditExpiryDate, "growx, wmin 0");
        panel.add(new JLabel("(dd/MM/yyyy)"), "skip 1");

        panel.add(new JLabel("Số lượng:"));
        panel.add(txtEditQuantity, "growx, wmin 0");

        panel.add(new JLabel("Giá nhập:"));
        panel.add(txtEditImportPrice, "growx, wmin 0");

        panel.add(btnUpdateListItem, "span 2, gaptop 10");
        btnUpdateListItem.addActionListener(e -> updateMedicineInList());

        // Khóa các trường chỉnh sửa lại cho đến khi người dùng click vào bảng
        setEditPanelEnabled(false);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new MigLayout("fill", "[grow, fill]", "[grow, fill][]"));
        panel.setBorder(BorderFactory.createTitledBorder("Danh sách thuốc trong phiếu"));

        tableModel = new DefaultTableModel(
                new String[]{"Tên thuốc", "Mã lô", "Hạn dùng", "Số lượng", "Giá nhập", "Thành tiền"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedDetailToEdit();
            }
        });
        
        JScrollPane scroll = new JScrollPane(table);

        btnRemoveFromList = new JButton("Xóa dòng đã chọn");
        btnRemoveFromList.addActionListener(e -> removeSelectedFromList());

        panel.add(scroll, "grow, wrap, wmin 0, hmin 0");
        panel.add(btnRemoveFromList, "align right");

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new MigLayout("insets 10, align center", "[][]", "[]"));
        
        lblTotalAmount = new JLabel("Tổng tiền: 0 VNĐ");
        lblTotalAmount.setFont(lblTotalAmount.getFont().deriveFont(16f).deriveFont(java.awt.Font.BOLD));
        lblTotalAmount.setForeground(java.awt.Color.RED);
        
        btnSaveReceipt = new JButton("Hoàn tất lập Phiếu nhập kho");
        btnSaveReceipt.setFont(btnSaveReceipt.getFont().deriveFont(14f).deriveFont(java.awt.Font.BOLD));
        
        btnSaveReceipt.addActionListener(e -> saveReceipt());
        panel.add(lblTotalAmount, "gapright 30");
        panel.add(btnSaveReceipt, "w 250!, h 40!");

        return panel;
    }

    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 10", "[grow, fill]", "[][][grow, fill][grow, fill]"));

        JPanel actionPanel = new JPanel(new MigLayout("insets 0", "push[][][][]", ""));
        JButton btnRefresh = new JButton("Làm mới lịch sử");
        btnRefresh.addActionListener(e -> loadHistory());
        
        JButton btnExportExcel = new JButton("Xuất Excel");
        btnExportExcel.addActionListener(e -> exportExcel());
        
        JButton btnPrintPdf = new JButton("In phiếu (PDF)");
        btnPrintPdf.addActionListener(e -> printReceipt());
        
        JButton btnDelete = new JButton("Hủy phiếu nhập này");
        btnDelete.setForeground(java.awt.Color.RED);
        btnDelete.addActionListener(e -> deleteReceipt());

        actionPanel.add(btnRefresh);
        actionPanel.add(btnExportExcel);
        actionPanel.add(btnPrintPdf);
        actionPanel.add(btnDelete);
        
        panel.add(actionPanel, "wrap, align right");

        historyReceiptTableModel = new DefaultTableModel(
                new String[]{"ID Phiếu", "Nhà cung cấp", "Ngày nhập", "Thời gian lập"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        historyReceiptTable = new JTable(historyReceiptTableModel);
        JScrollPane scrollReceipt = new JScrollPane(historyReceiptTable);
        scrollReceipt.setBorder(BorderFactory.createTitledBorder("Danh sách Phiếu Nhập Kho"));

        historyDetailTableModel = new DefaultTableModel(
                new String[]{"Tên thuốc", "Mã lô", "Hạn dùng", "Số lượng", "Giá nhập", "Thành tiền"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        historyDetailTable = new JTable(historyDetailTableModel);
        JScrollPane scrollDetail = new JScrollPane(historyDetailTable);
        scrollDetail.setBorder(BorderFactory.createTitledBorder("Chi tiết Phiếu Nhập (Chọn 1 phiếu ở trên để xem)"));

        historyReceiptTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = historyReceiptTable.getSelectedRow();
                if (row >= 0) {
                    int receiptId = (int) historyReceiptTable.getValueAt(row, 0);
                    loadHistoryDetails(receiptId);
                } else {
                    historyDetailTableModel.setRowCount(0);
                }
            }
        });

        panel.add(scrollReceipt, "wrap");
        panel.add(scrollDetail);

        return panel;
    }

    private void loadCombos() {
        cbSupplier.removeAllItems();
        supplierMap.clear();
        supplierIdToNameMap.clear();
        for (SupplierDTO s : supplierBUS.getAllDTO()) {
            String display = s.getSupplierName() + " (" + s.getPhone() + ")";
            cbSupplier.addItem(display);
            supplierMap.put(display, s.getId());
            supplierIdToNameMap.put(s.getId(), display);
        }

        cbMedicine.removeAllItems();
        cbEditMedicine.removeAllItems();
        medicineMap.clear();
        medicineIdToNameMap.clear();
        for (MedicineDTO m : medicineBUS.getAllDTO()) {
            String display = m.getMedicineName() + " (" + m.getUnit() + ")";
            // Lưu vào map TRƯỚC KHI thêm vào ComboBox để tránh lỗi NullPointer khi sự kiện trigger
            medicineMap.put(display, m.getId());
            medicineIdToNameMap.put(m.getId(), display);
            cbMedicine.addItem(display);
            cbEditMedicine.addItem(display);
        }
    }

    private void generateBatchNumber() {
        String selected = (String) cbMedicine.getSelectedItem();
        if (selected != null && !selected.trim().isEmpty()) {
            // Lấy tên thuốc bỏ phần "(Đơn vị)"
            String medicineName = selected.split(" \\(")[0];
            
            // Bỏ dấu tiếng việt
            String normalized = Normalizer.normalize(medicineName, Normalizer.Form.NFD);
            String noDiacritics = normalized.replaceAll("\\p{M}", "");
            
            // Lọc ra các ký tự chữ và số, chuyển thành in hoa
            String prefix = noDiacritics.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();
            if (prefix.length() > 4) {
                prefix = prefix.substring(0, 4); // Lấy 4 ký tự đầu
            }
            
            txtBatchNumber.setText(prefix + "-");
            txtBatchNumber.requestFocus(); // Tự động focus vào ô để người dùng gõ tiếp
        } else {
            txtBatchNumber.setText("");
        }
    }
    
    private void autoFillImportPrice() {
        String selected = (String) cbMedicine.getSelectedItem();
        if (selected != null && !selected.trim().isEmpty()) {
            Integer medicineId = medicineMap.get(selected);
            if (medicineId == null) return;
            
            // 1. Ưu tiên lấy giá nhập của lô gần nhất
            List<MedicineBatchDTO> batches = medicineBUS.getBatchDTOByMedicineId(medicineId);
            if (batches != null && !batches.isEmpty()) {
                BigDecimal lastImportPrice = batches.get(0).getImportPrice();
                if (lastImportPrice != null) {
                    txtImportPrice.setText(lastImportPrice.stripTrailingZeros().toPlainString());
                    return;
                }
            }
            
            // 2. Nếu chưa từng nhập, lấy giá hiện tại (current_price) làm gợi ý
            Medicine medicine = medicineBUS.getById(medicineId);
            if (medicine != null && medicine.getCurrentPrice() != null) {
                txtImportPrice.setText(medicine.getCurrentPrice().stripTrailingZeros().toPlainString());
                return;
            }
        }
        txtImportPrice.setText("");
    }

    private void addMedicineToList() {
        try {
            String medicineDisplay = (String) cbMedicine.getSelectedItem();
            if (medicineDisplay == null) throw new Exception("Vui lòng chọn thuốc");
            int medicineId = medicineMap.get(medicineDisplay);

            String batchNumber = txtBatchNumber.getText().trim();
            if (batchNumber.isEmpty()) throw new Exception("Mã lô không được để trống");

            LocalDate expiryDate = LocalDate.parse(txtExpiryDate.getText().trim(), dateFormatter);
            if (expiryDate.isBefore(LocalDate.now())) {
                throw new Exception("Hạn sử dụng không được nằm trong quá khứ");
            }

            int quantity = Integer.parseInt(txtQuantity.getText().trim());
            if (quantity <= 0) throw new Exception("Số lượng phải lớn hơn 0");

            BigDecimal importPrice = new BigDecimal(txtImportPrice.getText().trim());
            if (importPrice.compareTo(BigDecimal.ZERO) < 0) throw new Exception("Giá nhập không hợp lệ");

            ImportReceiptDetail detail = new ImportReceiptDetail();
            detail.setMedicineId(medicineId);
            detail.setBatchNumber(batchNumber);
            detail.setExpiryDate(expiryDate);
            detail.setQuantity(quantity);
            detail.setImportPrice(importPrice);

            currentDetails.add(detail);

            BigDecimal total = importPrice.multiply(BigDecimal.valueOf(quantity));
            tableModel.addRow(new Object[]{
                    medicineDisplay, batchNumber, expiryDate.format(dateFormatter),
                    quantity, importPrice, total
            });

            txtBatchNumber.setText("");
            txtExpiryDate.setText("");
            txtQuantity.setText("");
            txtImportPrice.setText("");
            cbMedicine.requestFocus();
            
            updateTotalAmount();
            JOptionPane.showMessageDialog(this, "Nhập thông tin thành công!");

        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Ngày tháng phải có định dạng dd/MM/yyyy");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Số lượng và giá nhập phải là số hợp lệ");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void setEditPanelEnabled(boolean enabled) {
        cbEditMedicine.setEnabled(enabled);
        txtEditBatchNumber.setEnabled(enabled);
        txtEditExpiryDate.setEnabled(enabled);
        txtEditQuantity.setEnabled(enabled);
        txtEditImportPrice.setEnabled(enabled);
        btnUpdateListItem.setEnabled(enabled);
    }

    private void loadSelectedDetailToEdit() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            setEditPanelEnabled(true);
            ImportReceiptDetail detail = currentDetails.get(row);
            
            String medDisplay = medicineIdToNameMap.get(detail.getMedicineId());
            if (medDisplay != null) {
                cbEditMedicine.setSelectedItem(medDisplay);
            }
            
            txtEditBatchNumber.setText(detail.getBatchNumber());
            txtEditExpiryDate.setText(detail.getExpiryDate().format(dateFormatter));
            txtEditQuantity.setText(String.valueOf(detail.getQuantity()));
            txtEditImportPrice.setText(detail.getImportPrice().stripTrailingZeros().toPlainString());
        } else {
            setEditPanelEnabled(false);
            if (cbEditMedicine.getItemCount() > 0) cbEditMedicine.setSelectedIndex(0);
            txtEditBatchNumber.setText("");
            txtEditExpiryDate.setText("");
            txtEditQuantity.setText("");
            txtEditImportPrice.setText("");
        }
    }

    private void updateMedicineInList() {
        int row = table.getSelectedRow();
        if (row < 0) return;

        try {
            String medicineDisplay = (String) cbEditMedicine.getSelectedItem();
            if (medicineDisplay == null) throw new Exception("Vui lòng chọn thuốc");
            int medicineId = medicineMap.get(medicineDisplay);
            String batchNumber = txtEditBatchNumber.getText().trim();
            if (batchNumber.isEmpty()) throw new Exception("Mã lô không được để trống");
            LocalDate expiryDate = LocalDate.parse(txtEditExpiryDate.getText().trim(), dateFormatter);
            if (expiryDate.isBefore(LocalDate.now())) throw new Exception("Hạn sử dụng không được nằm trong quá khứ");
            int quantity = Integer.parseInt(txtEditQuantity.getText().trim());
            if (quantity <= 0) throw new Exception("Số lượng phải lớn hơn 0");
            BigDecimal importPrice = new BigDecimal(txtEditImportPrice.getText().trim());
            if (importPrice.compareTo(BigDecimal.ZERO) < 0) throw new Exception("Giá nhập không hợp lệ");

            // Cập nhật lại list lưu tạm
            ImportReceiptDetail detail = currentDetails.get(row);
            detail.setMedicineId(medicineId);
            detail.setBatchNumber(batchNumber);
            detail.setExpiryDate(expiryDate);
            detail.setQuantity(quantity);
            detail.setImportPrice(importPrice);

            // Cập nhật lại table để giao diện đồng bộ
            BigDecimal total = importPrice.multiply(BigDecimal.valueOf(quantity));
            tableModel.setValueAt(medicineDisplay, row, 0);
            tableModel.setValueAt(batchNumber, row, 1);
            tableModel.setValueAt(expiryDate.format(dateFormatter), row, 2);
            tableModel.setValueAt(quantity, row, 3);
            tableModel.setValueAt(importPrice, row, 4);
            tableModel.setValueAt(total, row, 5);

            updateTotalAmount();
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");

        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Ngày tháng phải có định dạng dd/MM/yyyy");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Số lượng và giá nhập phải là số hợp lệ");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void removeSelectedFromList() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            currentDetails.remove(row);
            tableModel.removeRow(row);
            updateTotalAmount();
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng để xóa.");
        }
    }

    private void saveReceipt() {
        if (currentDetails.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chưa có thuốc nào trong phiếu nhập.");
            return;
        }

        try {
            String supplierDisplay = (String) cbSupplier.getSelectedItem();
            if (supplierDisplay == null) throw new ValidationException("Vui lòng chọn nhà cung cấp.");
            int supplierId = supplierMap.get(supplierDisplay);

            LocalDate importDate = LocalDate.parse(txtImportDate.getText().trim(), dateFormatter);

            ImportReceipt receipt = new ImportReceipt();
            receipt.setSupplierId(supplierId);
            receipt.setImportDate(importDate);

            if (inventoryBUS.createImportReceipt(receipt, currentDetails)) {
                JOptionPane.showMessageDialog(this, "Lập phiếu nhập kho thành công!");
                resetForm();
                loadHistory();
            }

        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Ngày nhập kho phải có định dạng dd/MM/yyyy");
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void resetForm() {
        if (cbSupplier.getItemCount() > 0) cbSupplier.setSelectedIndex(0);
        txtImportDate.setText(LocalDate.now().format(dateFormatter));
        
        if (cbMedicine.getItemCount() > 0) cbMedicine.setSelectedIndex(0);
        txtBatchNumber.setText("");
        txtExpiryDate.setText("");
        txtQuantity.setText("");
        txtImportPrice.setText("");
        
        currentDetails.clear();
        tableModel.setRowCount(0);
        
        if (lblTotalAmount != null) {
            updateTotalAmount();
        }
    }

    private void updateTotalAmount() {
        BigDecimal total = BigDecimal.ZERO;
        for (ImportReceiptDetail detail : currentDetails) {
            BigDecimal lineTotal = detail.getImportPrice().multiply(BigDecimal.valueOf(detail.getQuantity()));
            total = total.add(lineTotal);
        }
        java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.##");
        lblTotalAmount.setText("Tổng tiền: " + df.format(total) + " VNĐ");
    }
    
    private void loadHistory() {
        if (historyReceiptTableModel == null) return;
        historyReceiptTableModel.setRowCount(0);
        List<ImportReceipt> receipts = inventoryBUS.getAllReceipts();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        for (ImportReceipt r : receipts) {
            historyReceiptTableModel.addRow(new Object[]{
                    r.getId(),
                    supplierIdToNameMap.getOrDefault(r.getSupplierId(), "Không rõ"),
                    r.getImportDate().format(dateFormatter),
                    r.getCreatedAt() != null ? r.getCreatedAt().format(timeFormatter) : ""
            });
        }
        historyDetailTableModel.setRowCount(0);
    }

    private void loadHistoryDetails(int receiptId) {
        historyDetailTableModel.setRowCount(0);
        List<ImportReceiptDetail> details = inventoryBUS.getReceiptDetails(receiptId);
        for (ImportReceiptDetail d : details) {
            BigDecimal total = d.getImportPrice().multiply(BigDecimal.valueOf(d.getQuantity()));
            historyDetailTableModel.addRow(new Object[]{
                    medicineIdToNameMap.getOrDefault(d.getMedicineId(), "Không rõ"),
                    d.getBatchNumber(),
                    d.getExpiryDate().format(dateFormatter),
                    d.getQuantity(),
                    d.getImportPrice(),
                    total
            });
        }
    }
    
    private void exportExcel() {
        int selectedRow = historyReceiptTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phiếu nhập trong danh sách để xuất Excel.");
            return;
        }

        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu file Excel");
        fileChooser.setSelectedFile(new java.io.File("PhieuNhapKho_" + historyReceiptTable.getValueAt(selectedRow, 0) + ".csv"));

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == javax.swing.JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            try (java.io.FileWriter fw = new java.io.FileWriter(fileToSave, java.nio.charset.StandardCharsets.UTF_8)) {
                // Thêm ký tự BOM (Byte Order Mark) để Excel nhận diện đúng font tiếng Việt UTF-8
                fw.write('\ufeff');
                
                for (int i = 0; i < historyDetailTableModel.getColumnCount(); i++) {
                    fw.write(historyDetailTableModel.getColumnName(i) + (i == historyDetailTableModel.getColumnCount() - 1 ? "" : ","));
                }
                fw.write("\n");

                for (int i = 0; i < historyDetailTableModel.getRowCount(); i++) {
                    for (int j = 0; j < historyDetailTableModel.getColumnCount(); j++) {
                        String data = historyDetailTableModel.getValueAt(i, j) != null ? historyDetailTableModel.getValueAt(i, j).toString() : "";
                        if(data.contains(",")) data = "\"" + data + "\""; // Escape dấu phẩy
                        fw.write(data + (j == historyDetailTableModel.getColumnCount() - 1 ? "" : ","));
                    }
                    fw.write("\n");
                }
                JOptionPane.showMessageDialog(this, "Xuất file thành công!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi khi lưu file: " + ex.getMessage());
            }
        }
    }

    private void printReceipt() {
        int selectedRow = historyReceiptTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phiếu nhập trong danh sách để in.");
            return;
        }
        try {
            String headerText = "Chi tiết Phiếu Nhập Kho - ID: " + historyReceiptTable.getValueAt(selectedRow, 0);
            historyDetailTable.print(JTable.PrintMode.FIT_WIDTH, 
                    new java.text.MessageFormat(headerText), 
                    new java.text.MessageFormat("Trang {0}"));
        } catch (java.awt.print.PrinterException pe) {
            JOptionPane.showMessageDialog(this, "Lỗi in ấn: " + pe.getMessage());
        }
    }

    private void deleteReceipt() {
        int selectedRow = historyReceiptTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phiếu nhập trong danh sách để hủy.");
            return;
        }
        int receiptId = (int) historyReceiptTable.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn HỦY phiếu nhập kho #" + receiptId + " không?\nLưu ý: Số lượng thuốc sẽ bị trừ khỏi kho.", 
            "Xác nhận hủy phiếu", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (inventoryBUS.deleteImportReceipt(receiptId)) {
                    JOptionPane.showMessageDialog(this, "Đã hủy phiếu nhập và cập nhật lại kho thành công!");
                    loadHistory();
                }
            } catch (ValidationException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Không thể hủy", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}