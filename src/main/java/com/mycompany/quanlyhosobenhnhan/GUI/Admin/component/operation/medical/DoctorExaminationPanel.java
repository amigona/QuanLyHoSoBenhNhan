package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.medical;

import java.awt.Window;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.MedicineBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS.AppointmentDisplayData;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineDTO;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.billing.ServicePanel;
import com.mycompany.quanlyhosobenhnhan.enums.MedicineStatus;
import com.mycompany.quanlyhosobenhnhan.util.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.util.TableColumnUtils;

import net.miginfocom.swing.MigLayout;

public class DoctorExaminationPanel extends DashboardContentPanel {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final AppointmentBUS appointmentBUS = new AppointmentBUS();
    private final MedicineBUS medicineBUS = new MedicineBUS();
    private final int appointmentId;

    private JLabel lblPageTitle;
    private JLabel lblPatientInformation;
    private JTextField txtClinicalSymptoms;
    private JTextField txtFinalDiagnosis;
    private JTable prescriptionTable;
    private DefaultTableModel prescriptionTableModel;
    private JTable servicesTable;
    private DefaultTableModel servicesTableModel;
    private JButton btnAddPrescription;
    private JButton btnEditPrescription;
    private JButton btnDeletePrescription;
    private JButton btnSave;
    private JButton btnCancel;
    private ServicePanel servicePanel;
    private boolean updatingMedicineSuggestion;

    private Runnable cancelHandler;

    public DoctorExaminationPanel(int appointmentId) {
        this.appointmentId = appointmentId;
        initUI();
        loadAppointmentInformation();
        updateActionState();
    }

    public void setCancelHandler(Runnable cancelHandler) {
        this.cancelHandler = cancelHandler;
    }

    private void initUI() {
        setLayout(new MigLayout("fillx, insets 10, wrap 1", "[grow, fill]", "[]10[]10[]10[grow, fill]"));

        add(createHeaderSection(), "growx");
        add(createPatientInformationSection(), "growx");
        add(createNotesSection(), "growx");
        add(createTablesSection(), "grow");
    }

    private JPanel createHeaderSection() {
        JPanel panel = new JPanel(new MigLayout("insets 12, fillx", "[grow, fill][pref!][pref!]", "[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Doctor Examination"));

        lblPageTitle = new JLabel("Appointment #" + appointmentId);
        panel.add(lblPageTitle, "growx");

        btnSave = new JButton("Save");
        btnSave.addActionListener(e -> saveExamination());

        btnCancel = new JButton("Quay lại");
        btnCancel.addActionListener(e -> cancelExamination());

        panel.add(btnSave, "growx");
        panel.add(btnCancel, "growx");
        return panel;
    }

    private JPanel createPatientInformationSection() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 12", "[grow]", "[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Patient Information"));

        lblPatientInformation = new JLabel("-");
        panel.add(lblPatientInformation, "growx");
        return panel;
    }

    private JPanel createClinicalSymptomsSection() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 12", "[grow]", "[grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Clinical Symptoms"));

        txtClinicalSymptoms = new JTextField();
        panel.add(txtClinicalSymptoms, "growx");
        return panel;
    }

    private JPanel createNotesSection() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 0", "[grow, fill, shrink 50][grow, fill, shrink 50]", "[grow, fill]"));
        panel.add(createClinicalSymptomsSection(), "grow");
        panel.add(createFinalDiagnosisSection(), "grow");
        return panel;
    }

    private JPanel createFinalDiagnosisSection() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 12", "[grow]", "[grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Final Diagnosis"));

        txtFinalDiagnosis = new JTextField();
        panel.add(txtFinalDiagnosis, "growx");
        return panel;
    }

    private JPanel createPrescriptionSection() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 12", "[grow]", "[][grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Prescription"));

        panel.add(createPrescriptionActionPanel(), "growx, wrap");
        panel.add(createPrescriptionTablePane(), "grow");
        return panel;
    }

    private JPanel createPrescriptionActionPanel() {
        JPanel panel = new JPanel(new MigLayout("insets 0, fillx, wrap 1", "[grow, fill]", "[]8[]"));

        panel.add(new JLabel("Danh sách thuốc kê cho bệnh nhân."), "growx");

        btnAddPrescription = new JButton("Add");
        btnAddPrescription.addActionListener(e -> showPrescriptionDialog(-1));
        btnEditPrescription = new JButton("Edit");
        btnEditPrescription.addActionListener(e -> editSelectedPrescription());
        btnDeletePrescription = new JButton("Delete");
        btnDeletePrescription.addActionListener(e -> deleteSelectedPrescription());

        JPanel buttonPanel = new JPanel(new MigLayout("insets 0, fillx", "[grow, fill][grow, fill][grow, fill]", "[]"));
        buttonPanel.add(btnAddPrescription, "growx");
        buttonPanel.add(btnEditPrescription, "growx");
        buttonPanel.add(btnDeletePrescription, "growx");

        panel.add(buttonPanel, "align right, wmin 260");
        return panel;
    }

    private JScrollPane createPrescriptionTablePane() {
        prescriptionTableModel = new DefaultTableModel(
                new String[] { "Medicine", "Quantity", "Dosage", "Instruction" },
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        prescriptionTable = new JTable(prescriptionTableModel);
        prescriptionTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        prescriptionTable.setRowHeight(28);
        prescriptionTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        prescriptionTable.getSelectionModel().addListSelectionListener(e -> updateActionState());

        TableColumnUtils.setFixedWidth(prescriptionTable, 1, 80);

        return new JScrollPane(prescriptionTable);
    }

    private JPanel createServicesSection() {
        servicePanel = new ServicePanel();
        syncServiceReferences();
        return servicePanel;
    }

    private JPanel createTablesSection() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 0", "[grow, fill, shrink 50][grow, fill, shrink 50]", "[grow, fill]"));
        panel.add(createPrescriptionSection(), "grow");
        panel.add(createServicesSection(), "grow");
        return panel;
    }

    private void loadAppointmentInformation() {
        AppointmentDisplayData appointment = appointmentBUS.getAppointmentDetail(appointmentId);
        if (appointment == null) {
            lblPatientInformation.setText("Không tìm thấy thông tin appointment.");
            return;
        }

        lblPageTitle.setText("Appointment #" + appointment.getId() + " - " + appointment.getPatientName());
        String appointmentTime = appointment.getAppointmentTime() != null
                ? DATE_TIME_FORMATTER.format(appointment.getAppointmentTime())
                : "-";
        String shiftText = appointment.getShift() != null ? appointment.getShift().getDisplayName() : "-";

        lblPatientInformation.setText("""
                <html>
                <b>Patient:</b> %s &nbsp;&nbsp;&nbsp;
                <b>Phone:</b> %s &nbsp;&nbsp;&nbsp;
                <b>Time:</b> %s &nbsp;&nbsp;&nbsp;
                <b>Slot:</b> %s - %s
                </html>
                """.formatted(
                appointment.getPatientName(),
                appointment.getPatientPhone(),
                appointmentTime,
                shiftText,
                appointment.getSlotNumber()));
    }

    private void updateActionState() {
        btnEditPrescription.setEnabled(prescriptionTable.getSelectedRow() >= 0);
        btnDeletePrescription.setEnabled(prescriptionTable.getSelectedRow() >= 0);
    }

    private void editSelectedPrescription() {
        int selectedRow = prescriptionTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn thuốc cần sửa.", "Thiếu lựa chọn",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        showPrescriptionDialog(prescriptionTable.convertRowIndexToModel(selectedRow));
    }

    private void deleteSelectedPrescription() {
        int selectedRow = prescriptionTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn thuốc cần xóa.", "Thiếu lựa chọn",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int modelRow = prescriptionTable.convertRowIndexToModel(selectedRow);
        prescriptionTableModel.removeRow(modelRow);
        updateActionState();
    }

    private void showPrescriptionDialog(int editingRow) {
        JTextField txtMedicine = new JTextField();
        JComboBox<MedicineDTO> cboMedicine = createMedicineSuggestionCombo();
        JTextField txtQuantity = new JTextField();
        JTextField txtDosage = new JTextField();
        JTextField txtInstruction = new JTextField();

        if (editingRow >= 0) {
            txtMedicine.setText(String.valueOf(prescriptionTableModel.getValueAt(editingRow, 0)));
            txtQuantity.setText(String.valueOf(prescriptionTableModel.getValueAt(editingRow, 1)));
            txtDosage.setText(String.valueOf(prescriptionTableModel.getValueAt(editingRow, 2)));
            txtInstruction.setText(String.valueOf(prescriptionTableModel.getValueAt(editingRow, 3)));
        }

        bindSuggestionSearch(
                txtMedicine,
                cboMedicine,
                getActiveMedicines(),
                MedicineDTO::getMedicineName,
                medicine -> txtMedicine.setText(medicine.getMedicineName()));

        JPanel form = new JPanel(new MigLayout("wrap 2, fillx, insets 10", "[100!][grow, fill]", "[]6[]6[]6[]6[]"));
        form.add(new JLabel("Medicine"));
        form.add(txtMedicine, "growx");
        form.add(new JLabel("ComboBox"));
        form.add(cboMedicine, "growx");
        form.add(new JLabel("Quantity"));
        form.add(txtQuantity, "growx");
        form.add(new JLabel("Dosage"));
        form.add(txtDosage, "growx");
        form.add(new JLabel("Instruction"));
        form.add(txtInstruction, "growx");

        int option = JOptionPane.showConfirmDialog(this, form,
                editingRow >= 0 ? "Edit Prescription" : "Add Prescription",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        if (txtMedicine.getText().trim().isEmpty() || txtQuantity.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Medicine và Quantity là bắt buộc.", "Thiếu dữ liệu",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        MedicineDTO selectedMedicine = (MedicineDTO) cboMedicine.getSelectedItem();
        if (selectedMedicine == null) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn thuốc từ combobox kết quả.",
                    "Thiếu dữ liệu",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object[] rowData = new Object[] {
                selectedMedicine.getMedicineName(),
                txtQuantity.getText().trim(),
                txtDosage.getText().trim(),
                txtInstruction.getText().trim()
        };

        if (editingRow >= 0) {
            for (int i = 0; i < rowData.length; i++) {
                prescriptionTableModel.setValueAt(rowData[i], editingRow, i);
            }
        } else {
            prescriptionTableModel.addRow(rowData);
        }

        TableColumnUtils.packColumns(prescriptionTable, 240, 1);
    }

    private void saveExamination() {
        JOptionPane.showMessageDialog(this,
                "Đã lưu giao diện khám bệnh cho appointment #" + appointmentId + ".\n"
                        + "Hiện tại panel này đã sẵn sàng để nối thêm BUS/DAO.",
                "Save",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void cancelExamination() {
        if (!confirmResetExamination()) {
            return;
        }

        if (cancelHandler != null) {
            cancelHandler.run();
            return;
        }

        Window window = SwingUtilities.getWindowAncestor(this);
        if (window != null) {
            window.dispose();
        }
    }

    public boolean confirmResetExamination() {
        int option = JOptionPane.showConfirmDialog(
                this,
                "Nếu rời khỏi trang khám, hồ sơ đang nhập sẽ được đặt lại. Bạn có muốn tiếp tục?",
                "Xác nhận rời trang khám",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        return option == JOptionPane.YES_OPTION;
    }

    private JComboBox<MedicineDTO> createMedicineSuggestionCombo() {
        JComboBox<MedicineDTO> comboBox = new JComboBox<>();
        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof MedicineDTO medicine) {
                    setText(medicine.getMedicineName() + " - " + medicine.getUnit());
                } else {
                    setText("Chọn thuốc gợi ý");
                }
                return this;
            }
        });
        return comboBox;
    }

    private List<MedicineDTO> getActiveMedicines() {
        return medicineBUS.getAllDTO().stream()
                .filter(medicine -> medicine.getStatus() == MedicineStatus.ACTIVE)
                .toList();
    }

    private void syncServiceReferences() {
        if (servicePanel == null) {
            return;
        }
        servicesTable = servicePanel.getServiceTable();
        servicesTableModel = servicePanel.getServiceTableModel();
    }

    private <T> void bindSuggestionSearch(
            JTextField textField,
            JComboBox<T> comboBox,
            List<T> source,
            java.util.function.Function<T, String> labelMapper,
            Consumer<T> selectionConsumer) {
        updateSuggestionModel(comboBox, source, labelMapper, textField.getText());

        textField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                refresh();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refresh();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refresh();
            }

            private void refresh() {
                updateSuggestionModel(comboBox, source, labelMapper, textField.getText());
            }
        });

        comboBox.addActionListener(e -> {
            if (updatingMedicineSuggestion) {
                return;
            }
            Object selected = comboBox.getSelectedItem();
            if (selected != null) {
                selectionConsumer.accept((T) selected);
            }
        });
    }

    private <T> void updateSuggestionModel(
            JComboBox<T> comboBox,
            List<T> source,
            java.util.function.Function<T, String> labelMapper,
            String keyword) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        DefaultComboBoxModel<T> model = new DefaultComboBoxModel<>();
        for (T item : source) {
            String label = labelMapper.apply(item);
            if (normalizedKeyword.isEmpty() || label.toLowerCase(Locale.ROOT).contains(normalizedKeyword)) {
                model.addElement(item);
            }
        }
        updatingMedicineSuggestion = true;
        comboBox.setModel(model);
        comboBox.setSelectedItem(null);
        updatingMedicineSuggestion = false;
    }

    private String formatMoney(BigDecimal value) {
        return value == null ? "0" : value.stripTrailingZeros().toPlainString();
    }
}
