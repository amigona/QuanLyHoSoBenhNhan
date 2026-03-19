package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation;

import java.math.BigDecimal;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.PrescriptionBUS.PrescriptionDetailData;
import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.PrescriptionBUS.PrescriptionItemDisplayData;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.TableColumnUtils;
import com.mycompany.quanlyhosobenhnhan.enums.PrescriptionStatus;

import net.miginfocom.swing.MigLayout;

public class PrescriptionDetailPanel extends DashboardContentPanel {

    private final JLabel lblPrescriptionId = new JLabel("-");
    private final JLabel lblMedicalRecordId = new JLabel("-");
    private final JLabel lblPatientName = new JLabel("-");
    private final JLabel lblPatientPhone = new JLabel("-");
    private final JLabel lblDoctorName = new JLabel("-");
    private final JLabel lblCreatedAt = new JLabel("-");
    private final JLabel lblExpiresAt = new JLabel("-");
    private final JLabel lblStatus = new JLabel("-");
    private final JLabel lblStockStatus = new JLabel("-");
    private final JLabel lblSummary = new JLabel("-");
    private final JTable itemTable;
    private final DefaultTableModel itemTableModel;

    public PrescriptionDetailPanel() {
        setLayout(new MigLayout("fill, insets 10", "[320::360, fill][grow, fill]", "[grow, fill]"));

        JPanel infoPanel = new JPanel(new MigLayout("wrap 2, fillx, insets 10", "[95::120, right][grow, fill]"));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Thông tin toa thuốc"));

        infoPanel.add(new JLabel("Mã toa:"));
        infoPanel.add(lblPrescriptionId, "growx");
        infoPanel.add(new JLabel("Mã HSBA:"));
        infoPanel.add(lblMedicalRecordId, "growx");
        infoPanel.add(new JLabel("Bệnh nhân:"));
        infoPanel.add(lblPatientName, "growx");
        infoPanel.add(new JLabel("Số điện thoại:"));
        infoPanel.add(lblPatientPhone, "growx");
        infoPanel.add(new JLabel("Bác sĩ kê toa:"));
        infoPanel.add(lblDoctorName, "growx");
        infoPanel.add(new JLabel("Ngày tạo:"));
        infoPanel.add(lblCreatedAt, "growx");
        infoPanel.add(new JLabel("Hết hạn:"));
        infoPanel.add(lblExpiresAt, "growx");
        infoPanel.add(new JLabel("Trạng thái:"));
        infoPanel.add(lblStatus, "growx");
        infoPanel.add(new JLabel("Kiểm tra kho:"));
        infoPanel.add(lblStockStatus, "growx");
        infoPanel.add(new JLabel("Tổng quan:"));
        infoPanel.add(lblSummary, "growx");

        itemTableModel = new DefaultTableModel(
                new String[] { "Thuốc", "Đơn vị", "SL kê", "Tồn kho", "Đơn giá", "Thành tiền", "Liều dùng",
                        "Hướng dẫn" },
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        itemTable = new JTable(itemTableModel);
        itemTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        TableColumnUtils.setFixedWidth(itemTable, 2, 60);
        TableColumnUtils.setFixedWidth(itemTable, 3, 70);

        JScrollPane itemScrollPane = new JScrollPane(itemTable);
        itemScrollPane.setBorder(BorderFactory.createTitledBorder("Chi tiết thuốc trong toa"));

        add(infoPanel, "grow");
        add(itemScrollPane, "grow");
    }

    public void setDetail(PrescriptionDetailData detail) {
        lblPrescriptionId.setText(String.valueOf(detail.getPrescriptionId()));
        lblMedicalRecordId.setText(String.valueOf(detail.getMedicalRecordId()));
        lblPatientName.setText(detail.getPatientName());
        lblPatientPhone.setText(detail.getPatientPhone().isBlank() ? "-" : detail.getPatientPhone());
        lblDoctorName.setText(detail.getDoctorName());
        lblCreatedAt.setText(detail.getCreatedAtText().isBlank() ? "-" : detail.getCreatedAtText());
        lblExpiresAt.setText(detail.getExpiresAtText().isBlank() ? "-" : detail.getExpiresAtText());
        lblStatus.setText(getStatusText(detail.getStatus()));
        lblStockStatus.setText(detail.isEnoughStock() ? "Đủ thuốc để bán" : "Chưa đủ thuốc trong kho");
        lblSummary.setText("Tổng " + detail.getItems().size() + " loại thuốc, "
                + detail.getTotalPrescribedQuantity() + " đơn vị, "
                + formatMoney(detail.getTotalAmount()));

        itemTableModel.setRowCount(0);
        for (PrescriptionItemDisplayData item : detail.getItems()) {
            itemTableModel.addRow(new Object[] {
                    item.getMedicineName(),
                    item.getUnit(),
                    item.getQuantity(),
                    item.getAvailableQuantity(),
                    formatMoney(item.getPrice()),
                    formatMoney(item.getLineTotal()),
                    item.getDosage(),
                    item.getInstruction()
            });
        }
        TableColumnUtils.packColumns(itemTable, 220, 2, 3);
    }

    private String getStatusText(PrescriptionStatus status) {
        if (status == null) {
            return "-";
        }
        return switch (status) {
            case WAITING_STOCK -> "Chờ đủ thuốc";
            case READY -> "Sẵn sàng bán";
            case DISPENSED -> "Đã bán";
            case CANCELLED -> "Đã hủy";
            case EXPIRED -> "Hết hạn";
        };
    }

    private String formatMoney(BigDecimal value) {
        return value == null ? "0" : value.stripTrailingZeros().toPlainString();
    }
}
