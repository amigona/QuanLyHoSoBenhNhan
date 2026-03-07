/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author HOANG DUY
 */
import com.mycompany.quanlyhosobenhnhan.BUS.DoctorBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.user.Doctor;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class DoctorGUI extends JFrame{
    private JTextField txtId, txtName, txtSId, txtPhone, txtEmail, txtUId;
    private JTable table;
    private DefaultTableModel tableModel;

    private final DoctorBUS doctorBUS = new DoctorBUS();
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public DoctorGUI() {
        initUI();
        loadTable();
    }
    private void initUI() {

        setTitle("Quản lý bác sĩ");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new MigLayout(
                "fill",
                "[grow 70][grow 30]",
                "[][][]"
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

        formPanel.add(new JLabel("Specialization ID:"));
        txtSId = new JTextField();
        formPanel.add(txtSId);

        formPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);
        
        formPanel.add(new JLabel("User ID:"));
        txtUId = new JTextField();
        formPanel.add(txtUId);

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

        add(buttonPanel, "cell 0 1, gapleft 166");
        
        // ================= TABLE PANEL =================
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Specialization ID", "Phone", "Email", "User Id"},
                0
        );

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, "cell 0 2 2 1, grow, push");

        // ================= ACTIONS =================
        btnAdd.addActionListener(e -> addDoctor());
        btnUpdate.addActionListener(e -> updateDoctor());
        btnDelete.addActionListener(e -> deleteDoctor());
        btnFindId.addActionListener(e -> findDoctor());
        btnFindName.addActionListener(e -> findDoctorByName());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }
        // ================= LOAD TABLE =================
    private void loadTable() {
        tableModel.setRowCount(0);
        List<Doctor> list = doctorBUS.getAllDoctors();

        for (Doctor d : list) {
            tableModel.addRow(new Object[]{
                    d.getId(),
                    d.getDoctorName(),
                    d.getSpecializationId(),
                    d.getPhone(),
                    d.getEmail(),
                    d.getUserId(),
            });
        }
    }
    
    // ================= GET FORM DATA =================
    private Doctor getFormData() {
        try {
            Doctor d = new Doctor();

            if (!txtId.getText().isEmpty()) {
                d.setId(Integer.parseInt(txtId.getText()));
            }

            d.setDoctorName(txtName.getText());
            d.setSpecializationId(Integer.parseInt(txtSId.getText()));
            d.setPhone(txtPhone.getText());
            d.setEmail(txtEmail.getText());
            d.setUserId(Integer.parseInt(txtUId.getText()));

            return d;

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Dữ liệu nhập không hợp lệ!");
            return null;
        }
    }
    
    private void showError(Exception ex) {
    JOptionPane.showMessageDialog(this,
            ex.getMessage(),
            "Lỗi",
            JOptionPane.ERROR_MESSAGE);
    }
    
    // ================= CRUD =================
    private void addDoctor() {
        try {
            Doctor d = getFormData();
            if (d != null && doctorBUS.addDoctor(d)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công!");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    
    private void updateDoctor() {
        try {
            if (txtId.getText().isEmpty()) {
                throw new IllegalArgumentException("Vui lòng chọn bác sĩ để cập nhật");
            }

            Doctor d = getFormData();

            if (d != null && doctorBUS.updateDoctor(d)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadTable();
            } else {
                throw new RuntimeException("Cập nhật thất bại!");
            }

        } catch (Exception ex) {
            showError(ex);
        }
    }
    
    private void deleteDoctor() {
        try {
            if (txtId.getText().isEmpty()) {
                throw new IllegalArgumentException("Vui lòng chọn bác sĩ để xóa");
            }

            int id = Integer.parseInt(txtId.getText());

            if (doctorBUS.deleteDoctor(id)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }
    
    private void findDoctor() {
        int id = Integer.parseInt(txtId.getText());
        Doctor d = doctorBUS.getDoctorById(id);

        if (d != null) {
            txtName.setText(d.getDoctorName());
            txtSId.setText(String.valueOf(d.getSpecializationId()));
            txtPhone.setText(d.getPhone());
            txtEmail.setText(d.getEmail());
            txtUId.setText(String.valueOf(d.getUserId()));
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy!");
        }
    }
    
    private void findDoctorByName() {

        String name = txtName.getText();

        List<Doctor> list = doctorBUS.findDoctorByName(name);

        tableModel.setRowCount(0);

        for (Doctor d : list) {
            tableModel.addRow(new Object[]{
                    d.getId(),
                    d.getDoctorName(),
                    d.getSpecializationId(),
                    d.getPhone(),
                    d.getEmail(),
                    d.getUserId(),
            });
        }

    }
    
    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtSId.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtUId.setText("");
    }
    
    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtName.setText(tableModel.getValueAt(row, 1).toString());
            txtSId.setText(tableModel.getValueAt(row, 2).toString());
            txtPhone.setText(tableModel.getValueAt(row, 3).toString());
            txtEmail.setText(tableModel.getValueAt(row, 4).toString());
            txtUId.setText(tableModel.getValueAt(row, 5).toString());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DoctorGUI().setVisible(true));
    }
}
