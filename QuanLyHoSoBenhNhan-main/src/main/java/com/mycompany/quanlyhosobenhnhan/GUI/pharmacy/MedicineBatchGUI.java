package com.mycompany.quanlyhosobenhnhan.GUI.pharmacy;

import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.MedicineBatchBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class MedicineBatchGUI extends JFrame {

    private JTextField txtMedicineId;
    private JTextField txtBatchNumber;
    private JComboBox<String> cbStatus;
    private JButton btnSearch;

    private JTable tableBatch;
    private DefaultTableModel tableModel;

    private final MedicineBatchBUS batchBUS = new MedicineBatchBUS();

    public MedicineBatchGUI() {

        setTitle("Medicine Batch Management");
        setSize(900,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initUI();
        loadAllBatch();
    }

    private void initUI() {

        setLayout(new MigLayout("fill","[grow]","[][grow]"));

        // =========================
        // SEARCH PANEL
        // =========================
        JPanel searchPanel = new JPanel(new MigLayout());

            txtMedicineId = new JTextField(8);
            txtBatchNumber = new JTextField(8);

            cbStatus = new JComboBox<>(new String[]{
                    "All",
                    "Available",
                    "Expired"
            });

            btnSearch = new JButton("Search");

            searchPanel.add(new JLabel("Medicine ID:"));
            searchPanel.add(txtMedicineId,"wrap");

            searchPanel.add(new JLabel("Batch:"));
            searchPanel.add(txtBatchNumber,"wrap");

            searchPanel.add(new JLabel("Status:"));
            searchPanel.add(cbStatus,"wrap");

            searchPanel.add(btnSearch);

            add(searchPanel,"growx");

        // =========================
        // TABLE
        // =========================
        tableModel = new DefaultTableModel(
                new String[]{
                        "Batch ID",
                        "Batch Number",
                        "Expiry Date",
                        "Quantity",
                        "Reserved",
                        "Available"
                },0
        );

        tableBatch = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableBatch);

        add(scrollPane,"grow");

        // =========================
        // EVENT
        // =========================
        btnSearch.addActionListener(e -> searchBatch());
    }

    // =========================
    // LOAD BATCH
    // =========================
    private void loadBatch() {

        try {

            int medicineId = Integer.parseInt(txtMedicineId.getText());

            List<MedicineBatch> list =
                    batchBUS.getBatchesByMedicine(medicineId);

            tableModel.setRowCount(0);

            for (MedicineBatch b : list) {

                int available = batchBUS.getAvailableQuantity(b);

                tableModel.addRow(new Object[]{
                        b.getId(),
                        b.getBatchNumber(),
                        b.getExpiryDate(),
                        b.getQuantity(),
                        b.getReservedQuantity(),
                        available
                });
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Medicine ID không hợp lệ");

        }
    }

    private void searchBatch() {

    Integer medicineId = null;

    if (!txtMedicineId.getText().isEmpty()) {
        medicineId = Integer.parseInt(txtMedicineId.getText());
        }

        String batchNumber = txtBatchNumber.getText();

        String status = cbStatus.getSelectedItem().toString();

        List<MedicineBatch> list =
                batchBUS.searchBatch(medicineId,batchNumber,status);

        loadTable(list);
    }

    private void loadTable(List<MedicineBatch> list){

        tableModel.setRowCount(0);

        for (MedicineBatch b : list) {

            int available = batchBUS.getAvailableQuantity(b);

            tableModel.addRow(new Object[]{
                    b.getId(),
                    b.getBatchNumber(),
                    b.getExpiryDate(),
                    b.getQuantity(),
                    b.getReservedQuantity(),
                    available
            });
        }
    }

    private void loadAllBatch() {

        List<MedicineBatch> list = batchBUS.getAllBatches();

        tableModel.setRowCount(0);

        for (MedicineBatch b : list) {

            int available = batchBUS.getAvailableQuantity(b);

            tableModel.addRow(new Object[]{
                    b.getId(),
                    b.getBatchNumber(),
                    b.getExpiryDate(),
                    b.getQuantity(),
                    b.getReservedQuantity(),
                    available
            });
        }
    }

    // =========================
    // MAIN
    // =========================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new MedicineBatchGUI().setVisible(true)
        );
    }
}