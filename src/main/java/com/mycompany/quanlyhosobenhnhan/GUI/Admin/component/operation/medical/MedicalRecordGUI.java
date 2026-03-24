package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.medical;

import java.awt.Frame;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.medical.MedicalRecordViewerBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.medical.MedicalRecordViewerBUS.MedicalRecordDisplayData;
import com.mycompany.quanlyhosobenhnhan.BUS.medical.MedicalRecordViewerBUS.MedicalRecordInvoiceData;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.billing.MedicalRecordInvoiceDialog;
import com.mycompany.quanlyhosobenhnhan.enums.InvoiceStatus;
import com.mycompany.quanlyhosobenhnhan.util.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;
import com.mycompany.quanlyhosobenhnhan.util.TableColumnUtils;

import net.miginfocom.swing.MigLayout;

public class MedicalRecordGUI extends DashboardContentPanel {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final MedicalRecordViewerBUS medicalRecordBUS = new MedicalRecordViewerBUS();
    private final DoctorBUS doctorBUS = new DoctorBUS();

    private JTable medicalRecordTable;
    private DefaultTableModel medicalRecordTableModel;
    private JLabel lblRecordInfo;
    private JLabel lblSymptoms;
    private JLabel lblDiagnoses;
    private JButton btnViewInvoice;
    private JButton btnRefresh;

    private List<MedicalRecordDisplayData> currentRecords = List.of();

    public MedicalRecordGUI() {
        initUI();
        loadRecords();
    }

    private void initUI() {
        setLayout(new MigLayout("fill, insets 10", "[grow, fill][320!, fill]", "[]10[grow, fill]"));

        add(createHeaderPanel(), "span 2, growx, wrap");
        add(createTablePanel(), "grow");
        add(createDetailPanel(), "growy");
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 10", "[grow][130!][130!]", "[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Hồ sơ khám bệnh"));

        panel.add(new JLabel("Danh sách hồ sơ và hóa đơn chỉ đọc"), "growx");

        btnViewInvoice = new JButton("Xem hóa đơn");
        btnViewInvoice.addActionListener(e -> openInvoiceDialog());

        btnRefresh = new JButton("Làm mới");
        btnRefresh.addActionListener(e -> loadRecords());

        panel.add(btnViewInvoice, "growx");
        panel.add(btnRefresh, "growx");
        return panel;
    }

    private JScrollPane createTablePanel() {
        medicalRecordTableModel = new DefaultTableModel(
                new String[] { "Mã hồ sơ", "Ngày tạo", "Bệnh nhân", "SĐT", "Bác sĩ", "Hóa đơn" },
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        medicalRecordTable = new JTable(medicalRecordTableModel);
        medicalRecordTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        medicalRecordTable.setRowHeight(28);
        medicalRecordTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRecordDetail();
            }
        });

        TableColumnUtils.setFixedWidth(medicalRecordTable, 0, 85);
        TableColumnUtils.setFixedWidth(medicalRecordTable, 5, 110);

        JScrollPane scrollPane = new JScrollPane(medicalRecordTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách hồ sơ"));
        return scrollPane;
    }

    private JPanel createDetailPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 10, wrap 1", "[grow, fill]", "[]10[]10[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Chi tiết hồ sơ"));

        lblRecordInfo = new JLabel("Chọn một hồ sơ để xem chi tiết.");
        lblSymptoms = new JLabel("<html><b>Triệu chứng:</b> -</html>");
        lblDiagnoses = new JLabel("<html><b>Chẩn đoán:</b> -</html>");

        panel.add(lblRecordInfo, "growx");
        panel.add(lblSymptoms, "growx");
        panel.add(lblDiagnoses, "growx");
        return panel;
    }

    private void loadRecords() {
        medicalRecordTableModel.setRowCount(0);
        currentRecords = loadDataByCurrentRole();

        for (MedicalRecordDisplayData record : currentRecords) {
            medicalRecordTableModel.addRow(new Object[] {
                    record.getMedicalRecordId(),
                    record.getCreatedAt() != null ? DATE_TIME_FORMATTER.format(record.getCreatedAt()) : "-",
                    record.getPatientName(),
                    record.getPatientPhone(),
                    record.getDoctorName(),
                    record.hasInvoice() ? getInvoiceStatusText(record.getInvoiceStatus()) : "Chưa có"
            });
        }

        TableColumnUtils.packColumns(medicalRecordTable, 180, 0, 5);

        if (medicalRecordTableModel.getRowCount() > 0) {
            medicalRecordTable.setRowSelectionInterval(0, 0);
        } else {
            lblRecordInfo.setText("Không có hồ sơ khám bệnh.");
            lblSymptoms.setText("<html><b>Triệu chứng:</b> -</html>");
            lblDiagnoses.setText("<html><b>Chẩn đoán:</b> -</html>");
            btnViewInvoice.setEnabled(false);
        }
    }

    private List<MedicalRecordDisplayData> loadDataByCurrentRole() {
        if (SessionContext.getUser() != null && SessionContext.getUser().getRoleId() == 2) {
            Doctor doctor = doctorBUS.getByUserId(SessionContext.getUser().getId());
            if (doctor != null) {
                return medicalRecordBUS.getMedicalRecordsByDoctor(doctor.getId());
            }
        }
        return medicalRecordBUS.getAllMedicalRecords();
    }

    private void loadSelectedRecordDetail() {
        MedicalRecordDisplayData selectedRecord = getSelectedRecord();
        if (selectedRecord == null) {
            btnViewInvoice.setEnabled(false);
            return;
        }

        lblRecordInfo.setText("""
                <html><b>Hồ sơ:</b> %s &nbsp;&nbsp;&nbsp; <b>Bệnh nhân:</b> %s &nbsp;&nbsp;&nbsp; <b>Bác sĩ:</b> %s</html>
                """.formatted(
                selectedRecord.getMedicalRecordId(),
                selectedRecord.getPatientName(),
                selectedRecord.getDoctorName()));
        lblSymptoms.setText("<html><b>Triệu chứng:</b> " + safeHtml(selectedRecord.getSymptoms()) + "</html>");
        lblDiagnoses.setText("<html><b>Chẩn đoán:</b> " + safeHtml(selectedRecord.getDiagnoses()) + "</html>");
        btnViewInvoice.setEnabled(selectedRecord.hasInvoice());
    }

    private void openInvoiceDialog() {
        MedicalRecordDisplayData selectedRecord = getSelectedRecord();
        if (selectedRecord == null) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn hồ sơ cần xem hóa đơn.",
                    "Thiếu lựa chọn",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!selectedRecord.hasInvoice()) {
            JOptionPane.showMessageDialog(this,
                    "Hồ sơ này chưa có hóa đơn.",
                    "Chưa có hóa đơn",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        MedicalRecordInvoiceData invoiceData = medicalRecordBUS.getInvoiceData(selectedRecord.getMedicalRecordId());
        if (invoiceData == null) {
            JOptionPane.showMessageDialog(this,
                    "Không thể tải dữ liệu hóa đơn cho hồ sơ đã chọn.",
                    "Lỗi dữ liệu",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Frame owner = JOptionPane.getFrameForComponent(this);
        MedicalRecordInvoiceDialog dialog = new MedicalRecordInvoiceDialog(owner, invoiceData);
        dialog.setVisible(true);
    }

    private MedicalRecordDisplayData getSelectedRecord() {
        int selectedRow = medicalRecordTable.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }

        int modelRow = medicalRecordTable.convertRowIndexToModel(selectedRow);
        int medicalRecordId = (int) medicalRecordTableModel.getValueAt(modelRow, 0);
        return currentRecords.stream()
                .filter(record -> record.getMedicalRecordId() == medicalRecordId)
                .findFirst()
                .orElse(null);
    }

    private String getInvoiceStatusText(InvoiceStatus status) {
        if (status == null) {
            return "-";
        }
        return switch (status) {
            case UNPAID -> "Chưa thanh toán";
            case PAID -> "Đã thanh toán";
        };
    }

    private String safeHtml(String text) {
        if (text == null || text.isBlank()) {
            return "-";
        }
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
