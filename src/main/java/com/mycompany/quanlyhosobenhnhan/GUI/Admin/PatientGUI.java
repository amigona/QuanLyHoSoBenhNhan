/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author HOANG DUY
 */
import com.mycompany.quanlyhosobenhnhan.BUS.PatientBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class PatientGUI extends JFrame {

    private JTextField txtId, txtName, txtDob, txtPhone, txtAddress;
    private JComboBox<String> cbGender, cbStatus;
    private JTable table;
    private DefaultTableModel tableModel;

    private final PatientBUS patientBUS = new PatientBUS();
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public PatientGUI() {
        initUI();
        loadTable();
    }

    private void initUI() {

        setTitle("Quản lý bệnh nhân");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 2 cột – 3 hàng
        setLayout(new MigLayout(
                "fill",
                "[grow 70][grow 30]",
                "[][grow][]"
        ));

        // ================= FORM PANEL =================
        JPanel formPanel = new JPanel(
                new MigLayout("wrap 2", "[right][grow,fill]")
        );

        formPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Date of Birth:"));
        txtDob = new JTextField();
        formPanel.add(txtDob);

        formPanel.add(new JLabel("Gender:"));
        cbGender = new JComboBox<>(new String[]{"Male", "Female"});
        formPanel.add(cbGender);

        formPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Address:"));
        txtAddress = new JTextField();
        formPanel.add(txtAddress);

        formPanel.add(new JLabel("Status:"));
        cbStatus = new JComboBox<>(new String[]{"ACTIVE", "INACTIVE"});
        formPanel.add(cbStatus);

        add(formPanel, "cell 0 0, grow");

        // ================= IMAGE PANEL =================
        JPanel imagePanel = new JPanel(new MigLayout("insets 0, center"));
        JLabel lblImage = new JLabel();
        lblImage.setHorizontalAlignment(JLabel.CENTER);

        URL url = getClass().getResource("/images/anh.jpg");
        if (url != null) {
            ImageIcon icon = new ImageIcon(url);
            Image img = icon.getImage()
                    .getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            lblImage.setIcon(new ImageIcon(img));
        }
        imagePanel.add(lblImage);
        add(imagePanel, "cell 1 0 1 2, grow");

        // ================= BUTTON PANEL =================
        JPanel buttonPanel = new JPanel(
        new MigLayout("insets 0, gap 10", "[]10[]10[]10[]10[]"));

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnFindId = new JButton("Find ID");
        JButton btnFindName = new JButton("Find Name");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnFindId);
        buttonPanel.add(btnFindName);
        buttonPanel.add(btnClear);

        add(buttonPanel, "cell 0 1, gapleft 160");
        
        // ================= TABLE PANEL =================
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "DOB", "Gender", "Phone", "Address", "Status"},
                0
        );

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, "cell 0 2 2 1, grow, push");

        // ================= ACTIONS =================
        btnAdd.addActionListener(e -> addPatient());
        btnUpdate.addActionListener(e -> updatePatient());
        btnDelete.addActionListener(e -> deletePatient());
        btnFindId.addActionListener(e -> findPatient());
        btnFindName.addActionListener(e -> findPatientByName());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }

    // ================= LOAD TABLE =================
    private void loadTable() {
        tableModel.setRowCount(0);
        List<Patient> list = patientBUS.getAllPatients();

        for (Patient p : list) {
            tableModel.addRow(new Object[]{
                    p.getId(),
                    p.getPatientName(),
                    p.getDateOfBirth().format(formatter),
                    p.getGender(),
                    p.getPhone(),
                    p.getAddress(),
                    p.getStatus().name()
            });
        }
    }

    // ================= GET FORM DATA =================
    private Patient getFormData() {
        try {
            Patient p = new Patient();

            if (!txtId.getText().isEmpty()) {
                p.setId(Integer.parseInt(txtId.getText()));
            }

            p.setPatientName(txtName.getText());
            p.setDateOfBirth(LocalDate.parse(txtDob.getText(), formatter));
            p.setGender(cbGender.getSelectedItem().toString());
            p.setPhone(txtPhone.getText());
            p.setAddress(txtAddress.getText());
            p.setStatus(PatientStatus.valueOf(cbStatus.getSelectedItem().toString()));

            return p;

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Dữ liệu nhập không hợp lệ!");
            return null;
        }
    }

    // ================= CRUD =================
    private void addPatient() {
        Patient p = getFormData();
        if (p != null && patientBUS.addPatient(p)) {
            JOptionPane.showMessageDialog(this, "Thêm thành công!");
            loadTable();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Thêm thất bại!");
        }
    }

    private void updatePatient() {
        Patient p = getFormData();
        if (p != null && patientBUS.updatePatient(p)) {
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
        }
    }

    private void deletePatient() {
        int id = Integer.parseInt(txtId.getText());
        if (patientBUS.deletePatient(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadTable();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Xóa thất bại!");
        }
    }

    private void findPatient() {
        int id = Integer.parseInt(txtId.getText());
        Patient p = patientBUS.getPatientById(id);

        if (p != null) {
            txtName.setText(p.getPatientName());
            txtDob.setText(p.getDateOfBirth().format(formatter));
            txtPhone.setText(p.getPhone());
            txtAddress.setText(p.getAddress());
            cbGender.setSelectedItem(p.getGender());
            cbStatus.setSelectedItem(p.getStatus().name());
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy!");
        }
    }
    
    private void findPatientByName() {

        String name = txtName.getText();

        List<Patient> list = patientBUS.findPatientByName(name);

        tableModel.setRowCount(0);

        for (Patient p : list) {
            tableModel.addRow(new Object[]{
                    p.getId(),
                    p.getPatientName(),
                    p.getDateOfBirth().format(formatter),
                    p.getGender(),
                    p.getPhone(),
                    p.getAddress(),
                    p.getStatus().name()
            });
        }

    }

    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtDob.setText("");
        txtPhone.setText("");
        txtAddress.setText("");
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtName.setText(tableModel.getValueAt(row, 1).toString());
            txtDob.setText(tableModel.getValueAt(row, 2).toString());
            cbGender.setSelectedItem(tableModel.getValueAt(row, 3).toString());
            txtPhone.setText(tableModel.getValueAt(row, 4).toString());
            txtAddress.setText(tableModel.getValueAt(row, 5).toString());
            cbStatus.setSelectedItem(tableModel.getValueAt(row, 6).toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PatientGUI().setVisible(true));
    }
}
