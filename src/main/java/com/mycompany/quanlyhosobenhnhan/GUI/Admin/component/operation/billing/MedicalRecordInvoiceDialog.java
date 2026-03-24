package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.billing;

import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.medical.MedicalRecordViewerBUS.InvoiceItemData;
import com.mycompany.quanlyhosobenhnhan.BUS.medical.MedicalRecordViewerBUS.MedicalRecordInvoiceData;
import com.mycompany.quanlyhosobenhnhan.enums.InvoiceStatus;
import com.mycompany.quanlyhosobenhnhan.util.TableColumnUtils;

import net.miginfocom.swing.MigLayout;

public class MedicalRecordInvoiceDialog extends JDialog {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final JTable itemsTable;
    private final DefaultTableModel itemsTableModel;
    private final JLabel lblInvoiceInfo;
    private final JLabel lblPatientInfo;
    private final JButton btnBack;

    public MedicalRecordInvoiceDialog(Frame owner, MedicalRecordInvoiceData invoiceData) {
        super(owner, "Hóa đơn hồ sơ #" + invoiceData.getMedicalRecordId(), false);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new MigLayout("fill, insets 10, wrap 1", "[grow, fill]", "[]10[]10[grow, fill]10[]"));

        lblInvoiceInfo = new JLabel();
        lblPatientInfo = new JLabel();
        btnBack = new JButton("Quay lại");
        btnBack.addActionListener(e -> dispose());

        itemsTableModel = new DefaultTableModel(new String[] { "Dịch vụ", "Giá", "Trạng thái item" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        itemsTable = new JTable(itemsTableModel);
        itemsTable.setEnabled(false);
        itemsTable.setRowSelectionAllowed(false);
        itemsTable.getTableHeader().setReorderingAllowed(false);

        add(createHeaderPanel(), "growx");
        add(createInfoPanel(), "growx");
        add(createItemsPanel(), "grow");
        add(createActionPanel(), "align right");

        bindInvoice(invoiceData);

        addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowLostFocus(WindowEvent e) {
                dispose();
            }
        });

        setSize(720, 460);
        setLocationRelativeTo(owner);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 12", "[grow]", "[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin hóa đơn"));
        panel.add(lblInvoiceInfo, "growx");
        return panel;
    }

    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 12", "[grow]", "[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Thông tin hồ sơ"));
        panel.add(lblPatientInfo, "growx");
        return panel;
    }

    private JScrollPane createItemsPanel() {
        JScrollPane scrollPane = new JScrollPane(itemsTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Chi tiết hóa đơn"));
        return scrollPane;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new MigLayout("insets 0", "[]", "[]"));
        panel.add(btnBack, "w 110!");
        return panel;
    }

    private void bindInvoice(MedicalRecordInvoiceData invoiceData) {
        lblInvoiceInfo.setText("""
                <html><b>Mã hóa đơn:</b> %s &nbsp;&nbsp;&nbsp; <b>Ngày tạo:</b> %s &nbsp;&nbsp;&nbsp; <b>Trạng thái:</b> %s</html>
                """.formatted(
                invoiceData.getInvoiceId(),
                invoiceData.getCreatedAt() != null ? DATE_TIME_FORMATTER.format(invoiceData.getCreatedAt()) : "-",
                getStatusText(invoiceData.getStatus())));

        lblPatientInfo.setText("""
                <html><b>Hồ sơ:</b> %s &nbsp;&nbsp;&nbsp; <b>Bệnh nhân:</b> %s &nbsp;&nbsp;&nbsp; <b>Bác sĩ:</b> %s
                &nbsp;&nbsp;&nbsp; <b>Tổng tiền:</b> %s &nbsp;&nbsp;&nbsp; <b>Đã thanh toán:</b> %s</html>
                """.formatted(
                invoiceData.getMedicalRecordId(),
                invoiceData.getPatientName(),
                invoiceData.getDoctorName(),
                formatMoney(invoiceData.getTotalAmount()),
                formatMoney(invoiceData.getPaidAmount())));

        itemsTableModel.setRowCount(0);
        for (InvoiceItemData item : invoiceData.getItems()) {
            itemsTableModel.addRow(new Object[] {
                    item.getItemName(),
                    formatMoney(item.getPrice()),
                    item.getStatus()
            });
        }

        TableColumnUtils.packColumns(itemsTable, 240);
    }

    private String formatMoney(BigDecimal value) {
        return value == null ? "0" : value.stripTrailingZeros().toPlainString();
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
}
