// package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

// import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorBUS;
// import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
// import com.mycompany.quanlyhosobenhnhan.enums.DoctorStatus;

// import net.miginfocom.swing.MigLayout;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.net.URL;
// import java.util.List;

// import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

// public class DoctorGUI extends JFrame {

//     private JTextField txtId, txtUserId, txtSpecId, txtLicense;
//     private JComboBox<DoctorStatus> cbStatus;

//     private JTable table;
//     private DefaultTableModel tableModel;

//     private final DoctorBUS doctorBUS = new DoctorBUS();

//     public DoctorGUI() {
//         initUI();
//         loadTable();
//     }

//     private void initUI() {

//         setTitle("Doctor Management");
//         setSize(900, 550);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(EXIT_ON_CLOSE);

//         setLayout(new MigLayout(
//                 "fill",
//                 "[grow 70][grow 30]",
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

//         formPanel.add(new JLabel("User ID:"));
//         txtUserId = new JTextField();
//         formPanel.add(txtUserId);

//         formPanel.add(new JLabel("Specialization ID:"));
//         txtSpecId = new JTextField();
//         formPanel.add(txtSpecId);

//         formPanel.add(new JLabel("License Number:"));
//         txtLicense = new JTextField();
//         formPanel.add(txtLicense);

//         formPanel.add(new JLabel("Status:"));
//         cbStatus = new JComboBox<>(DoctorStatus.values());
//         formPanel.add(cbStatus);

//         add(formPanel, "cell 0 0, grow");

//         // ===== IMAGE =====
//         JPanel imagePanel = new JPanel(new MigLayout("center"));
//         JLabel lblImage = new JLabel();

//         URL url = getClass().getResource("/images/anh.jpg");

//         if (url != null) {

//             ImageIcon icon = new ImageIcon(url);

//             Image img = icon.getImage()
//                     .getScaledInstance(200, 200, Image.SCALE_SMOOTH);

//             lblImage.setIcon(new ImageIcon(img));
//         }

//         imagePanel.add(lblImage);

//         add(imagePanel, "cell 1 0 1 2, grow");

//         // ===== BUTTON =====
//         JPanel buttonPanel = new JPanel(
//                 new MigLayout("insets 0, gap 10", "[]10[]10[]10[]"));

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

//         add(buttonPanel, "cell 0 1, gapleft 160");

//         // ===== TABLE =====
//         tableModel = new DefaultTableModel(
//                 new String[]{"ID", "User ID", "Specialization ID", "License", "Status"},
//                 0
//         );

//         table = new JTable(tableModel);

//         JScrollPane scroll = new JScrollPane(table);

//         add(scroll, "cell 0 2 2 1, grow");

//         // ===== ACTION =====
//         btnAdd.addActionListener(e -> addDoctor());
//         btnUpdate.addActionListener(e -> updateDoctor());
//         btnDelete.addActionListener(e -> deleteDoctor());
//         btnFindId.addActionListener(e -> findDoctor());
//         btnClear.addActionListener(e -> clearForm());

//         table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
//     }

//     // ===== LOAD TABLE =====
//     private void loadTable() {

//         tableModel.setRowCount(0);

//         List<Doctor> list = doctorBUS.getAllDoctors();

//         for (Doctor d : list) {

//             tableModel.addRow(new Object[]{
//                     d.getId(),
//                     d.getUserId(),
//                     d.getSpecializationId(),
//                     d.getLicenseNumber(),
//                     d.getStatus() != null ? d.getStatus().name() : ""
//             });

//         }
//     }

//     // ===== GET FORM DATA =====
//     private Doctor getFormData() {

//         try {

//             Doctor d = new Doctor();

//             if (!txtId.getText().trim().isEmpty()) {
//                 d.setId(Integer.parseInt(txtId.getText()));
//             }

//             d.setUserId(Integer.parseInt(txtUserId.getText().trim()));

//             d.setSpecializationId(
//                     Integer.parseInt(txtSpecId.getText().trim())
//             );

//             d.setLicenseNumber(txtLicense.getText().trim());

//             d.setStatus((DoctorStatus) cbStatus.getSelectedItem());

//             return d;

//         } catch (Exception e) {

//             JOptionPane.showMessageDialog(this, "Invalid input data");

//             return null;
//         }
//     }

//     // ===== ADD =====
//     private void addDoctor() {

//         try {

//             Doctor d = getFormData();

//             if (d != null && doctorBUS.addDoctor(d)) {

//                 JOptionPane.showMessageDialog(this, "Added successfully");

//                 loadTable();

//                 clearForm();
//             }

//         } catch (Exception ex) {

//             JOptionPane.showMessageDialog(this, ex.getMessage());
//         }
//     }

//     // ===== UPDATE =====
//     private void updateDoctor() {

//         try {

//             Doctor d = getFormData();

//             if (d != null && doctorBUS.updateDoctor(d)) {

//                 JOptionPane.showMessageDialog(this, "Updated successfully");

//                 loadTable();
//             }

//         } catch (Exception ex) {

//             JOptionPane.showMessageDialog(this, ex.getMessage());
//         }
//     }

//     // ===== DELETE =====
//     private void deleteDoctor() {

//         try {

//             if (txtId.getText().trim().isEmpty()) {

//                 JOptionPane.showMessageDialog(this, "Please select a doctor");

//                 return;
//             }

//             int id = Integer.parseInt(txtId.getText());

//             if (doctorBUS.deleteDoctor(id)) {

//                 JOptionPane.showMessageDialog(this, "Deleted successfully");

//                 loadTable();

//                 clearForm();
//             }

//         } catch (Exception ex) {

//             JOptionPane.showMessageDialog(this, ex.getMessage());
//         }
//     }

//     // ===== FIND =====
//     private void findDoctor() {

//         try {

//             if (txtId.getText().trim().isEmpty()) {

//                 JOptionPane.showMessageDialog(this, "Please enter ID");

//                 return;
//             }

//             int id = Integer.parseInt(txtId.getText());

//             Doctor d = doctorBUS.getDoctorById(id);

//             if (d != null) {

//                 txtUserId.setText(String.valueOf(d.getUserId()));

//                 txtSpecId.setText(
//                         String.valueOf(d.getSpecializationId())
//                 );

//                 txtLicense.setText(d.getLicenseNumber());

//                 cbStatus.setSelectedItem(d.getStatus());

//             } else {

//                 JOptionPane.showMessageDialog(this, "Doctor not found");

//             }

//         } catch (Exception ex) {

//             JOptionPane.showMessageDialog(this, ex.getMessage());
//         }
//     }

//     // ===== CLEAR =====
//     private void clearForm() {

//         txtId.setText("");
//         txtUserId.setText("");
//         txtSpecId.setText("");
//         txtLicense.setText("");

//         cbStatus.setSelectedIndex(0);
//     }

//     // ===== LOAD ROW =====
//     private void loadSelectedRow() {

//         int row = table.getSelectedRow();

//         if (row >= 0) {

//             txtId.setText(tableModel.getValueAt(row, 0).toString());
//             txtUserId.setText(tableModel.getValueAt(row, 1).toString());
//             txtSpecId.setText(tableModel.getValueAt(row, 2).toString());
//             txtLicense.setText(tableModel.getValueAt(row, 3).toString());

//             cbStatus.setSelectedItem(
//                     DoctorStatus.valueOf(
//                             tableModel.getValueAt(row, 4).toString()
//                     )
//             );
//         }
//     }

//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() ->
//                 new DoctorGUI().setVisible(true)
//         );
//     }
// }