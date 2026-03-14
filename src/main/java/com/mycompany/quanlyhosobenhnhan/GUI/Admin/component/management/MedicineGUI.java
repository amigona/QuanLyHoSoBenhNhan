// package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

// import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.MedicineBUS;
// import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;

// import net.miginfocom.swing.MigLayout;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.math.BigDecimal;
// import java.util.List;

// import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

// public class MedicineGUI extends JFrame {

//     private JTextField txtId, txtName, txtUnit, txtPrice, txtDescription;
//     private JComboBox<String> cbStatus;

//     private JTable table;
//     private DefaultTableModel tableModel;

//     private final MedicineBUS medicineBUS = new MedicineBUS();

//     public MedicineGUI() {
//         initUI();
//         loadTable();
//     }

//     private void initUI() {

//         setTitle("Medicine Management");
//         setSize(900, 550);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(EXIT_ON_CLOSE);

//         setLayout(new MigLayout("fill", "[grow]", "[][][]"));

//         // ===== FORM =====
//         JPanel formPanel = new JPanel(
//                 new MigLayout("wrap 2", "[right][grow,fill]")
//         );

//         formPanel.add(new JLabel("ID:"));
//         txtId = new JTextField();
//         txtId.setEditable(true);
//         formPanel.add(txtId);

//         formPanel.add(new JLabel("Medicine Name:"));
//         txtName = new JTextField();
//         formPanel.add(txtName);

//         formPanel.add(new JLabel("Unit:"));
//         txtUnit = new JTextField();
//         formPanel.add(txtUnit);

//         formPanel.add(new JLabel("Price:"));
//         txtPrice = new JTextField();
//         formPanel.add(txtPrice);

//         formPanel.add(new JLabel("Description:"));
//         txtDescription = new JTextField();
//         formPanel.add(txtDescription);

//         formPanel.add(new JLabel("Status:"));
//         cbStatus = new JComboBox<>(new String[]{"ACTIVE", "DISCONTINUED"});
//         formPanel.add(cbStatus);

//         add(formPanel, "cell 0 0, grow");

//         // ===== BUTTON =====
//         JPanel buttonPanel = new JPanel(
//                 new MigLayout("insets 0, gap 10", "[]10[]10[]10[]10[]")
//         );

//         JButton btnAdd = new JButton("Add");
//         JButton btnUpdate = new JButton("Update");
//         JButton btnDelete = new JButton("Delete");
//         JButton btnFindId = new JButton("Find ID");
//         JButton btnClear = new JButton("Clear");

//         buttonPanel.add(btnAdd);
//         buttonPanel.add(btnUpdate);
//         buttonPanel.add(btnDelete);
//         buttonPanel.add(btnFindId);
//         buttonPanel.add(btnClear);

//         add(buttonPanel, "cell 0 1, center");

//         // ===== TABLE =====
//         tableModel = new DefaultTableModel(
//                 new String[]{"ID", "Name", "Unit", "Price", "Description", "Status"},
//                 0
//         );

//         table = new JTable(tableModel);
//         JScrollPane scroll = new JScrollPane(table);

//         add(scroll, "cell 0 2, grow");

//         // ===== EVENTS =====
//         btnAdd.addActionListener(e -> addMedicine());
//         btnUpdate.addActionListener(e -> updateMedicine());
//         btnDelete.addActionListener(e -> deleteMedicine());
//         btnFindId.addActionListener(e -> findMedicine());
//         btnClear.addActionListener(e -> clearForm());

//         table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
//     }

//     // ===== LOAD TABLE =====
//     private void loadTable() {

//         tableModel.setRowCount(0);

//         List<Medicine> list = medicineBUS.getAllMedicines();

//         for (Medicine m : list) {

//             tableModel.addRow(new Object[]{
//                     m.getId(),
//                     m.getMedicineName(),
//                     m.getUnit(),
//                     m.getCurrentPrice(),
//                     m.getDescription(),
//                     m.getStatus() == 1 ? "ACTIVE" : "DISCONTINUED"
//             });
//         }
//     }

//     // ===== GET FORM DATA =====
//     private Medicine getFormData() {

//         try {

//             Medicine m = new Medicine();

//             if (!txtId.getText().trim().isEmpty()) {
//                 m.setId(Integer.parseInt(txtId.getText()));
//             }

//             m.setMedicineName(txtName.getText().trim());
//             m.setUnit(txtUnit.getText().trim());

//             BigDecimal price = new BigDecimal(txtPrice.getText().trim());
//             m.setCurrentPrice(price);

//             m.setDescription(txtDescription.getText().trim());

//             int status = cbStatus.getSelectedItem().toString().equals("ACTIVE") ? 1 : 0;
//             m.setStatus(status);

//             return m;

//         } catch (Exception e) {

//             JOptionPane.showMessageDialog(this, "Invalid input data");

//             return null;
//         }
//     }

//     // ===== ADD =====
//     private void addMedicine() {

//         Medicine m = getFormData();

//         if (m != null && medicineBUS.addMedicine(m)) {

//             JOptionPane.showMessageDialog(this, "Added successfully");

//             loadTable();
//             clearForm();
//         }
//     }

//     // ===== UPDATE =====
//     private void updateMedicine() {

//         Medicine m = getFormData();

//         if (m != null && medicineBUS.updateMedicine(m)) {

//             JOptionPane.showMessageDialog(this, "Updated successfully");

//             loadTable();
//         }
//     }

//     // ===== DELETE =====
//     private void deleteMedicine() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please select a medicine");
//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         if (medicineBUS.deleteMedicine(id)) {

//             JOptionPane.showMessageDialog(this, "Deleted successfully");

//             loadTable();
//             clearForm();
//         }
//     }

//     // ===== FIND =====
//     private void findMedicine() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please enter ID");
//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         Medicine m = medicineBUS.getMedicineById(id);

//         if (m != null) {

//             txtName.setText(m.getMedicineName());
//             txtUnit.setText(m.getUnit());
//             txtPrice.setText(m.getCurrentPrice().toString());
//             txtDescription.setText(m.getDescription());
//             cbStatus.setSelectedItem(m.getStatus() == 1 ? "ACTIVE" : "DISCONTINUED");

//         } else {

//             JOptionPane.showMessageDialog(this, "Medicine not found");
//         }
//     }

//     // ===== CLEAR =====
//     private void clearForm() {

//         txtId.setText("");
//         txtName.setText("");
//         txtUnit.setText("");
//         txtPrice.setText("");
//         txtDescription.setText("");
//         cbStatus.setSelectedIndex(0);
//     }

//     // ===== LOAD ROW =====
//     private void loadSelectedRow() {

//         int row = table.getSelectedRow();

//         if (row >= 0) {

//             txtId.setText(tableModel.getValueAt(row, 0).toString());
//             txtName.setText(tableModel.getValueAt(row, 1).toString());
//             txtUnit.setText(tableModel.getValueAt(row, 2).toString());
//             txtPrice.setText(tableModel.getValueAt(row, 3).toString());
//             txtDescription.setText(tableModel.getValueAt(row, 4).toString());
//             cbStatus.setSelectedItem(tableModel.getValueAt(row, 5).toString());
//         }
//     }

//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() ->
//                 new MedicineGUI().setVisible(true)
//         );
//     }
// }