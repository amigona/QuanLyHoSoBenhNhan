// package com.mycompany.quanlyhosobenhnhan.GUI.operation;

// import com.mycompany.quanlyhosobenhnhan.BUS.billing.InvoiceBUS;
// import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;
// import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
// import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;
// import com.mycompany.quanlyhosobenhnhan.Entity.billing.BillingItems;
// import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.PrescriptionItem;
// import com.mycompany.quanlyhosobenhnhan.enums.BillingRecordStatus;
// import net.miginfocom.swing.MigLayout;

// import javax.swing.*;
// import javax.swing.border.TitledBorder;
// import javax.swing.table.DefaultTableCellRenderer;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.time.format.DateTimeFormatter;
// import java.util.ArrayList;
// import java.math.BigDecimal;
// import java.time.LocalDateTime;
// import java.util.List;

// public class InvoiceUI extends JFrame {

//     // --- CỜ BẬT/TẮT MOCK DATA ---
//     private boolean isMockDataEnabled = false; // Đổi thành false khi có Database thật
//     private boolean mockDataInitialized = false;

//     // BUS
//     private final InvoiceBUS invoiceBUS = new InvoiceBUS();
//     private List<MedicalRecord> currentPendingList = new ArrayList<>();
//     private List<InvoiceBUS.InvoiceDisplayData> currentPaidList = new ArrayList<>();
//     private BigDecimal currentTotalAmount = BigDecimal.ZERO;
//     private List<Service> currentAppliedServices = new ArrayList<>(); // Lưu tạm danh sách dịch vụ để tạo hóa đơn

//     // Components - Cột Trái (Danh sách chờ)
//     private JTextField txtSearch;
//     private JToggleButton btnTabPending;
//     private JToggleButton btnTabPaid;
//     private JPanel pnlTables;
//     private CardLayout cardLayout;
//     private JTable tblPending;
//     private DefaultTableModel pendingModel;
//     private JTable tblPaid;
//     private DefaultTableModel paidModel;
//     private JButton btnRefresh;

//     // Components - Cột Phải (Chi tiết & Thanh toán)
//     private JLabel lblPatientName;
//     private JLabel lblRecordId;
//     private JTable tblDetails;
//     private DefaultTableModel detailsModel;
    
//     private JLabel lblTotalAmount;
//     private JTextField txtCashReceived;
//     private JLabel lblChange;
    
//     private JButton btnGenerateInvoice;
//     private JButton btnPay;

//     // Fonts
//     private final Font fontTitle = new Font("Segoe UI", Font.BOLD, 24);
//     private final Font fontHeader = new Font("Segoe UI", Font.BOLD, 16);
//     private final Font fontNormal = new Font("Segoe UI", Font.PLAIN, 14);
//     private final Font fontBold = new Font("Segoe UI", Font.BOLD, 14);
//     private final Font fontMoney = new Font("Segoe UI", Font.BOLD, 20);

//     public InvoiceUI() {
//         initComponents();
//         loadPendingRecords(); // Nạp dữ liệu ngay khi mở form
//     }

//     private void initComponents() {
//         setTitle("Quản Lý Thu Ngân & Hóa Đơn");
//         setSize(1200, 750);
//         setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // --- MAIN LAYOUT ---
//         setLayout(new MigLayout("fill, insets 15", "[400!, fill][grow, fill]", "[][grow, fill]"));

//         JLabel lblTitle = new JLabel("QUẢN LÝ THANH TOÁN VIỆN PHÍ");
//         lblTitle.setFont(fontTitle);
//         add(lblTitle, "span, center, gapbottom 15, wrap");

//         // =======================================================
//         // KHU VỰC TRÁI: DANH SÁCH HỒ SƠ & HÓA ĐƠN
//         // =======================================================
//         JPanel pnlLeft = new JPanel(new MigLayout("fill, insets 5", "[grow]", "[][grow][]"));
//         pnlLeft.setBorder(BorderFactory.createTitledBorder(null, "Danh sách hồ sơ & Hóa đơn", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, fontHeader));

//         // Thanh điều hướng (Tìm kiếm + Toggle Tabs)
//         JPanel pnlTopLeft = new JPanel(new MigLayout("insets 0", "[][grow][][]", "[]"));
//         JLabel lblSearch = new JLabel("Tìm kiếm:");
//         lblSearch.setFont(fontBold);
//         pnlTopLeft.add(lblSearch);
//         txtSearch = new JTextField();
//         txtSearch.setFont(fontNormal);
//         pnlTopLeft.add(txtSearch, "growx");

//         btnTabPending = new JToggleButton("Chờ thanh toán", true);
//         btnTabPaid = new JToggleButton("Đã thanh toán", false);
//         btnTabPending.setFont(fontBold);
//         btnTabPaid.setFont(fontBold);
        
//         ButtonGroup bg = new ButtonGroup();
//         bg.add(btnTabPending);
//         bg.add(btnTabPaid);
        
//         pnlTopLeft.add(btnTabPending);
//         pnlTopLeft.add(btnTabPaid);

//         pnlLeft.add(pnlTopLeft, "growx, wrap");

//         // Khu vực chứa Bảng (CardLayout)
//         cardLayout = new CardLayout();
//         pnlTables = new JPanel(cardLayout);

//         // Tab 1: Danh sách chờ
//         String[] pendingCols = {"Mã HS", "Tên Bệnh Nhân", "Ngày Khám"};
//         pendingModel = new DefaultTableModel(pendingCols, 0) {
//             @Override public boolean isCellEditable(int row, int column) { return false; }
//         };
//         tblPending = new JTable(pendingModel);
//         tblPending.setFont(fontNormal);
//         tblPending.setRowHeight(28);
//         tblPending.getTableHeader().setFont(fontBold);
        
//         DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
//         centerRenderer.setHorizontalAlignment(JLabel.CENTER);
//         tblPending.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
//         tblPending.getColumnModel().getColumn(0).setMaxWidth(60);
        
//         pnlTables.add(new JScrollPane(tblPending), "PENDING");

//         // Tab 2: Danh sách đã thanh toán
//         String[] paidCols = {"Mã HĐ", "Tên Bệnh Nhân", "Ngày thanh toán", "Tổng tiền"};
//         paidModel = new DefaultTableModel(paidCols, 0) {
//             @Override public boolean isCellEditable(int row, int column) { return false; }
//         };
//         tblPaid = new JTable(paidModel);
//         tblPaid.setFont(fontNormal);
//         tblPaid.setRowHeight(28);
//         tblPaid.getTableHeader().setFont(fontBold);
//         tblPaid.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
//         tblPaid.getColumnModel().getColumn(0).setMaxWidth(60);
        
//         pnlTables.add(new JScrollPane(tblPaid), "PAID");

//         pnlLeft.add(pnlTables, "grow, wrap");

//         // Nút làm mới
//         btnRefresh = new JButton("Làm mới danh sách");
//         btnRefresh.setFont(fontNormal);
//         pnlLeft.add(btnRefresh, "growx");

//         add(pnlLeft);

//         // =======================================================
//         // KHU VỰC PHẢI: CHI TIẾT HÓA ĐƠN & THANH TOÁN
//         // =======================================================
//         JPanel pnlRight = new JPanel(new MigLayout("fill, insets 10", "[grow]", "[][grow][]"));
//         pnlRight.setBorder(BorderFactory.createTitledBorder(null, "Chi tiết thanh toán", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, fontHeader));

//         // 1. Thông tin bệnh nhân
//         JPanel pnlPatientInfo = new JPanel(new MigLayout("fillx, insets 15", "[grow][grow]", "[]"));
//         pnlPatientInfo.setBackground(new Color(240, 248, 255));
//         pnlPatientInfo.setBorder(BorderFactory.createLineBorder(new Color(200, 220, 240), 1, true));

//         lblPatientName = new JLabel("Tên Bệnh Nhân: -");
//         lblPatientName.setFont(fontHeader);
//         lblPatientName.setForeground(new Color(0, 80, 150));
        
//         lblRecordId = new JLabel("Mã Hồ Sơ: -");
//         lblRecordId.setFont(fontHeader);
//         lblRecordId.setForeground(Color.DARK_GRAY);

//         pnlPatientInfo.add(lblPatientName);
//         pnlPatientInfo.add(lblRecordId, "align right");
//         pnlRight.add(pnlPatientInfo, "growx, wrap");

//         // 2. Bảng chi tiết dịch vụ & thuốc
//         String[] detailCols = {"Loại", "Tên khoản thu", "Số lượng", "Đơn giá", "Thành tiền"};
//         detailsModel = new DefaultTableModel(detailCols, 0) {
//             @Override public boolean isCellEditable(int row, int column) { return false; }
//         };
//         tblDetails = new JTable(detailsModel);
//         tblDetails.setFont(fontNormal);
//         tblDetails.setRowHeight(28);
//         tblDetails.getTableHeader().setFont(fontBold);
//         pnlRight.add(new JScrollPane(tblDetails), "grow, wrap");

//         // 3. Khu vực tính tiền & Input thanh toán
//         JPanel pnlPayment = new JPanel(new MigLayout("fillx, wrap 2", "[grow, right][250!]", "[]10[]10[]"));
        
//         JLabel lblTotalTitle = new JLabel("Tổng tiền cần thanh toán:");
//         lblTotalTitle.setFont(fontHeader);
//         pnlPayment.add(lblTotalTitle);
//         lblTotalAmount = new JLabel("0 VNĐ");
//         lblTotalAmount.setFont(fontMoney);
//         lblTotalAmount.setForeground(Color.RED);
//         pnlPayment.add(lblTotalAmount);

//         JLabel lblCashReceivedTitle = new JLabel("Tiền khách đưa:");
//         lblCashReceivedTitle.setFont(fontBold);
//         pnlPayment.add(lblCashReceivedTitle);
//         txtCashReceived = new JTextField();
//         txtCashReceived.setFont(fontMoney);
//         txtCashReceived.setHorizontalAlignment(JTextField.LEFT);
//         pnlPayment.add(txtCashReceived, "growx");

//         JLabel lblChangeTitle = new JLabel("Tiền thừa trả khách:");
//         lblChangeTitle.setFont(fontBold);
//         pnlPayment.add(lblChangeTitle);
//         lblChange = new JLabel("0 VNĐ");
//         lblChange.setFont(fontMoney);
//         lblChange.setForeground(new Color(0, 150, 0)); // Màu xanh lá
//         pnlPayment.add(lblChange);

//         pnlRight.add(pnlPayment, "growx, wrap");

//         // 4. Các nút thao tác
//         JPanel pnlActions = new JPanel(new MigLayout("insets 10 0 0 0, center", "[][]", "[]"));
        
//         btnGenerateInvoice = new JButton("Tạo Hóa Đơn");
//         btnGenerateInvoice.setFont(fontBold);
        
//         btnPay = new JButton("Xác nhận Thanh Toán");
//         btnPay.setFont(fontBold);
//         btnPay.setBackground(new Color(0, 120, 215));
//         btnPay.setForeground(Color.BLACK);

//         pnlActions.add(btnGenerateInvoice, "w 150!, h 40!");
//         pnlActions.add(btnPay, "w 200!, h 40!");
        
//         pnlRight.add(pnlActions, "growx");

//         add(pnlRight, "grow");

//         // --- GẮN SỰ KIỆN ---
        
//         // 1. Nút làm mới
//         btnRefresh.addActionListener(e -> {
//             txtSearch.setText("");
//             loadPendingRecords();
//         });

//         // 2. Tìm kiếm (Live Search)
//         txtSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
//             @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { filterAllLists(); }
//             @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { filterAllLists(); }
//             @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { filterAllLists(); }
//         });

//         // 2.5. Sự kiện chuyển đổi Tab (Toggle Button)
//         btnTabPending.addActionListener(e -> {
//             cardLayout.show(pnlTables, "PENDING");
//             tblPaid.clearSelection();
//             clearRightPanel();
//         });
        
//         btnTabPaid.addActionListener(e -> {
//             cardLayout.show(pnlTables, "PAID");
//             tblPending.clearSelection();
//             clearRightPanel();
//         });

//         // 3. Click chọn hồ sơ bên trái -> Đổ dữ liệu sang phải
//         tblPending.getSelectionModel().addListSelectionListener(e -> {
//             if (!e.getValueIsAdjusting() && tblPending.getSelectedRow() != -1) {
//                 tblPaid.clearSelection(); // Bỏ chọn bên tab kia để tránh lỗi logic
//                 loadRecordDetails();
//             }
//         });
        
//         tblPaid.getSelectionModel().addListSelectionListener(e -> {
//             if (!e.getValueIsAdjusting() && tblPaid.getSelectedRow() != -1) {
//                 tblPending.clearSelection(); // Bỏ chọn bên tab kia
//                 loadPaidDetails();
//             }
//         });

//         // 4. Tự động tính tiền thừa khi nhập tiền khách đưa
//         txtCashReceived.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
//             @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { calculateChange(); }
//             @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { calculateChange(); }
//             @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { calculateChange(); }
//         });

//         // 5. Nút Tạo Hóa Đơn
//         btnGenerateInvoice.addActionListener(e -> generateInvoice());
        
//         // 6. Nút Xác nhận Thanh Toán
//         btnPay.addActionListener(e -> processPayment());
//     }

//     // =======================================================
//     // CÁC HÀM XỬ LÝ LOGIC
//     // =======================================================

//     private void filterAllLists() {
//         filterPendingList();
//         filterPaidList();
//     }

//     private void loadPendingRecords() {
//         if (isMockDataEnabled) {
//             if (!mockDataInitialized) {
//                 currentPendingList.clear();
//                 MedicalRecord m1 = new MedicalRecord(); m1.setId(991); m1.setVisitDate(java.time.LocalDateTime.now());
//                 MedicalRecord m2 = new MedicalRecord(); m2.setId(992); m2.setVisitDate(java.time.LocalDateTime.now().minusDays(1));
//                 currentPendingList.add(m1);
//                 currentPendingList.add(m2);
                
//                 currentPaidList.clear();
//                 currentPaidList.add(new InvoiceBUS.InvoiceDisplayData(1001, 990, "Bệnh nhân Mock C (Đã trả)", new BigDecimal("250000"), new BigDecimal("300000"), BillingRecordStatus.PAID, LocalDateTime.now()));
                
//                 mockDataInitialized = true;
//             }
//         } else {
//             currentPendingList = invoiceBUS.getPendingMedicalRecords();
//             currentPaidList.clear();
//             List<InvoiceBUS.InvoiceDisplayData> allInvoices = invoiceBUS.getAllInvoicesForDisplay();
//             for (InvoiceBUS.InvoiceDisplayData inv : allInvoices) {
//                 if (inv.getStatus() == BillingRecordStatus.PAID) {
//                     currentPaidList.add(inv);
//                 }
//             }
//         }
//         filterAllLists();
//     }

//     private void filterPendingList() {
//         pendingModel.setRowCount(0);
//         String keyword = txtSearch.getText().trim().toLowerCase();

//         for (MedicalRecord record : currentPendingList) {
//             String patientName;
//             if (isMockDataEnabled) {
//                 patientName = record.getId() == 991 ? "Bệnh nhân Mock 1" : "Bệnh nhân Mock 2";
//             } else {
//                 Patient p = invoiceBUS.getPatientByMedicalRecordId(record.getId());
//                 patientName = (p != null) ? p.getFullName() : "Không rõ";
//             }
            
//             if (patientName.toLowerCase().contains(keyword) || String.valueOf(record.getId()).contains(keyword)) {
//                 String dateStr = record.getVisitDate() != null ? record.getVisitDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "";
//                 pendingModel.addRow(new Object[]{record.getId(), patientName, dateStr});
//             }
//         }
//     }

//     private void filterPaidList() {
//         paidModel.setRowCount(0);
//         String keyword = txtSearch.getText().trim().toLowerCase();
        
//         for (InvoiceBUS.InvoiceDisplayData inv : currentPaidList) {
//             if (inv.getPatientName().toLowerCase().contains(keyword) || String.valueOf(inv.getInvoiceId()).contains(keyword)) {
//                 String dateStr = inv.getCreatedAt() != null ? inv.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "";
//                 paidModel.addRow(new Object[]{inv.getInvoiceId(), inv.getPatientName(), dateStr, String.format("%,.0f", inv.getTotalAmount())});
//             }
//         }
//     }

//     private void clearRightPanel() {
//         lblRecordId.setText("Mã Hồ Sơ: -");
//         lblPatientName.setText("Tên Bệnh Nhân: -");
//         detailsModel.setRowCount(0);
//         lblTotalAmount.setText("0 VNĐ");
//         txtCashReceived.setText("");
//         lblChange.setText("0 VNĐ");
        
//         txtCashReceived.setEnabled(false);
//         btnPay.setEnabled(false);
//         btnGenerateInvoice.setEnabled(false);
//     }

//     private void loadRecordDetails() {
//         int selectedRow = tblPending.getSelectedRow();
//         if (selectedRow == -1) return;

//         int recordId = (int) tblPending.getValueAt(selectedRow, 0);
//         String patientName = (String) tblPending.getValueAt(selectedRow, 1);

//         lblRecordId.setText("Mã Hồ Sơ: " + recordId);
//         lblPatientName.setText("Tên Bệnh Nhân: " + patientName);
        
//         // Mở khóa nhập liệu (Vì đây là hồ sơ chờ thanh toán)
//         txtCashReceived.setEnabled(true);
//         btnPay.setEnabled(true);
//         btnGenerateInvoice.setEnabled(true);
//         txtCashReceived.setText("");

//         detailsModel.setRowCount(0);
        
//         currentTotalAmount = BigDecimal.ZERO;
//         currentAppliedServices.clear();

//         if (isMockDataEnabled) {
//             detailsModel.addRow(new Object[]{"Dịch vụ", "Khám chuyên khoa (Mock)", 1, "100,000", "100,000"});
//             detailsModel.addRow(new Object[]{"Thuốc", "Amoxicillin 500mg (Mock)", 20, "2,000", "40,000"});
//             currentTotalAmount = new BigDecimal("140000");
//             lblTotalAmount.setText(String.format("%,.0f VNĐ", currentTotalAmount));
//             calculateChange();
//             return; // Dừng tại đây, không gọi Database thật nữa
//         }

//         // 1. Tạm thời thêm "Khám bệnh" làm dịch vụ mặc định
//         List<Service> allServices = invoiceBUS.getAllActiveServices();
//         if (!allServices.isEmpty()) {
//             Service defaultService = allServices.get(0); // Lấy dịch vụ đầu tiên
//             currentAppliedServices.add(defaultService);
            
//             detailsModel.addRow(new Object[]{
//                 "Dịch vụ", defaultService.getServiceName(), 1, 
//                 String.format("%,.0f", defaultService.getPrice()), 
//                 String.format("%,.0f", defaultService.getPrice())
//             });
//             currentTotalAmount = currentTotalAmount.add(defaultService.getPrice());
//         }

//         // 2. Load danh sách thuốc từ Toa thuốc
//         List<PrescriptionItem> pItems = invoiceBUS.getPrescriptionItemsByRecord(recordId);
//         for (PrescriptionItem item : pItems) {
//             String medName = invoiceBUS.getMedicineName(item.getMedicineId());
//             BigDecimal itemTotal = item.getPrice().multiply(new BigDecimal(item.getQuantity()));
            
//             detailsModel.addRow(new Object[]{
//                 "Thuốc", medName, item.getQuantity(), 
//                 String.format("%,.0f", item.getPrice()), 
//                 String.format("%,.0f", itemTotal)
//             });
//             currentTotalAmount = currentTotalAmount.add(itemTotal);
//         }

//         lblTotalAmount.setText(String.format("%,.0f VNĐ", currentTotalAmount));
//         calculateChange();
//     }

//     private void loadPaidDetails() {
//         int selectedRow = tblPaid.getSelectedRow();
//         if (selectedRow == -1) return;

//         int invoiceId = (int) tblPaid.getValueAt(selectedRow, 0);
//         String patientName = (String) tblPaid.getValueAt(selectedRow, 1);

//         lblRecordId.setText("Mã Hóa Đơn: " + invoiceId);
//         lblPatientName.setText("Tên Bệnh Nhân: " + patientName);
        
//         // Khóa các ô và nút vì hóa đơn này đã trả tiền xong
//         txtCashReceived.setEnabled(false);
//         btnPay.setEnabled(false);
//         btnGenerateInvoice.setEnabled(false);

//         detailsModel.setRowCount(0);
//         currentTotalAmount = BigDecimal.ZERO;
//         currentAppliedServices.clear();

//         if (isMockDataEnabled) {
//             detailsModel.addRow(new Object[]{"Dịch vụ", "Khám bệnh (Mock)", 1, "150,000", "150,000"});
//             detailsModel.addRow(new Object[]{"Thuốc", "Paracetamol 500mg (Mock)", 10, "10,000", "100,000"});
//             lblTotalAmount.setText("250,000 VNĐ");
//             txtCashReceived.setText("300000");
//             lblChange.setText("50,000 VNĐ");
//             return;
//         }

//         List<BillingItems> items = invoiceBUS.getInvoiceItems(invoiceId);
//         for (BillingItems item : items) {
//             detailsModel.addRow(new Object[]{
//                 "Chi tiết", item.getItemName(), 1, 
//                 String.format("%,.0f", item.getPrice()), 
//                 String.format("%,.0f", item.getPrice())
//             });
//         }

//         for (InvoiceBUS.InvoiceDisplayData inv : currentPaidList) {
//             if (inv.getInvoiceId() == invoiceId) {
//                 lblTotalAmount.setText(String.format("%,.0f VNĐ", inv.getTotalAmount()));
//                 txtCashReceived.setText(inv.getPaidAmount().toString());
//                 BigDecimal change = inv.getPaidAmount().subtract(inv.getTotalAmount());
//                 lblChange.setText(String.format("%,.0f VNĐ", change));
//                 break;
//             }
//         }
//     }

//     private void generateInvoice() {
//         int selectedRow = tblPending.getSelectedRow();
//         if (selectedRow == -1) {
//             JOptionPane.showMessageDialog(this, "Vui lòng chọn một hồ sơ bên trái để tạo hóa đơn!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
//             return;
//         }

//         int recordId = (int) tblPending.getValueAt(selectedRow, 0);

//         int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn tạo hóa đơn cho Mã HS " + recordId + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
//         if (confirm == JOptionPane.YES_OPTION) {
//             if (isMockDataEnabled) {
//                 JOptionPane.showMessageDialog(this, "Tạo hóa đơn thành công! (Chế độ Mock)", "Thành công", JOptionPane.INFORMATION_MESSAGE);
//                 clearRightPanel();
//                 return;
//             }

//             String error = invoiceBUS.generateInvoice(recordId, currentAppliedServices);
            
//             if (error == null) {
//                 JOptionPane.showMessageDialog(this, "Tạo hóa đơn thành công! Khách hàng có thể tiến hành thanh toán.", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                
//                 // Cập nhật lại giao diện sau khi tạo thành công
//                 loadPendingRecords();
//             } else {
//                 JOptionPane.showMessageDialog(this, error, "Lỗi", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     private void processPayment() {
//         int selectedRow = tblPending.getSelectedRow();
//         if (selectedRow == -1) {
//             JOptionPane.showMessageDialog(this, "Vui lòng chọn một hồ sơ bên trái để thanh toán!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
//             return;
//         }

//         String input = txtCashReceived.getText().trim();
//         if (input.isEmpty()) {
//             JOptionPane.showMessageDialog(this, "Vui lòng nhập số tiền khách đưa!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
//             return;
//         }

//         BigDecimal cashReceived;
//         try {
//             cashReceived = new BigDecimal(input);
//         } catch (NumberFormatException ex) {
//             JOptionPane.showMessageDialog(this, "Số tiền không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
//             return;
//         }

//         if (cashReceived.compareTo(currentTotalAmount) < 0) {
//             JOptionPane.showMessageDialog(this, "Số tiền khách đưa không đủ để thanh toán!", "Lỗi", JOptionPane.ERROR_MESSAGE);
//             return;
//         }

//         int recordId = (int) tblPending.getValueAt(selectedRow, 0);

//         int confirm = JOptionPane.showConfirmDialog(this, "Xác nhận thanh toán cho Mã HS " + recordId + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
//         if (confirm == JOptionPane.YES_OPTION) {
//             if (isMockDataEnabled) {
//                 JOptionPane.showMessageDialog(this, "Thanh toán thành công! (Chế độ Mock)", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                
//                 // Cập nhật danh sách Mock
//                 MedicalRecord paidRecord = null;
//                 for (MedicalRecord r : currentPendingList) {
//                     if (r.getId() == recordId) {
//                         paidRecord = r;
//                         break;
//                     }
//                 }
//                 if (paidRecord != null) {
//                     currentPendingList.remove(paidRecord);
//                     String pName = paidRecord.getId() == 991 ? "Bệnh nhân Mock 1" : "Bệnh nhân Mock 2";
//                     currentPaidList.add(new InvoiceBUS.InvoiceDisplayData(2000 + recordId, recordId, pName, currentTotalAmount, cashReceived, BillingRecordStatus.PAID, LocalDateTime.now()));
//                 }
                
//                 filterAllLists();
//                 clearRightPanel();
//                 return;
//             }

//             // Bước 1: Kiểm tra xem hồ sơ đã có hóa đơn (UNPAID) chưa, nếu chưa thì tạo mới
//             int invoiceId = -1;
//             List<InvoiceBUS.InvoiceDisplayData> allInvoices = invoiceBUS.getAllInvoicesForDisplay();
//             for (InvoiceBUS.InvoiceDisplayData inv : allInvoices) {
//                 if (inv.getMedicalRecordId() == recordId) {
//                     invoiceId = inv.getInvoiceId();
//                     break;
//                 }
//             }
            
//             if (invoiceId == -1) {
//                 String genError = invoiceBUS.generateInvoice(recordId, currentAppliedServices);
//                 if (genError != null) {
//                     JOptionPane.showMessageDialog(this, genError, "Lỗi tạo hóa đơn", JOptionPane.ERROR_MESSAGE);
//                     return;
//                 }
//                 // Lấy lại ID sau khi tạo thành công
//                 allInvoices = invoiceBUS.getAllInvoicesForDisplay();
//                 for (InvoiceBUS.InvoiceDisplayData inv : allInvoices) {
//                     if (inv.getMedicalRecordId() == recordId) {
//                         invoiceId = inv.getInvoiceId();
//                         break;
//                     }
//                 }
//             }

//             if (invoiceId == -1) {
//                 JOptionPane.showMessageDialog(this, "Không tìm thấy mã hóa đơn để thanh toán!", "Lỗi", JOptionPane.ERROR_MESSAGE);
//                 return;
//             }

//             // Bước 3: Thực hiện thanh toán
//             String payError = invoiceBUS.processPayment(invoiceId, cashReceived);
            
//             if (payError == null) {
//                 JOptionPane.showMessageDialog(this, "Thanh toán thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                
//                 // Làm mới giao diện
//                 loadPendingRecords();
//                 clearRightPanel();
//             } else {
//                 JOptionPane.showMessageDialog(this, payError, "Lỗi thanh toán", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     private void calculateChange() {
//         String input = txtCashReceived.getText().trim();
//         if (input.isEmpty()) {
//             lblChange.setText("0 VNĐ");
//             lblChange.setForeground(new Color(0, 150, 0));
//             return;
//         }

//         try {
//             BigDecimal cashReceived = new BigDecimal(input);
//             BigDecimal change = cashReceived.subtract(currentTotalAmount);

//             if (change.compareTo(BigDecimal.ZERO) < 0) {
//                 lblChange.setText("Chưa đủ tiền!");
//                 lblChange.setForeground(Color.RED);
//             } else {
//                 lblChange.setText(String.format("%,.0f VNĐ", change));
//                 lblChange.setForeground(new Color(0, 150, 0));
//             }
//         } catch (NumberFormatException ex) {
//             lblChange.setText("Nhập sai số!");
//             lblChange.setForeground(Color.RED);
//         }
//     }

//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(() -> {
//             try {
//                 UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//             } catch (Exception e) {
//                 e.printStackTrace();
//             }
//             new InvoiceUI().setVisible(true);
//         });
//     }
// }
