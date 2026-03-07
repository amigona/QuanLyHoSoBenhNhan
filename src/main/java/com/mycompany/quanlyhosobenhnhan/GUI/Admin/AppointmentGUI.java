/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author HOANG DUY
 */
import com.mycompany.ui.quanlyhosobenhnhan.BUS.AppointmentBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class AppointmentGUI extends JFrame {

    private JTextField txtId, txtPatientId, txtDoctorId, txtRequestedTime, txtConfirmedTime, txtNote;
    private JComboBox<AppointmentStatus> cbStatus;
    private JTable table;
    private DefaultTableModel tableModel;

    private final AppointmentBUS appointmentBUS = new AppointmentBUS();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public AppointmentGUI() {
        initUI();
        loadTable();
    }

    private void initUI() {

        setTitle("Quản lý lịch hẹn");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new MigLayout("fill", "[grow]", "[][grow][grow]"));

        // ================= FORM =================
        JPanel formPanel = new JPanel(new MigLayout("wrap 2", "[right][grow,fill]"));

        formPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField();
        formPanel.add(txtPatientId);

        formPanel.add(new JLabel("Doctor ID:"));
        txtDoctorId = new JTextField();
        formPanel.add(txtDoctorId);

        formPanel.add(new JLabel("Requested Time:"));
        txtRequestedTime = new JTextField();
        formPanel.add(txtRequestedTime);

        formPanel.add(new JLabel("Confirmed Time:"));
        txtConfirmedTime = new JTextField();
        formPanel.add(txtConfirmedTime);

        formPanel.add(new JLabel("Status:"));
        cbStatus = new JComboBox<>(AppointmentStatus.values());
        formPanel.add(cbStatus);

        formPanel.add(new JLabel("Note:"));
        txtNote = new JTextField();
        formPanel.add(txtNote);

        add(formPanel, "wrap, grow");

        // ================= BUTTON PANEL =================
        JPanel buttonPanel = new JPanel();

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnFind = new JButton("Find");
        JButton btnConfirm = new JButton("Confirm");
        JButton btnReject = new JButton("Reject");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnFind);
        buttonPanel.add(btnConfirm);
        buttonPanel.add(btnReject);
        buttonPanel.add(btnClear);

        add(buttonPanel, "align center, wrap");

        // ================= TABLE =================
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Patient", "Doctor", "Requested", "Confirmed", "Status", "Note"},
                0
        );

        table = new JTable(tableModel);
        add(new JScrollPane(table), "grow");

        // ================= ACTION =================
        btnAdd.addActionListener(e -> addAppointment());
        btnUpdate.addActionListener(e -> updateAppointment());
        btnDelete.addActionListener(e -> deleteAppointment());
        btnFind.addActionListener(e -> findAppointment());
        btnConfirm.addActionListener(e -> confirmAppointment());
        btnReject.addActionListener(e -> rejectAppointment());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedRow());
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        List<Appointment> list = appointmentBUS.getAllAppointments();

        for (Appointment a : list) {
            tableModel.addRow(new Object[]{
                    a.getId(),
                    a.getPatientId(),
                    a.getDoctorId(),
                    a.getRequestedTime(),
                    a.getConfirmedTime(),
                    a.getStatus(),
                    a.getNote()
            });
        }
    }

    private Appointment getFormData() {
        Appointment a = new Appointment();

        if (!txtId.getText().isEmpty()) {
            a.setId(Integer.parseInt(txtId.getText()));
        }

        a.setPatientId(Integer.parseInt(txtPatientId.getText()));
        a.setDoctorId(Integer.parseInt(txtDoctorId.getText()));
        a.setRequestedTime(LocalDateTime.parse(txtRequestedTime.getText(), formatter));

        if (!txtConfirmedTime.getText().isEmpty()) {
            a.setConfirmedTime(LocalDateTime.parse(txtConfirmedTime.getText(), formatter));
        }

        a.setStatus((AppointmentStatus) cbStatus.getSelectedItem());
        a.setNote(txtNote.getText());

        return a;
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
    }

    // ================= CRUD =================

    private void addAppointment() {
        try {
            Appointment a = getFormData();
            if (appointmentBUS.addAppointment(a)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công!");
                loadTable();
                clearForm();
            } else {
                throw new RuntimeException("Thêm thất bại!");
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void updateAppointment() {
        try {
            Appointment a = getFormData();
            if (appointmentBUS.updateAppointment(a)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadTable();
            } else {
                throw new RuntimeException("Cập nhật thất bại!");
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void deleteAppointment() {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (appointmentBUS.deleteAppointment(id)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadTable();
                clearForm();
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void findAppointment() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Appointment a = appointmentBUS.getAppointmentById(id);

            if (a != null) {
                txtPatientId.setText(String.valueOf(a.getPatientId()));
                txtDoctorId.setText(String.valueOf(a.getDoctorId()));
                txtRequestedTime.setText(a.getRequestedTime().format(formatter));
                txtConfirmedTime.setText(a.getConfirmedTime() != null ?
                        a.getConfirmedTime().format(formatter) : "");
                cbStatus.setSelectedItem(a.getStatus());
                txtNote.setText(a.getNote());
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy!");
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void confirmAppointment() {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (appointmentBUS.confirmAppointment(id)) {
                JOptionPane.showMessageDialog(this, "Đã xác nhận!");
                loadTable();
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void rejectAppointment() {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (appointmentBUS.rejectAppointment(id)) {
                JOptionPane.showMessageDialog(this, "Đã từ chối!");
                loadTable();
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtPatientId.setText("");
        txtDoctorId.setText("");
        txtRequestedTime.setText("");
        txtConfirmedTime.setText("");
        txtNote.setText("");
        cbStatus.setSelectedIndex(0);
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtPatientId.setText(tableModel.getValueAt(row, 1).toString());
            txtDoctorId.setText(tableModel.getValueAt(row, 2).toString());
            txtRequestedTime.setText(tableModel.getValueAt(row, 3).toString());
            txtConfirmedTime.setText(
                    tableModel.getValueAt(row, 4) != null ?
                            tableModel.getValueAt(row, 4).toString() : "");
            cbStatus.setSelectedItem(
                    AppointmentStatus.valueOf(tableModel.getValueAt(row, 5).toString()));
            txtNote.setText(tableModel.getValueAt(row, 6).toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppointmentGUI().setVisible(true));
    }
}
