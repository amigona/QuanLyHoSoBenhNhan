// package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

// import com.mycompany.quanlyhosobenhnhan.BUS.billing.ServiceBUS;
// import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;

// import net.miginfocom.swing.MigLayout;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.math.BigDecimal;
// import java.util.List;

// import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

// public class ServiceGUI extends JFrame {

//     private JTextField txtId, txtName, txtPrice, txtDescription;
//     private JComboBox<String> cbStatus;

//     private JTable table;
//     private DefaultTableModel tableModel;

//     private final ServiceBUS serviceBUS = new ServiceBUS();

//     public ServiceGUI() {
//         initUI();
//         loadTable();
//     }

//     private void initUI() {

//         setTitle("Service Management");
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

//         formPanel.add(new JLabel("Service Name:"));
//         txtName = new JTextField();
//         formPanel.add(txtName);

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
//                 new String[]{"ID", "Name", "Price", "Description", "Status"},
//                 0
//         );

//         table = new JTable(tableModel);
//         JScrollPane scroll = new JScrollPane(table);

//         add(scroll, "cell 0 2, grow");

//         // ===== EVENTS =====
//         btnAdd.addActionListener(e -> addService());
//         btnUpdate.addActionListener(e -> updateService());
//         btnDelete.addActionListener(e -> deleteService());
//         btnFindId.addActionListener(e -> findService());
//         btnClear.addActionListener(e -> clearForm());

//         table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
//     }

//     // ===== LOAD TABLE =====
//     private void loadTable() {

//         tableModel.setRowCount(0);

//         List<Service> list = serviceBUS.getAllServices();

//         for (Service s : list) {

//             tableModel.addRow(new Object[]{
//                     s.getId(),
//                     s.getServiceName(),
//                     s.getPrice(),
//                     s.getDescription(),
//                     s.getStatus() == 1 ? "ACTIVE" : "DISCONTINUED"
//             });
//         }
//     }

//     // ===== GET FORM DATA =====
//     private Service getFormData() {

//         try {

//             Service s = new Service();

//             if (!txtId.getText().trim().isEmpty()) {
//                 s.setId(Integer.parseInt(txtId.getText()));
//             }

//             s.setServiceName(txtName.getText().trim());

//             BigDecimal price = new BigDecimal(txtPrice.getText().trim());
//             s.setPrice(price);

//             s.setDescription(txtDescription.getText().trim());

//             int status = cbStatus.getSelectedItem().toString().equals("ACTIVE") ? 1 : 0;
//             s.setStatus(status);

//             return s;

//         } catch (Exception e) {

//             JOptionPane.showMessageDialog(this, "Invalid input data");
//             return null;
//         }
//     }

//     // ===== ADD =====
//     private void addService() {

//         Service s = getFormData();

//         if (s != null && serviceBUS.addService(s)) {

//             JOptionPane.showMessageDialog(this, "Added successfully");

//             loadTable();
//             clearForm();
//         }
//     }

//     // ===== UPDATE =====
//     private void updateService() {

//         Service s = getFormData();

//         if (s != null && serviceBUS.updateService(s)) {

//             JOptionPane.showMessageDialog(this, "Updated successfully");

//             loadTable();
//         }
//     }

//     // ===== DELETE =====
//     private void deleteService() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please select a service");
//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         if (serviceBUS.deleteService(id)) {

//             JOptionPane.showMessageDialog(this, "Deleted successfully");

//             loadTable();
//             clearForm();
//         }
//     }

//     // ===== FIND =====
//     private void findService() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please enter ID");
//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         Service s = serviceBUS.getServiceById(id);

//         if (s != null) {

//             txtName.setText(s.getServiceName());
//             txtPrice.setText(s.getPrice().toString());
//             txtDescription.setText(s.getDescription());
//             cbStatus.setSelectedItem(s.getStatus() == 1 ? "ACTIVE" : "DISCONTINUED");

//         } else {

//             JOptionPane.showMessageDialog(this, "Service not found");
//         }
//     }

//     // ===== CLEAR =====
//     private void clearForm() {

//         txtId.setText("");
//         txtName.setText("");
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
//             txtPrice.setText(tableModel.getValueAt(row, 2).toString());
//             txtDescription.setText(tableModel.getValueAt(row, 3).toString());
//             cbStatus.setSelectedItem(tableModel.getValueAt(row, 4).toString());
//         }
//     }

//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() ->
//                 new ServiceGUI().setVisible(true)
//         );
//     }
// }