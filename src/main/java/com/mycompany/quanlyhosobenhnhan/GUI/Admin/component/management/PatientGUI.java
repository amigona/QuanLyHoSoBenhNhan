// package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.management;

// import com.mycompany.quanlyhosobenhnhan.BUS.patient.PatientBUS;
// import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
// import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;

// import net.miginfocom.swing.MigLayout;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.net.URL;
// import java.time.LocalDate;
// import java.time.format.DateTimeFormatter;
// import java.util.List;

// import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

// public class PatientGUI extends JFrame {

//     private JTextField txtId, txtName, txtDob, txtEmail, txtAddress;
//     private JComboBox<String> cbGender, cbStatus;
//     private JTable table;
//     private DefaultTableModel tableModel;

//     private final PatientBUS patientBUS = new PatientBUS();

//     private final DateTimeFormatter formatter =
//             DateTimeFormatter.ofPattern("dd-MM-yyyy");

//     public PatientGUI() {
//         initUI();
//         loadTable();
//     }

//     private void initUI() {

//         setTitle("Patient Management");
//         setSize(1000, 600);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(EXIT_ON_CLOSE);

//         setLayout(new MigLayout(
//                 "fill",
//                 "[grow 70][grow 30]",
//                 "[][grow][]"
//         ));

//         // ===== FORM =====
//         JPanel formPanel = new JPanel(
//                 new MigLayout("wrap 2", "[right][grow,fill]")
//         );

//         formPanel.add(new JLabel("ID:"));
//         txtId = new JTextField();
//         formPanel.add(txtId);

//         formPanel.add(new JLabel("Full Name:"));
//         txtName = new JTextField();
//         formPanel.add(txtName);

//         formPanel.add(new JLabel("Date of Birth:"));
//         txtDob = new JTextField();
//         formPanel.add(txtDob);

//         formPanel.add(new JLabel("Gender:"));
//         cbGender = new JComboBox<>(new String[]{"Male", "Female"});
//         formPanel.add(cbGender);

//         formPanel.add(new JLabel("Email:"));
//         txtEmail = new JTextField();
//         formPanel.add(txtEmail);

//         formPanel.add(new JLabel("Address:"));
//         txtAddress = new JTextField();
//         formPanel.add(txtAddress);

//         formPanel.add(new JLabel("Status:"));
//         cbStatus = new JComboBox<>(new String[]{"ACTIVE", "INACTIVE"});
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
//                 new MigLayout("insets 0, gap 10")
//         );

//         JButton btnAdd = new JButton("Add");
//         JButton btnUpdate = new JButton("Update");
//         JButton btnDelete = new JButton("Delete");
//         JButton btnFindId = new JButton("Find ID");
//         JButton btnFindName = new JButton("Find Name");
//         JButton btnClear = new JButton("Clear");

//         buttonPanel.add(btnAdd);
//         buttonPanel.add(btnUpdate);
//         buttonPanel.add(btnDelete);
//         buttonPanel.add(btnFindId);
//         buttonPanel.add(btnFindName);
//         buttonPanel.add(btnClear);

//         add(buttonPanel, "cell 0 1, gapleft 160");

//         // ===== TABLE =====
//         tableModel = new DefaultTableModel(
//                 new String[]{"ID", "Name", "DOB", "Gender", "Email", "Address", "Status"},
//                 0
//         );

//         table = new JTable(tableModel);

//         add(new JScrollPane(table), "cell 0 2 2 1, grow");

//         // ===== ACTION =====
//         btnAdd.addActionListener(e -> addPatient());
//         btnUpdate.addActionListener(e -> updatePatient());
//         btnDelete.addActionListener(e -> deletePatient());
//         btnFindId.addActionListener(e -> findPatient());
//         btnFindName.addActionListener(e -> findPatientByName());
//         btnClear.addActionListener(e -> clearForm());

//         table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
//     }

//     // ===== LOAD TABLE =====
//     private void loadTable() {

//         tableModel.setRowCount(0);

//         List<Patient> list = patientBUS.getAllPatients();

//         for (Patient p : list) {

//             tableModel.addRow(new Object[]{
//                     p.getId(),
//                     p.getFullName(),
//                     p.getDateOfBirth() != null ? p.getDateOfBirth().format(formatter) : "",
//                     p.getGender() == 1 ? "Male" : "Female",
//                     p.getEmail(),
//                     p.getAddress(),
//                     p.getStatus() != null ? p.getStatus().name() : ""
//             });
//         }
//     }

//     // ===== GET FORM DATA =====
//     private Patient getFormData() {

//         try {

//             Patient p = new Patient();

//             if (!txtId.getText().trim().isEmpty()) {
//                 p.setId(Integer.parseInt(txtId.getText()));
//             }

//             p.setFullName(txtName.getText().trim());

//             if (!txtDob.getText().trim().isEmpty()) {
//                 p.setDateOfBirth(LocalDate.parse(txtDob.getText(), formatter));
//             }

//             int gender = cbGender.getSelectedItem().equals("Male") ? 1 : 0;

//             p.setGender(gender);

//             p.setEmail(txtEmail.getText().trim());
//             p.setAddress(txtAddress.getText().trim());

//             p.setStatus(
//                     PatientStatus.valueOf(cbStatus.getSelectedItem().toString())
//             );

//             return p;

//         } catch (Exception ex) {

//             JOptionPane.showMessageDialog(this, "Invalid data!");

//             return null;
//         }
//     }

//     // ===== ADD =====
//     private void addPatient() {

//         Patient p = getFormData();

//         if (p != null && patientBUS.addPatient(p)) {

//             JOptionPane.showMessageDialog(this, "Added successfully");

//             loadTable();

//             clearForm();
//         }
//     }

//     // ===== UPDATE =====
//     private void updatePatient() {

//         Patient p = getFormData();

//         if (p != null && patientBUS.updatePatient(p)) {

//             JOptionPane.showMessageDialog(this, "Updated successfully");

//             loadTable();
//         }
//     }

//     // ===== DELETE =====
//     private void deletePatient() {

//         if (txtId.getText().trim().isEmpty()) {
//             JOptionPane.showMessageDialog(this, "Please enter ID!");
//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         if (patientBUS.deletePatient(id)) {

//             JOptionPane.showMessageDialog(this, "Deleted successfully");

//             loadTable();

//             clearForm();
//         }
//     }

//     // ===== FIND ID =====
//     private void findPatient() {

//         if (txtId.getText().trim().isEmpty()) {

//             JOptionPane.showMessageDialog(this, "Please enter ID!");

//             return;
//         }

//         int id = Integer.parseInt(txtId.getText());

//         Patient p = patientBUS.getPatientById(id);

//         if (p != null) {

//             txtName.setText(p.getFullName());

//             if (p.getDateOfBirth() != null) {
//                 txtDob.setText(p.getDateOfBirth().format(formatter));
//             }

//             txtEmail.setText(p.getEmail());
//             txtAddress.setText(p.getAddress());

//             cbGender.setSelectedItem(
//                     p.getGender() == 1 ? "Male" : "Female"
//             );

//             if (p.getStatus() != null) {
//                 cbStatus.setSelectedItem(p.getStatus().name());
//             }

//         } else {

//             JOptionPane.showMessageDialog(this, "Patient not found!");
//         }
//     }

//     // ===== FIND NAME =====
//     private void findPatientByName() {

//         String name = txtName.getText();

//         List<Patient> list = patientBUS.findPatientByName(name);

//         tableModel.setRowCount(0);

//         for (Patient p : list) {

//             tableModel.addRow(new Object[]{
//                     p.getId(),
//                     p.getFullName(),
//                     p.getDateOfBirth() != null ? p.getDateOfBirth().format(formatter) : "",
//                     p.getGender() == 1 ? "Male" : "Female",
//                     p.getEmail(),
//                     p.getAddress(),
//                     p.getStatus() != null ? p.getStatus().name() : ""
//             });
//         }
//     }

//     // ===== CLEAR =====
//     private void clearForm() {

//         txtId.setText("");
//         txtName.setText("");
//         txtDob.setText("");
//         txtEmail.setText("");
//         txtAddress.setText("");

//         cbGender.setSelectedIndex(0);
//         cbStatus.setSelectedIndex(0);
//     }

//     // ===== LOAD ROW =====
//     private void loadSelectedRow() {

//         int row = table.getSelectedRow();

//         if (row >= 0) {

//             txtId.setText(tableModel.getValueAt(row, 0).toString());
//             txtName.setText(tableModel.getValueAt(row, 1).toString());
//             txtDob.setText(tableModel.getValueAt(row, 2).toString());
//             cbGender.setSelectedItem(tableModel.getValueAt(row, 3));
//             txtEmail.setText(tableModel.getValueAt(row, 4).toString());
//             txtAddress.setText(tableModel.getValueAt(row, 5).toString());
//             cbStatus.setSelectedItem(tableModel.getValueAt(row, 6));
//         }
//     }

//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() ->
//                 new PatientGUI().setVisible(true)
//         );
//     }
// }