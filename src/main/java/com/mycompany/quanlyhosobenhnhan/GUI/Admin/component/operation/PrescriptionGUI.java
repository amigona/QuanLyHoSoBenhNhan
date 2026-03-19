package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation;

import java.awt.Frame;
import java.math.BigDecimal;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.PrescriptionBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.PrescriptionBUS.PrescriptionDetailData;
import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.PrescriptionBUS.PrescriptionDisplayData;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.TableColumnUtils;
import com.mycompany.quanlyhosobenhnhan.enums.PrescriptionStatus;
import com.mycompany.quanlyhosobenhnhan.util.SearchUtil;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class PrescriptionGUI extends DashboardContentPanel {

    private final PrescriptionBUS prescriptionBUS = new PrescriptionBUS();

    private JTextField txtSearch;
    private JComboBox<Object> cboStatus;
    private JTable prescriptionTable;
    private DefaultTableModel prescriptionTableModel;

    public PrescriptionGUI() {
        initUI();
        loadPrescriptionTable(prescriptionBUS.getAllPrescriptions());
    }

    private void initUI() {
        setLayout(new MigLayout(
                "fillx, insets 10",
                "[grow, fill]",
                "[]10[]10[grow, fill]"));

        add(createSearchPanel(), "growx, wrap");
        add(createActionPanel(), "growx, wrap");
        add(createPrescriptionTablePanel(), "grow");
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(
                new MigLayout("insets 10", "[70::90, right][grow][80::100, right][100::140, fill][]", "[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Panel tra cứu toa thuốc"));

        txtSearch = new JTextField();
        cboStatus = new JComboBox<>();
        cboStatus.addItem("Tất cả");
        for (PrescriptionStatus status : PrescriptionStatus.values()) {
            cboStatus.addItem(status);
        }

        JButton btnSearch = new JButton("Tìm kiếm");
        btnSearch.addActionListener(e -> searchPrescriptions());
        JButton btnRefresh = new JButton("Làm mới");
        btnRefresh.addActionListener(e -> refreshData());

        panel.add(new JLabel("Từ khóa:"));
        panel.add(txtSearch, "growx");
        panel.add(new JLabel("Trạng thái:"));
        panel.add(cboStatus, "growx");
        panel.add(btnSearch);
        panel.add(btnRefresh);

        txtSearch.addActionListener(e -> searchPrescriptions());
        return panel;
    }

    private JScrollPane createPrescriptionTablePanel() {
        prescriptionTableModel = new DefaultTableModel(
                new String[] { "Mã toa", "HSBA", "Bệnh nhân", "Bác sĩ", "Ngày tạo", "Trạng thái", "Số thuốc",
                        "Tổng tiền", "Tồn kho" },
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        prescriptionTable = new JTable(prescriptionTableModel);
        prescriptionTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        prescriptionTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && prescriptionTable.getSelectedRow() >= 0) {
                // Giữ selection để thao tác, chi tiết xem qua panel phụ.
            }
        });
        prescriptionTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && prescriptionTable.getSelectedRow() >= 0) {
                    showDetailDialog();
                }
            }
        });
        TableColumnUtils.setFixedWidth(prescriptionTable, 0, 60);
        TableColumnUtils.setFixedWidth(prescriptionTable, 1, 60);
        TableColumnUtils.setFixedWidth(prescriptionTable, 6, 70);

        JScrollPane scrollPane = new JScrollPane(prescriptionTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Table danh sách toa thuốc"));
        return scrollPane;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new MigLayout("insets 10, fillx", "[grow][grow][grow][grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Panel thao tác"));

        JButton btnViewDetail = new JButton("Xem chi tiết");
        btnViewDetail.addActionListener(e -> showDetailDialog());

        JButton btnRecheck = new JButton("Kiểm tra lại trạng thái");
        btnRecheck.addActionListener(e -> syncStockStatus());

        JButton btnDispense = new JButton("Xác nhận bán thuốc");
        btnDispense.addActionListener(e -> dispensePrescription());

        JButton btnRefresh = new JButton("Làm mới dữ liệu");
        btnRefresh.addActionListener(e -> refreshData());

        panel.add(btnViewDetail, "growx");
        panel.add(btnRecheck, "growx");
        panel.add(btnDispense, "growx");
        panel.add(btnRefresh, "growx");
        return panel;
    }

    private void loadPrescriptionTable(List<PrescriptionDisplayData> prescriptions) {
        prescriptionTableModel.setRowCount(0);
        for (PrescriptionDisplayData data : prescriptions) {
            prescriptionTableModel.addRow(new Object[] {
                    data.getPrescriptionId(),
                    data.getMedicalRecordId(),
                    data.getPatientName(),
                    data.getDoctorName(),
                    data.getCreatedAtText(),
                    getStatusText(data.getStatus()),
                    data.getItemCount(),
                    formatMoney(data.getTotalAmount()),
                    data.isEnoughStock() ? "Đủ thuốc" : "Thiếu thuốc"
            });
        }

        TableColumnUtils.packColumns(prescriptionTable, 160, 0, 1, 6);

        if (prescriptionTableModel.getRowCount() > 0) {
            prescriptionTable.setRowSelectionInterval(0, 0);
        }
    }

    private PrescriptionDetailData getSelectedDetail() {
        Integer prescriptionId = getSelectedPrescriptionId();
        if (prescriptionId == null) {
            return null;
        }
        return prescriptionBUS.getPrescriptionDetail(prescriptionId);
    }

    private void showDetailDialog() {
        PrescriptionDetailData detail = getSelectedDetail();
        if (detail == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn toa thuốc để xem chi tiết.", "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        PrescriptionDetailPanel detailPanel = new PrescriptionDetailPanel();
        detailPanel.setDetail(detail);

        Frame owner = JOptionPane.getFrameForComponent(this);
        JDialog dialog = new JDialog(owner, "Chi tiết toa thuốc #" + detail.getPrescriptionId(), true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setContentPane(detailPanel);
        dialog.setSize(980, 460);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void loadPrescriptionDetail(int prescriptionId) {
        PrescriptionDetailData detail = prescriptionBUS.getPrescriptionDetail(prescriptionId);
        if (detail == null) {
            return;
        }
    }

    private void searchPrescriptions() {
        String keyword = txtSearch.getText();
        PrescriptionStatus status = SearchUtil.getEnumSelection(cboStatus.getSelectedItem(), PrescriptionStatus.class);
        loadPrescriptionTable(prescriptionBUS.searchPrescriptions(keyword, status));
    }

    private void syncStockStatus() {
        Integer prescriptionId = getSelectedPrescriptionId();
        if (prescriptionId == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn toa thuốc cần cập nhật.", "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            prescriptionBUS.refreshStockStatus(prescriptionId);
            refreshDataPreservingSelection(prescriptionId);
            JOptionPane.showMessageDialog(this, "Đã cập nhật trạng thái toa thuốc theo tồn kho.", "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void dispensePrescription() {
        Integer prescriptionId = getSelectedPrescriptionId();
        if (prescriptionId == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn toa thuốc cần bán.", "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int option = JOptionPane.showConfirmDialog(
                this,
                "Xác nhận bán toa thuốc đã chọn?",
                "Xác nhận bán toa",
                JOptionPane.YES_NO_OPTION);
        if (option != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            prescriptionBUS.dispensePrescription(prescriptionId);
            refreshDataPreservingSelection(prescriptionId);
            JOptionPane.showMessageDialog(this, "Đã bán toa thuốc và cập nhật tồn kho.", "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshData() {
        txtSearch.setText("");
        cboStatus.setSelectedIndex(0);
        loadPrescriptionTable(prescriptionBUS.getAllPrescriptions());
    }

    private void refreshDataPreservingSelection(int prescriptionId) {
        searchPrescriptions();
        selectPrescriptionRowById(prescriptionId);
    }

    private void selectPrescriptionRowById(int prescriptionId) {
        for (int row = 0; row < prescriptionTableModel.getRowCount(); row++) {
            if ((int) prescriptionTableModel.getValueAt(row, 0) == prescriptionId) {
                prescriptionTable.setRowSelectionInterval(row, row);
                return;
            }
        }
    }

    private Integer getSelectedPrescriptionId() {
        int selectedRow = prescriptionTable.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }
        return (int) prescriptionTableModel.getValueAt(selectedRow, 0);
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
