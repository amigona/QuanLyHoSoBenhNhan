package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.billing;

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
import com.mycompany.quanlyhosobenhnhan.BUS.medical.MedicalRecordViewerBUS.MedicalRecordInvoiceData;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.InvoiceStatus;
import com.mycompany.quanlyhosobenhnhan.util.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;
import com.mycompany.quanlyhosobenhnhan.util.TableColumnUtils;

import net.miginfocom.swing.MigLayout;

public class InvoiceGUI extends DashboardContentPanel {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final MedicalRecordViewerBUS medicalRecordViewerBUS = new MedicalRecordViewerBUS();
    private final DoctorBUS doctorBUS = new DoctorBUS();

    private JTable invoiceTable;
    private DefaultTableModel invoiceTableModel;
    private JLabel lblInvoiceInfo;
    private JButton btnViewInvoice;
    private JButton btnRefresh;

    private List<MedicalRecordInvoiceData> currentInvoices = List.of();

    public InvoiceGUI() {
        initUI();
        loadInvoices();
    }

    private void initUI() {
        setLayout(new MigLayout("fill, insets 10", "[grow, fill][320!, fill]", "[]10[grow, fill]"));

        add(createHeaderPanel(), "span 2, growx, wrap");
        add(createInvoiceTablePanel(), "grow");
        add(createDetailPanel(), "growy");
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 10", "[grow][130!][130!]", "[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Trang hóa đơn"));

        panel.add(new JLabel("Danh sách hóa đơn chỉ đọc"), "growx");

        btnViewInvoice = new JButton("Xem hóa đơn");
        btnViewInvoice.addActionListener(e -> openSelectedInvoice());

        btnRefresh = new JButton("Làm mới");
        btnRefresh.addActionListener(e -> loadInvoices());

        panel.add(btnViewInvoice, "growx");
        panel.add(btnRefresh, "growx");
        return panel;
    }

    private JScrollPane createInvoiceTablePanel() {
        invoiceTableModel = new DefaultTableModel(
                new String[] { "Mã HĐ", "Mã HS", "Ngày tạo", "Bệnh nhân", "Bác sĩ", "Trạng thái", "Tổng tiền" },
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        invoiceTable = new JTable(invoiceTableModel);
        invoiceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        invoiceTable.setRowHeight(28);
        invoiceTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedInvoiceDetail();
            }
        });

        TableColumnUtils.setFixedWidth(invoiceTable, 0, 75);
        TableColumnUtils.setFixedWidth(invoiceTable, 1, 75);

        JScrollPane scrollPane = new JScrollPane(invoiceTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách hóa đơn"));
        return scrollPane;
    }

    private JPanel createDetailPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 10, wrap 1", "[grow, fill]", "[]10[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin nhanh"));

        lblInvoiceInfo = new JLabel("Chọn một hóa đơn để xem thông tin.");
        panel.add(lblInvoiceInfo, "growx");
        return panel;
    }

    private void loadInvoices() {
        invoiceTableModel.setRowCount(0);
        currentInvoices = loadInvoicesByCurrentRole();

        for (MedicalRecordInvoiceData invoice : currentInvoices) {
            invoiceTableModel.addRow(new Object[] {
                    invoice.getInvoiceId(),
                    invoice.getMedicalRecordId(),
                    invoice.getCreatedAt() != null ? DATE_TIME_FORMATTER.format(invoice.getCreatedAt()) : "-",
                    invoice.getPatientName(),
                    invoice.getDoctorName(),
                    getStatusText(invoice.getStatus()),
                    formatMoney(invoice.getTotalAmount())
            });
        }

        TableColumnUtils.packColumns(invoiceTable, 180, 0, 1);

        if (invoiceTableModel.getRowCount() > 0) {
            invoiceTable.setRowSelectionInterval(0, 0);
        } else {
            lblInvoiceInfo.setText("Không có hóa đơn nào.");
            btnViewInvoice.setEnabled(false);
        }
    }

    private List<MedicalRecordInvoiceData> loadInvoicesByCurrentRole() {
        if (SessionContext.getUser() != null && SessionContext.getUser().getRoleId() == 2) {
            Doctor doctor = doctorBUS.getByUserId(SessionContext.getUser().getId());
            if (doctor != null) {
                return medicalRecordViewerBUS.getInvoicesByDoctor(doctor.getId());
            }
        }
        return medicalRecordViewerBUS.getAllInvoices();
    }

    private void loadSelectedInvoiceDetail() {
        MedicalRecordInvoiceData selectedInvoice = getSelectedInvoice();
        if (selectedInvoice == null) {
            btnViewInvoice.setEnabled(false);
            return;
        }

        lblInvoiceInfo.setText("""
                <html><b>Hóa đơn:</b> %s &nbsp;&nbsp;&nbsp; <b>Hồ sơ:</b> %s &nbsp;&nbsp;&nbsp; <b>Bệnh nhân:</b> %s
                &nbsp;&nbsp;&nbsp; <b>Trạng thái:</b> %s</html>
                """.formatted(
                selectedInvoice.getInvoiceId(),
                selectedInvoice.getMedicalRecordId(),
                selectedInvoice.getPatientName(),
                getStatusText(selectedInvoice.getStatus())));
        btnViewInvoice.setEnabled(true);
    }

    private void openSelectedInvoice() {
        MedicalRecordInvoiceData selectedInvoice = getSelectedInvoice();
        if (selectedInvoice == null) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn hóa đơn cần xem.",
                    "Thiếu lựa chọn",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Frame owner = JOptionPane.getFrameForComponent(this);
        MedicalRecordInvoiceDialog dialog = new MedicalRecordInvoiceDialog(owner, selectedInvoice);
        dialog.setVisible(true);
    }

    private MedicalRecordInvoiceData getSelectedInvoice() {
        int selectedRow = invoiceTable.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }

        int modelRow = invoiceTable.convertRowIndexToModel(selectedRow);
        int invoiceId = (int) invoiceTableModel.getValueAt(modelRow, 0);
        return currentInvoices.stream()
                .filter(invoice -> invoice.getInvoiceId() == invoiceId)
                .findFirst()
                .orElse(null);
    }

    private String getStatusText(InvoiceStatus status) {
        if (status == null) {
            return "-";
        }
        return switch (status) {
            case UNPAID -> "Chưa thanh toán";
            case PAID -> "Đã thanh toán";
        };
    }

    private String formatMoney(java.math.BigDecimal value) {
        return value == null ? "0" : value.stripTrailingZeros().toPlainString();
    }
}
