package com.mycompany.quanlyhosobenhnhan.GUI.operation;

import com.mycompany.quanlyhosobenhnhan.BUS.medical.MedicalRecordBUS;
import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO; // Tạm thời để lấy tên bệnh nhân
import com.mycompany.quanlyhosobenhnhan.Entity.medical.Disease;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordDisease;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.MedicalRecordStatus;
import com.mycompany.quanlyhosobenhnhan.util.MockDataGenerator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MedicalExaminationUI extends JFrame {

    // BUS Layer
    private final MedicalRecordBUS medicalRecordBUS = new MedicalRecordBUS();
    // Tạm thời để lấy tên bệnh nhân. Lý tưởng nhất, BUS nên cung cấp một DTO.
    private final PatientDAO patientDAO = new PatientDAO();

    // UI Components
    private JList<Appointment> waitingList;
    private DefaultListModel<Appointment> waitingListModel;

    private JPanel pnlRight;
    private JLabel lblPatientName, lblPatientInfo;
    private JTextArea txtSymptoms, txtDiagnosis;
    private JTable tblDiagnosedDiseases;
    private DefaultTableModel diagnosedDiseasesModel;

    private JButton btnStart, btnSave, btnComplete, btnAddDisease, btnRemoveDisease;

    // State variables
    private Appointment currentAppointment;
    private MedicalRecord currentMedicalRecord;
    private final int currentDoctorId = 1; // Hardcoded for now
    
    // Chế độ chạy thử (Mock Mode)
    private boolean isMockMode = false;

    public MedicalExaminationUI() {
        this(false);
    }

    public MedicalExaminationUI(boolean isMockMode) {
        this.isMockMode = isMockMode;
        initUI();
        loadWaitingList();
        setInitialState();
    }

    private void initUI() {
        setTitle("Khám Bệnh");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Left Panel: Waiting List ---
        JPanel pnlLeft = new JPanel(new BorderLayout());
        pnlLeft.setBorder(new TitledBorder("Danh sách chờ khám"));
        pnlLeft.setPreferredSize(new Dimension(300, 0));

        waitingListModel = new DefaultListModel<>();
        waitingList = new JList<>(waitingListModel);
        waitingList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        waitingList.setCellRenderer(new AppointmentListCellRenderer());
        waitingList.addListSelectionListener(this::onWaitingListSelectionChanged);

        pnlLeft.add(new JScrollPane(waitingList), BorderLayout.CENTER);

        // --- Right Panel: Examination Details ---
        pnlRight = new JPanel(new BorderLayout(10, 10));
        pnlRight.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Patient Info Header
        JPanel pnlPatientHeader = new JPanel();
        pnlPatientHeader.setLayout(new BoxLayout(pnlPatientHeader, BoxLayout.Y_AXIS));
        lblPatientName = new JLabel("Chưa chọn bệnh nhân");
        lblPatientName.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblPatientInfo = new JLabel("Tuổi: - | Giới tính: -");
        lblPatientInfo.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        pnlPatientHeader.add(lblPatientName);
        pnlPatientHeader.add(lblPatientInfo);

        // Main Examination Form
        JPanel pnlForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Symptoms
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 1.0;
        pnlForm.add(new JLabel("Triệu chứng:"), gbc);
        gbc.gridy = 1; gbc.weighty = 0.4;
        txtSymptoms = new JTextArea();
        pnlForm.add(new JScrollPane(txtSymptoms), gbc);

        // Diagnosis
        gbc.gridy = 2; gbc.weighty = 0;
        pnlForm.add(new JLabel("Chẩn đoán sơ bộ:"), gbc);
        gbc.gridy = 3; gbc.weighty = 0.4;
        txtDiagnosis = new JTextArea();
        pnlForm.add(new JScrollPane(txtDiagnosis), gbc);

        // Diagnosed Diseases Table
        gbc.gridy = 4; gbc.weighty = 0;
        JPanel pnlDiseaseHeader = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlDiseaseHeader.add(new JLabel("Bệnh đã chẩn đoán:"));
        btnAddDisease = new JButton("Thêm bệnh");
        btnRemoveDisease = new JButton("Xóa bệnh");
        pnlDiseaseHeader.add(btnAddDisease);
        pnlDiseaseHeader.add(btnRemoveDisease);
        pnlForm.add(pnlDiseaseHeader, gbc);

        gbc.gridy = 5; gbc.weighty = 0.2;
        diagnosedDiseasesModel = new DefaultTableModel(new String[]{"Mã bệnh", "Tên bệnh", "Ghi chú"}, 0);
        tblDiagnosedDiseases = new JTable(diagnosedDiseasesModel);
        pnlForm.add(new JScrollPane(tblDiagnosedDiseases), gbc);

        // Action Buttons
        JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnStart = new JButton("Bắt đầu khám");
        btnSave = new JButton("Lưu");
        btnComplete = new JButton("Hoàn tất khám");
        pnlActions.add(btnStart);
        pnlActions.add(btnSave);
        pnlActions.add(btnComplete);

        pnlRight.add(pnlPatientHeader, BorderLayout.NORTH);
        pnlRight.add(pnlForm, BorderLayout.CENTER);
        pnlRight.add(pnlActions, BorderLayout.SOUTH);

        // --- Main Split Pane ---
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, pnlLeft, pnlRight);
        splitPane.setDividerLocation(300);

        add(splitPane, BorderLayout.CENTER);

        // Add action listeners
        btnStart.addActionListener(e -> startExamination());
        btnSave.addActionListener(e -> saveExaminationDetails());
        btnComplete.addActionListener(e -> completeExamination());
        btnAddDisease.addActionListener(e -> showAddDiseaseDialog());
        btnRemoveDisease.addActionListener(e -> removeDiagnosedDisease());
    }

    private void setInitialState() {
        pnlRight.setVisible(false);
    }

    private void loadWaitingList() {
        waitingListModel.clear();
        List<Appointment> appointments;
        if (isMockMode) {
            appointments = MockDataGenerator.getDummyAppointments();
        } else {
            appointments = medicalRecordBUS.getWaitingAppointments(currentDoctorId);
        }
        for (Appointment app : appointments) {
            waitingListModel.addElement(app);
        }
    }

    private void onWaitingListSelectionChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting() && waitingList.getSelectedValue() != null) {
            currentAppointment = waitingList.getSelectedValue();
            pnlRight.setVisible(true);

            // Load patient info
            Patient patient;
            if (isMockMode) {
                patient = MockDataGenerator.getDummyPatient(currentAppointment.getPatientId());
            } else {
                patient = patientDAO.findById(currentAppointment.getPatientId());
            }
            if (patient != null) {
                lblPatientName.setText(patient.getFullName());
                lblPatientInfo.setText("Tuổi: " + patient.getDateOfBirth().until(java.time.LocalDate.now()).getYears() +
                        " | Giới tính: " + (patient.getGender() == 1 ? "Nam" : "Nữ"));
            }

            // Check for existing medical record
            // In a real app, you'd search for a record by appointmentId
            // For this skeleton, we assume we always start a new one.
            clearForm();
            btnStart.setEnabled(true);
            btnSave.setEnabled(false);
            btnComplete.setEnabled(false);
            btnAddDisease.setEnabled(false);
            btnRemoveDisease.setEnabled(false);
        }
    }

    private void startExamination() {
        if (currentAppointment == null) return;
        try {
            if (isMockMode) {
                // Giả lập tạo hồ sơ thành công
                currentMedicalRecord = new MedicalRecord();
                currentMedicalRecord.setId(999);
                currentMedicalRecord.setAppointmentId(currentAppointment.getId());
                currentMedicalRecord.setStatus(MedicalRecordStatus.IN_PROGRESS);
            } else {
                currentMedicalRecord = medicalRecordBUS.startExamination(currentAppointment.getId());
            }
            
            JOptionPane.showMessageDialog(this, "Bắt đầu khám cho bệnh nhân. ID hồ sơ: " + currentMedicalRecord.getId());

            // Update UI state
            btnStart.setEnabled(false);
            btnSave.setEnabled(true);
            btnComplete.setEnabled(true);
            btnAddDisease.setEnabled(true);
            btnRemoveDisease.setEnabled(true);
            txtSymptoms.setEditable(true);
            txtDiagnosis.setEditable(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi Bắt Đầu Khám", JOptionPane.ERROR_MESSAGE);
            // If failed, maybe refresh list or clear selection
            waitingList.clearSelection();
            pnlRight.setVisible(false);
        }
    }

    private void saveExaminationDetails() {
        if (currentMedicalRecord == null) return;

        currentMedicalRecord.setSymptomsNote(txtSymptoms.getText());
        currentMedicalRecord.setDiagnosisNote(txtDiagnosis.getText());

        if (isMockMode || medicalRecordBUS.saveExaminationDetails(currentMedicalRecord)) {
            JOptionPane.showMessageDialog(this, "Đã lưu thông tin khám.");
        } else {
            JOptionPane.showMessageDialog(this, "Lưu thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void completeExamination() {
        if (currentMedicalRecord == null) return;

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn hoàn tất hồ sơ này? Sẽ không thể chỉnh sửa sau khi hoàn tất.", "Xác nhận hoàn tất", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            // Save one last time before completing
            saveExaminationDetails();

            String result = isMockMode ? null : medicalRecordBUS.completeExamination(currentMedicalRecord.getId());
            if (result == null) {
                JOptionPane.showMessageDialog(this, "Đã hoàn tất hồ sơ khám.");
                loadWaitingList(); // Refresh waiting list
                pnlRight.setVisible(false); // Hide the form
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi: " + result, "Lỗi Hoàn Tất", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showAddDiseaseDialog() {
        if (currentMedicalRecord == null) return;

        // Simple dialog for searching and adding a disease
        JDialog dialog = new JDialog(this, "Thêm Bệnh Chẩn Đoán", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JTextField searchField = new JTextField();
        JList<Disease> diseaseList = new JList<>();
        DefaultListModel<Disease> diseaseListModel = new DefaultListModel<>();
        diseaseList.setModel(diseaseListModel);
        diseaseList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Disease) {
                    setText(((Disease) value).getName() + " (" + ((Disease) value).getCode() + ")");
                }
                return this;
            }
        });

        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                List<Disease> results = medicalRecordBUS.searchDiseases(searchField.getText());
                diseaseListModel.clear();
                results.forEach(diseaseListModel::addElement);
            }
        });

        JButton btnAdd = new JButton("Thêm");
        btnAdd.addActionListener(e -> {
            Disease selectedDisease = diseaseList.getSelectedValue();
            if (selectedDisease != null) {
                String note = JOptionPane.showInputDialog(dialog, "Nhập ghi chú cho bệnh này (nếu có):");
                if (isMockMode || medicalRecordBUS.addDiseaseToRecord(currentMedicalRecord.getId(), selectedDisease.getId(), note)) {
                    loadDiagnosedDiseases();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Thêm bệnh thất bại.");
                }
            }
        });

        dialog.add(searchField, BorderLayout.NORTH);
        dialog.add(new JScrollPane(diseaseList), BorderLayout.CENTER);
        dialog.add(btnAdd, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void removeDiagnosedDisease() {
        int selectedRow = tblDiagnosedDiseases.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một bệnh để xóa.");
            return;
        }

        // Assuming the disease ID is stored somewhere or can be retrieved.
        // This part is tricky without a proper DTO. Let's assume we can get it.
        // For this skeleton, we'll just show a message.
        JOptionPane.showMessageDialog(this, "Chức năng xóa bệnh sẽ được triển khai.");
        // In a real app:
        // int diseaseId = ...; // get from table model
        // if (medicalRecordBUS.removeDiseaseFromRecord(currentMedicalRecord.getId(), diseaseId)) {
        //     loadDiagnosedDiseases();
        // }
    }

    private void loadDiagnosedDiseases() {
        diagnosedDiseasesModel.setRowCount(0);
        if (currentMedicalRecord == null) return;

        List<MedicalRecordDisease> diseases = isMockMode ? new java.util.ArrayList<>() : medicalRecordBUS.getDiagnosedDiseases(currentMedicalRecord.getId());
        for (MedicalRecordDisease mrd : diseases) {
            Disease disease = medicalRecordBUS.getDiseaseById(mrd.getDiseaseId());
            if (disease != null) {
                diagnosedDiseasesModel.addRow(new Object[]{
                        disease.getCode(),
                        disease.getName(),
                        mrd.getNote()
                });
            }
        }
    }

    private void clearForm() {
        lblPatientName.setText("Chưa chọn bệnh nhân");
        lblPatientInfo.setText("Tuổi: - | Giới tính: -");
        txtSymptoms.setText("");
        txtDiagnosis.setText("");
        diagnosedDiseasesModel.setRowCount(0);
        currentAppointment = null;
        currentMedicalRecord = null;
    }

    // Custom renderer for the waiting list
    private class AppointmentListCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Appointment) {
                Appointment app = (Appointment) value;
                Patient patient;
                if (isMockMode) {
                    patient = MockDataGenerator.getDummyPatient(app.getPatientId());
                } else {
                    patient = patientDAO.findById(app.getPatientId());
                }
                String patientName = (patient != null) ? patient.getFullName() : "Không rõ";
                String time = app.getAppointmentTime().format(DateTimeFormatter.ofPattern("HH:mm"));
                setText("<html><b>" + time + "</b> - " + patientName + "</html>");
            }
            return this;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            // Mặc định chạy ở chế độ dữ liệu thật.
            // Để chạy chế độ Mock Mode (chỉ dùng cho mục đích phát triển/kiểm thử UI), thay đổi thành new MedicalExaminationUI(true).setVisible(true);
            new MedicalExaminationUI().setVisible(true);
        });
    }
}