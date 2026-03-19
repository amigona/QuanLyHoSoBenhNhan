// package com.mycompany.quanlyhosobenhnhan.GUI.operation;

// import com.mycompany.quanlyhosobenhnhan.BUS.medical.MedicalRecordBUS;
// import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS.AppointmentDisplayData;
// import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;
// import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordDisease;
// import com.mycompany.quanlyhosobenhnhan.Entity.medical.Disease;
// import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
// import com.mycompany.quanlyhosobenhnhan.enums.MedicalRecordStatus;
// import net.miginfocom.swing.MigLayout;

// import javax.swing.*;
// import javax.swing.border.TitledBorder;
// import javax.swing.table.DefaultTableCellRenderer;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.time.format.DateTimeFormatter;
// import java.util.List;

// public class MedicalExaminationUI extends JFrame {

//     // Components - Form nhập liệu
//     private JTextField txtId;
//     private JComboBox<AppointmentDisplayData> cboAppointment;
//     private JTextArea txtSymptoms;
//     private JTextArea txtDiagnosis;
//     private JComboBox<MedicalRecordStatus> cboStatus;
//     private JTable tblDiseases;
//     private DefaultTableModel diseaseModel;

//     // Components - Bảng danh sách
//     private JTable tblRecords;
//     private DefaultTableModel recordModel;

//     // Components - Nút CRUD
//     private JButton btnAdd;
//     private JButton btnUpdate;
//     private JButton btnDelete;
//     private JButton btnClear;

//     // BUS
//     private final MedicalRecordBUS medicalRecordBUS = new MedicalRecordBUS();

//     // Phông chữ hệ thống
//     private final Font fontTitle = new Font("Segoe UI", Font.BOLD, 24);
//     private final Font fontNormal = new Font("Segoe UI", Font.PLAIN, 14);
//     private final Font fontBtn = new Font("Segoe UI", Font.BOLD, 14);

//     public MedicalExaminationUI() {
//         initComponents();
//         loadAppointmentsToComboBox();
//         loadRecordsToTable();
//     }

//     private void initComponents() {
//         setTitle("Quản Lý Hồ Sơ Khám Bệnh");
//         setSize(1250, 850);
//         setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // --- MAIN LAYOUT ---
//         setLayout(new MigLayout("fill, insets 20", "[450!, fill][grow, fill]", "[][grow, fill]"));

//         // Tiêu đề
//         JLabel lblTitle = new JLabel("QUẢN LÝ HỒ SƠ KHÁM BỆNH");
//         lblTitle.setFont(fontTitle);
//         add(lblTitle, "span, center, gapbottom 15, wrap");

//         // =======================================================
//         // KHU VỰC TRÁI: FORM NHẬP LIỆU (CRUD)
//         // =======================================================
//         JPanel pnlForm = new JPanel(new MigLayout("wrap 2, fillx, insets 15", "[right][grow, fill]", "[]15[]15[]15[]15[]15[]15[]"));
//         pnlForm.setBorder(BorderFactory.createTitledBorder(null, "Thông tin hồ sơ", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, fontBtn));

//         JLabel lblId = new JLabel("ID Hồ sơ:");
//         lblId.setFont(fontNormal);
//         pnlForm.add(lblId);
//         txtId = new JTextField();
//         txtId.setFont(fontNormal);
//         txtId.setEditable(false); // Chỉ hiển thị, không cho phép sửa
//         pnlForm.add(txtId);

//         JLabel lblAppointment = new JLabel("Lịch hẹn chờ:");
//         lblAppointment.setFont(fontNormal);
//         pnlForm.add(lblAppointment);
//         cboAppointment = new JComboBox<>();
//         cboAppointment.setFont(fontNormal);
//         cboAppointment.setRenderer(new DefaultListCellRenderer() {
//             @Override
//             public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
//                 super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
//                 if (value instanceof AppointmentDisplayData) {
//                     AppointmentDisplayData data = (AppointmentDisplayData) value;
//                     setText(data.getPatientName() + " - " + data.getAppointmentTime().format(DateTimeFormatter.ofPattern("dd/MM HH:mm")));
//                 }
//                 return this;
//             }
//         });
//         pnlForm.add(cboAppointment);

//         JLabel lblSymptoms = new JLabel("Triệu chứng:");
//         lblSymptoms.setFont(fontNormal);
//         pnlForm.add(lblSymptoms, "aligny top");
//         txtSymptoms = new JTextArea();
//         txtSymptoms.setFont(fontNormal);
//         txtSymptoms.setLineWrap(true);
//         txtSymptoms.setWrapStyleWord(true);
//         pnlForm.add(new JScrollPane(txtSymptoms), "h 100:120:150");

//         JLabel lblDiagnosis = new JLabel("Chẩn đoán:");
//         lblDiagnosis.setFont(fontNormal);
//         pnlForm.add(lblDiagnosis, "aligny top");
//         txtDiagnosis = new JTextArea();
//         txtDiagnosis.setFont(fontNormal);
//         txtDiagnosis.setLineWrap(true);
//         txtDiagnosis.setWrapStyleWord(true);
//         pnlForm.add(new JScrollPane(txtDiagnosis), "h 100:120:150");

//         JLabel lblStatus = new JLabel("Trạng thái:");
//         lblStatus.setFont(fontNormal);
//         pnlForm.add(lblStatus);
//         cboStatus = new JComboBox<>(MedicalRecordStatus.values());
//         cboStatus.setFont(fontNormal);
//         pnlForm.add(cboStatus);

//         JLabel lblDisease = new JLabel("Bệnh kèm theo:");
//         lblDisease.setFont(fontNormal);
//         pnlForm.add(lblDisease, "aligny top");

//         JPanel pnlDisease = new JPanel(new MigLayout("insets 0, fill", "[grow]", "[][grow]"));
//         JPanel pnlDiseaseHeader = new JPanel(new MigLayout("insets 0", "[grow][]"));
//         JButton btnAddDisease = new JButton("+ Thêm");
//         JButton btnRemoveDisease = new JButton("- Xóa");
//         pnlDiseaseHeader.add(btnAddDisease, "align right, split 2");
//         pnlDiseaseHeader.add(btnRemoveDisease);
//         pnlDisease.add(pnlDiseaseHeader, "growx, wrap");

//         diseaseModel = new DefaultTableModel(new String[]{"ID", "Mã ICD", "Tên Bệnh"}, 0) {
//             @Override public boolean isCellEditable(int row, int column) { return false; }
//         };
//         tblDiseases = new JTable(diseaseModel);
//         tblDiseases.setFont(fontNormal);
//         tblDiseases.setRowHeight(25);
//         tblDiseases.getColumnModel().getColumn(0).setMinWidth(0); // Ẩn cột ID
//         tblDiseases.getColumnModel().getColumn(0).setMaxWidth(0);
//         pnlDisease.add(new JScrollPane(tblDiseases), "h 100:120:150, grow");
//         pnlForm.add(pnlDisease, "grow");

//         // Sub-panel cho các nút
//         JPanel pnlButtons = new JPanel(new MigLayout("insets 0, center", "[][][][]"));
//         btnAdd = new JButton("Thêm");
//         btnUpdate = new JButton("Sửa");
//         btnDelete = new JButton("Xóa");
//         btnClear = new JButton("Làm mới");

//         JButton[] btns = {btnAdd, btnUpdate, btnDelete, btnClear};
//         for (JButton btn : btns) {
//             btn.setFont(fontBtn);
//             pnlButtons.add(btn, "sg btn");
//         }
//         pnlForm.add(pnlButtons, "span 2, center, gaptop 15");

//         add(pnlForm, "aligny top");

//         // =======================================================
//         // KHU VỰC PHẢI: BẢNG DANH SÁCH HỒ SƠ
//         // =======================================================
//         JPanel pnlTable = new JPanel(new BorderLayout());
//         pnlTable.setBorder(BorderFactory.createTitledBorder(null, "Danh sách hồ sơ khám bệnh", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, fontBtn));

//         String[] columns = {"ID", "Tên Bệnh Nhân", "ID Lịch hẹn", "Triệu chứng", "Chẩn đoán", "Bệnh", "Trạng thái"};
//         recordModel = new DefaultTableModel(columns, 0) {
//             @Override
//             public boolean isCellEditable(int row, int column) {
//                 return false;
//             }
//         };
//         tblRecords = new JTable(recordModel);
//         tblRecords.setFont(fontNormal);
//         tblRecords.setRowHeight(28);
//         tblRecords.getTableHeader().setFont(fontBtn);
//         tblRecords.setAutoCreateRowSorter(true);
        
//         DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
//         centerRenderer.setHorizontalAlignment(JLabel.CENTER);
//         tblRecords.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
//         tblRecords.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
//         tblRecords.getColumnModel().getColumn(6).setCellRenderer(centerRenderer);
        
//         // Fix lỗi viền bằng cách cố định độ rộng các cột ID
//         tblRecords.getColumnModel().getColumn(0).setMinWidth(50);
//         tblRecords.getColumnModel().getColumn(0).setMaxWidth(60);
        
//         tblRecords.getColumnModel().getColumn(2).setMinWidth(90);
//         tblRecords.getColumnModel().getColumn(2).setMaxWidth(100);
        
//         tblRecords.getColumnModel().getColumn(6).setMinWidth(120);
//         tblRecords.getColumnModel().getColumn(6).setMaxWidth(130);

//         pnlTable.add(new JScrollPane(tblRecords), BorderLayout.CENTER);
//         add(pnlTable, "grow");

//         // =======================================================
//         // GẮN SỰ KIỆN CHO CÁC NÚT
//         // =======================================================
//         btnAdd.addActionListener(e -> addRecord());
//         btnUpdate.addActionListener(e -> updateRecord());
//         btnDelete.addActionListener(e -> deleteRecord());
//         btnClear.addActionListener(e -> clearForm());
        
//         btnAddDisease.addActionListener(e -> showAddDiseaseDialog());
//         btnRemoveDisease.addActionListener(e -> {
//             int row = tblDiseases.getSelectedRow();
//             if (row != -1) diseaseModel.removeRow(row);
//             else JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng để xóa!");
//         });

//         // Bắt sự kiện click vào bảng để load dữ liệu ngược lên Form
//         tblRecords.getSelectionModel().addListSelectionListener(e -> {
//             if (!e.getValueIsAdjusting() && tblRecords.getSelectedRow() != -1) {
//                 loadRecordToForm();
//             }
//         });
//     }

//     // =======================================================
//     // CÁC HÀM XỬ LÝ NGHIỆP VỤ (CRUD)
//     // =======================================================

//     private void showAddDiseaseDialog() {
//         JDialog dialog = new JDialog(this, "Tra cứu danh mục bệnh (ICD-10)", true);
//         dialog.setSize(600, 450);
//         dialog.setLocationRelativeTo(this);
//         dialog.setLayout(new MigLayout("fill, insets 10", "[grow]", "[][grow][]"));

//         JPanel pnlSearch = new JPanel(new MigLayout("insets 0", "[][grow][]", "[]"));
//         JLabel lblSearch = new JLabel("Tìm mã hoặc tên bệnh:");
//         lblSearch.setFont(fontBtn);
//         pnlSearch.add(lblSearch);
//         JTextField txtSearch = new JTextField();
//         txtSearch.setFont(fontNormal);
//         pnlSearch.add(txtSearch, "growx");
//         JButton btnSearch = new JButton("Tìm kiếm");
//         pnlSearch.add(btnSearch);
//         dialog.add(pnlSearch, "growx, wrap");

//         DefaultTableModel searchModel = new DefaultTableModel(new String[]{"ID", "Mã ICD", "Tên Bệnh Lý"}, 0) {
//             @Override public boolean isCellEditable(int row, int column) { return false; }
//         };
//         JTable tblSearch = new JTable(searchModel);
//         tblSearch.setFont(fontNormal);
//         tblSearch.setRowHeight(25);
//         tblSearch.getColumnModel().getColumn(0).setMinWidth(0);
//         tblSearch.getColumnModel().getColumn(0).setMaxWidth(0);
//         dialog.add(new JScrollPane(tblSearch), "grow, wrap");

//         btnSearch.addActionListener(e -> {
//             List<Disease> results = medicalRecordBUS.searchDiseases(txtSearch.getText().trim());
//             searchModel.setRowCount(0);
//             for (Disease d : results) searchModel.addRow(new Object[]{d.getId(), d.getCode(), d.getName()});
//         });
//         txtSearch.addActionListener(e -> btnSearch.doClick()); // Nhấn Enter để tìm

//         JPanel pnlButtons = new JPanel(new MigLayout("insets 0", "[grow, right][]", "[]"));
//         JButton btnSelect = new JButton("Chọn bệnh này");
//         btnSelect.setFont(fontBtn);
//         pnlButtons.add(btnSelect);
//         dialog.add(pnlButtons, "growx");

//         btnSelect.addActionListener(e -> {
//             int row = tblSearch.getSelectedRow();
//             if (row == -1) return;
//             diseaseModel.addRow(new Object[]{tblSearch.getValueAt(row, 0), tblSearch.getValueAt(row, 1), tblSearch.getValueAt(row, 2)});
//             dialog.dispose();
//         });

//         btnSearch.doClick(); // Mở lên load danh sách luôn
//         dialog.setVisible(true);
//     }

//     private void loadAppointmentsToComboBox() {
//         cboAppointment.removeAllItems();
//         // Tạm thời fix cứng là 1 để lấy danh sách hẹn chờ của bác sĩ 1
//         int currentDoctorId = 1; 
//         List<AppointmentDisplayData> upcoming = medicalRecordBUS.getWaitingAppointments(currentDoctorId);
//         for (AppointmentDisplayData app : upcoming) {
//             cboAppointment.addItem(app);
//         }
//     }

//     private void loadRecordsToTable() {
//         recordModel.setRowCount(0);
//         List<MedicalRecord> list = medicalRecordBUS.getAllRecords();
//         if (list != null) {
//             for (MedicalRecord r : list) {
//                 // Nối các mã bệnh thành một chuỗi để hiển thị
//                 List<MedicalRecordDisease> mrdList = medicalRecordBUS.getDiagnosedDiseases(r.getId());
//                 StringBuilder diseasesStr = new StringBuilder();
//                 for (int i = 0; i < mrdList.size(); i++) {
//                     Disease d = medicalRecordBUS.getDiseaseById(mrdList.get(i).getDiseaseId());
//                     if (d != null) {
//                         diseasesStr.append(d.getName());
//                         if (i < mrdList.size() - 1) diseasesStr.append(", ");
//                     }
//                 }

//                 Patient p = medicalRecordBUS.getPatientByAppointmentId(r.getAppointmentId());
//                 String patientName = (p != null) ? p.getFullName() : "Không rõ";

//                 recordModel.addRow(new Object[]{
//                     r.getId(), 
//                     patientName,
//                     r.getAppointmentId(), 
//                     r.getSymptomsNote(), 
//                     r.getDiagnosisNote(), 
//                     diseasesStr.toString(),
//                     r.getStatus()
//                 });
//             }
//         }
//     }

//     private void loadRecordToForm() {
//         int selectedRow = tblRecords.getSelectedRow();
//         if (selectedRow >= 0) {
//             int recordId = (int) tblRecords.getValueAt(selectedRow, 0);
//             txtId.setText(String.valueOf(recordId));
            
//             // Tìm lịch hẹn trong combobox khớp với ID trong bảng
//             int appointmentId = (int) tblRecords.getValueAt(selectedRow, 2);
//             boolean found = false;
//             for (int i = 0; i < cboAppointment.getItemCount(); i++) {
//                 if (cboAppointment.getItemAt(i).getId() == appointmentId) {
//                     cboAppointment.setSelectedIndex(i);
//                     found = true;
//                     break;
//                 }
//             }
            
//             // Nếu là hồ sơ cũ (không có trong danh sách chờ), tải riêng lịch hẹn đó lên
//             if (!found) {
//                 AppointmentDisplayData oldApp = medicalRecordBUS.getAppointmentDisplayData(appointmentId);
//                 if (oldApp != null) {
//                     cboAppointment.addItem(oldApp); // Nhét tạm vào combobox
//                     cboAppointment.setSelectedItem(oldApp); // Chọn nó
//                 } else {
//                     cboAppointment.setSelectedIndex(-1);
//                 }
//             }

//             txtSymptoms.setText((String) tblRecords.getValueAt(selectedRow, 3));
//             txtDiagnosis.setText((String) tblRecords.getValueAt(selectedRow, 4));
//             cboStatus.setSelectedItem((MedicalRecordStatus) tblRecords.getValueAt(selectedRow, 6));

//             // Load danh sách ICD-10
//             diseaseModel.setRowCount(0);
//             List<MedicalRecordDisease> mrdList = medicalRecordBUS.getDiagnosedDiseases(recordId);
//             for (MedicalRecordDisease mrd : mrdList) {
//                 Disease d = medicalRecordBUS.getDiseaseById(mrd.getDiseaseId());
//                 if (d != null) {
//                     diseaseModel.addRow(new Object[]{d.getId(), d.getCode(), d.getName()});
//                 }
//             }
//         }
//     }

//     private void addRecord() {
//         AppointmentDisplayData selectedApp = (AppointmentDisplayData) cboAppointment.getSelectedItem();
//         if (selectedApp == null) {
//             JOptionPane.showMessageDialog(this, "Vui lòng chọn lịch hẹn!");
//             return;
//         }
        
//         try {
//             // Lấy thông tin ID bệnh nhân dựa trên lịch hẹn để nạp vào MedicalRecord
//             Patient p = medicalRecordBUS.getPatientByAppointmentId(selectedApp.getId());
//             if (p == null) {
//                 JOptionPane.showMessageDialog(this, "Không thể tìm thấy bệnh nhân từ lịch hẹn này!");
//                 return;
//             }

//             MedicalRecord newRecord = new MedicalRecord();
//             newRecord.setAppointmentId(selectedApp.getId());
//             newRecord.setPatientId(p.getId());
//             newRecord.setDoctorId(selectedApp.getDoctorId());
//             newRecord.setSymptomsNote(txtSymptoms.getText().trim());
//             newRecord.setDiagnosisNote(txtDiagnosis.getText().trim());
//             newRecord.setStatus((MedicalRecordStatus) cboStatus.getSelectedItem());
            
//             Integer newId = medicalRecordBUS.insertRecord(newRecord);
//             if (newId != null) {
//                 saveDiseasesFromTable(newId);
//                 JOptionPane.showMessageDialog(this, "Thêm hồ sơ thành công!");
//                 loadRecordsToTable();
//                 clearForm();
//             } else {
//                 JOptionPane.showMessageDialog(this, "Lỗi khi thêm hồ sơ!");
//             }
//         } catch (Exception ex) {
//             JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
//         }
//     }

//     private void updateRecord() {
//         int selectedRow = tblRecords.getSelectedRow();
//         if (selectedRow == -1) {
//             JOptionPane.showMessageDialog(this, "Vui lòng chọn hồ sơ cần sửa từ bảng!");
//             return;
//         }
        
//         int recordId = (int) tblRecords.getValueAt(selectedRow, 0);
        
//         MedicalRecord record = medicalRecordBUS.getRecordById(recordId);
//         if (record != null) {
//             AppointmentDisplayData selectedApp = (AppointmentDisplayData) cboAppointment.getSelectedItem();
//             if (selectedApp != null) {
//                 record.setAppointmentId(selectedApp.getId());
                
//                 Patient p = medicalRecordBUS.getPatientByAppointmentId(selectedApp.getId());
//                 if (p != null) {
//                     record.setPatientId(p.getId());
//                 }
//                 record.setDoctorId(selectedApp.getDoctorId());
//             }

//             record.setSymptomsNote(txtSymptoms.getText().trim());
//             record.setDiagnosisNote(txtDiagnosis.getText().trim());
//             record.setStatus((MedicalRecordStatus) cboStatus.getSelectedItem());
            
//             if (medicalRecordBUS.updateRecord(record)) {
//                 saveDiseasesFromTable(recordId);
//                 JOptionPane.showMessageDialog(this, "Sửa hồ sơ thành công!");
//                 loadRecordsToTable();
//                 clearForm();
//             } else {
//                 JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật hồ sơ!");
//             }
//         }
//     }

//     private void deleteRecord() {
//         int selectedRow = tblRecords.getSelectedRow();
//         if (selectedRow == -1) {
//             JOptionPane.showMessageDialog(this, "Vui lòng chọn hồ sơ cần xóa!");
//             return;
//         }
        
//         int recordId = (int) tblRecords.getValueAt(selectedRow, 0);
//         int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa hồ sơ ID " + recordId + "?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        
//         if (confirm == JOptionPane.YES_OPTION) {
//             if (medicalRecordBUS.deleteRecord(recordId)) {
//                 JOptionPane.showMessageDialog(this, "Xóa hồ sơ thành công!");
//                 loadRecordsToTable();
//                 clearForm();
//             } else {
//                 JOptionPane.showMessageDialog(this, "Lỗi khi xóa hồ sơ!");
//             }
//         }
//     }

//     private void saveDiseasesFromTable(int recordId) {
//         List<MedicalRecordDisease> list = new java.util.ArrayList<>();
//         for (int i = 0; i < diseaseModel.getRowCount(); i++) {
//             int diseaseId = (int) diseaseModel.getValueAt(i, 0);
//             list.add(new MedicalRecordDisease(recordId, diseaseId, ""));
//         }
//         medicalRecordBUS.saveRecordDiseases(recordId, list);
//     }

//     private void clearForm() {
//         txtId.setText("");
//         txtSymptoms.setText("");
//         txtDiagnosis.setText("");
//         cboAppointment.setSelectedIndex(-1);
//         cboStatus.setSelectedIndex(0);
//         if (diseaseModel != null) diseaseModel.setRowCount(0);
//         tblRecords.clearSelection();
//     }

//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(() -> {
//             try {
//                 UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//             } catch (Exception e) {
//                 e.printStackTrace();
//             }
//             new MedicalExaminationUI().setVisible(true);
//         });
//     }
// }
