// package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

// import com.mycompany.quanlyhosobenhnhan.BUS.organization.DepartmentBUS;
// import com.mycompany.quanlyhosobenhnhan.Entity.organization.Department;
// import com.mycompany.quanlyhosobenhnhan.enums.DepartmentStatus;

// import net.miginfocom.swing.MigLayout;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.util.List;

// import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

// public class DepartmentGUI extends JFrame {

//     private JTextField txtId, txtCode, txtName, txtDescription;

//     private JComboBox<String> cbStatus;

//     private JTable table;
//     private DefaultTableModel tableModel;

//     private final DepartmentBUS departmentBUS = new DepartmentBUS();

//     public DepartmentGUI() {
//         initUI();
//         loadTable();
//     }

//     private void initUI() {

//         setTitle("Department Management");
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

//         formPanel.add(new JLabel("Code:"));
//         txtCode = new JTextField();
//         formPanel.add(txtCode);

//         formPanel.add(new JLabel("Name:"));
//         txtName = new JTextField();
//         formPanel.add(txtName);

//         formPanel.add(new JLabel("Description:"));
//         txtDescription = new JTextField();
//         formPanel.add(txtDescription);

//         formPanel.add(new JLabel("Status:"));
//         cbStatus = new JComboBox<>(new String[]{"ACTIVE", "INACTIVE"});
//         formPanel.add(cbStatus);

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
//                 new String[]{"ID", "Code", "Name", "Description", "Status"},
//                 0
//         );

//         table = new JTable(tableModel);

//         JScrollPane scroll = new JScrollPane(table);

//         add(scroll, "cell 0 2, grow");

//         // ===== ACTION =====
//         btnAdd.addActionListener(e -> addDepartment());
//         btnUpdate.addActionListener(e -> updateDepartment());
//         btnDelete.addActionListener(e -> deleteDepartment());
//         btnFindId.addActionListener(e -> findDepartment());
//         btnClear.addActionListener(e -> clearForm());

//         table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
//     }

//     // ===== LOAD TABLE =====
//     private void loadTable() {

//         tableModel.setRowCount(0);

//         List<Department> list = departmentBUS.getAllDepartments();

//         for (Department d : list) {

//             tableModel.addRow(new Object[]{
//                     d.getId(),
//                     d.getCode(),
//                     d.getName(),
//                     d.getDescription(),
//                     d.getStatus()
//             });
//         }
//     }

//     // ===== GET FORM DATA =====
//     private Department getFormData() {

//         try {

//             Department d = new Department();

//             if (!txtId.getText().trim().isEmpty()) {
//                 d.setId(Integer.parseInt(txtId.getText()));
//             }

//             d.setCode(txtCode.getText().trim());
//             d.setName(txtName.getText().trim());
//             d.setDescription(txtDescription.getText().trim());

//             String status = cbStatus.getSelectedItem().toString();

//             if (status.equals("ACTIVE")) {
//                 d.setStatus(DepartmentStatus.ACTIVE);
//             } else {
//                 d.setStatus(DepartmentStatus.INACTIVE);
//             }

//             return d;

//         } catch (Exception e) {

//             JOptionPane.showMessageDialog(this, "Invalid input data");

//             return null;
//         }
//     }

//     // ===== ADD =====
//     private void addDepartment() {

//         Department d = getFormData();

//         if (d != null && departmentBUS.addDepartment(d)) {

//             JOptionPane.showMessageDialog(this, "Added successfully");

//             loadTable();

//             clearForm();
//         }
//     }

//     // ===== UPDATE =====
//     private void updateDepartment() {

//         Department d = getFormData();

//         if (d != null && departmentBUS.updateDepartment(d)) {

//             JOptionPane.showMessageDialog(this, "Updated successfully");

//             loadTable();
//         }
//     }

//     // ===== DELETE =====
//     private void deleteDepartment() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please select a department");

//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         if (departmentBUS.deleteDepartment(id)) {

//             JOptionPane.showMessageDialog(this, "Deleted successfully");

//             loadTable();

//             clearForm();
//         }
//     }

//     // ===== FIND =====
//     private void findDepartment() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please enter ID");

//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         Department d = departmentBUS.getDepartmentById(id);

//         if (d != null) {

//             txtCode.setText(d.getCode());
//             txtName.setText(d.getName());
//             txtDescription.setText(d.getDescription());
//             cbStatus.setSelectedItem(d.getStatus().toString());

//         } else {

//             JOptionPane.showMessageDialog(this, "Department not found");

//         }
//     }

//     // ===== CLEAR =====
//     private void clearForm() {

//         txtId.setText("");
//         txtCode.setText("");
//         txtName.setText("");
//         txtDescription.setText("");
//         cbStatus.setSelectedIndex(0);
//     }

//     // ===== LOAD ROW =====
//     private void loadSelectedRow() {

//         int row = table.getSelectedRow();

//         if (row >= 0) {

//             txtId.setText(tableModel.getValueAt(row, 0).toString());
//             txtCode.setText(tableModel.getValueAt(row, 1).toString());
//             txtName.setText(tableModel.getValueAt(row, 2).toString());
//             txtDescription.setText(tableModel.getValueAt(row, 3).toString());
//             cbStatus.setSelectedItem(tableModel.getValueAt(row, 4).toString());
//         }
//     }

//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() ->
//                 new DepartmentGUI().setVisible(true)
//         );
//     }
// }