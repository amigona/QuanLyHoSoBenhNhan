// package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

// import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.SupplierBUS;
// import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;

// import net.miginfocom.swing.MigLayout;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.util.List;

// import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

// public class SupplierGUI extends JFrame {

//     private JTextField txtId, txtSupplierName, txtPhone, txtAddress;

//     private JTable table;
//     private DefaultTableModel tableModel;

//     private final SupplierBUS supplierBUS = new SupplierBUS();

//     public SupplierGUI() {
//         initUI();
//         loadTable();
//     }

//     private void initUI() {

//         setTitle("Supplier Management");
//         setSize(900, 550);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(EXIT_ON_CLOSE);

//         setLayout(new MigLayout(
//                 "fill",
//                 "[grow]",
//                 "[][][]"
//         ));

//         // ===== FORM =====
//         JPanel formPanel = new JPanel(
//                 new MigLayout("wrap 2", "[right][grow,fill]")
//         );

//         formPanel.add(new JLabel("ID:"));
//         txtId = new JTextField();
//         txtId.setEditable(true);
//         formPanel.add(txtId);

//         formPanel.add(new JLabel("Supplier Name:"));
//         txtSupplierName = new JTextField();
//         formPanel.add(txtSupplierName);

//         formPanel.add(new JLabel("Phone:"));
//         txtPhone = new JTextField();
//         formPanel.add(txtPhone);

//         formPanel.add(new JLabel("Address:"));
//         txtAddress = new JTextField();
//         formPanel.add(txtAddress);

//         add(formPanel, "cell 0 0, grow");

//         // ===== BUTTON =====
//         JPanel buttonPanel = new JPanel(
//                 new MigLayout("insets 0, gap 10", "[]10[]10[]10[]10[]"));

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
//                 new String[]{"ID", "Supplier Name", "Phone", "Address"},
//                 0
//         );

//         table = new JTable(tableModel);

//         JScrollPane scroll = new JScrollPane(table);

//         add(scroll, "cell 0 2, grow");

//         // ===== ACTION =====
//         btnAdd.addActionListener(e -> addSupplier());
//         btnUpdate.addActionListener(e -> updateSupplier());
//         btnDelete.addActionListener(e -> deleteSupplier());
//         btnFindId.addActionListener(e -> findSupplier());
//         btnClear.addActionListener(e -> clearForm());

//         table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
//     }

//     // ===== LOAD TABLE =====
//     private void loadTable() {

//         tableModel.setRowCount(0);

//         List<Supplier> list = supplierBUS.getAllSuppliers();

//         for (Supplier s : list) {

//             tableModel.addRow(new Object[]{
//                     s.getId(),
//                     s.getSupplierName(),
//                     s.getPhone(),
//                     s.getAddress()
//             });
//         }
//     }

//     // ===== GET FORM DATA =====
//     private Supplier getFormData() {

//         try {

//             Supplier s = new Supplier();

//             if (!txtId.getText().trim().isEmpty()) {
//                 s.setId(Integer.parseInt(txtId.getText()));
//             }

//             s.setSupplierName(txtSupplierName.getText().trim());
//             s.setPhone(txtPhone.getText().trim());
//             s.setAddress(txtAddress.getText().trim());

//             return s;

//         } catch (Exception e) {

//             JOptionPane.showMessageDialog(this, "Invalid input data");

//             return null;
//         }
//     }

//     // ===== ADD =====
//     private void addSupplier() {

//         Supplier s = getFormData();

//         if (s != null && supplierBUS.addSupplier(s)) {

//             JOptionPane.showMessageDialog(this, "Added successfully");

//             loadTable();

//             clearForm();
//         }
//     }

//     // ===== UPDATE =====
//     private void updateSupplier() {

//         Supplier s = getFormData();

//         if (s != null && supplierBUS.updateSupplier(s)) {

//             JOptionPane.showMessageDialog(this, "Updated successfully");

//             loadTable();
//         }
//     }

//     // ===== DELETE =====
//     private void deleteSupplier() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please select a supplier");

//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         if (supplierBUS.deleteSupplier(id)) {

//             JOptionPane.showMessageDialog(this, "Deleted successfully");

//             loadTable();

//             clearForm();
//         }
//     }

//     // ===== FIND =====
//     private void findSupplier() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please enter ID");

//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());
 
//         Supplier s = supplierBUS.getSupplierById(id);

//         if (s != null) {

//             txtSupplierName.setText(s.getSupplierName());
//             txtPhone.setText(s.getPhone());
//             txtAddress.setText(s.getAddress());

//         } else {

//             JOptionPane.showMessageDialog(this, "Supplier not found");

//         }
//     }

//     // ===== CLEAR =====
//     private void clearForm() {

//         txtId.setText("");
//         txtSupplierName.setText("");
//         txtPhone.setText("");
//         txtAddress.setText("");
//     }

//     // ===== LOAD ROW =====
//     private void loadSelectedRow() {

//         int row = table.getSelectedRow();

//         if (row >= 0) {

//             txtId.setText(tableModel.getValueAt(row, 0).toString());
//             txtSupplierName.setText(tableModel.getValueAt(row, 1).toString());
//             txtPhone.setText(tableModel.getValueAt(row, 2).toString());
//             txtAddress.setText(tableModel.getValueAt(row, 3).toString());
//         }
//     }

//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() ->
//                 new SupplierGUI().setVisible(true)
//         );
//     }
// }