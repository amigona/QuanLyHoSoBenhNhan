package com.mycompany.quanlyhosobenhnhan.GUI.operation;

import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS.AppointmentDisplayData;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import net.miginfocom.swing.MigLayout;

public class AppointmentGUI extends JFrame {

    private JComboBox<Patient> cboPatient;
    private JComboBox<Patient> cboSearchPatient;
    private JComboBox<Doctor> cboSearchDoctor;
    private JComboBox<Doctor> cboDoctor;
    private JDateChooser dateChooser;
    private JTextArea txtReason;
    private JTable activeTable;
    private DefaultTableModel activeTableModel;
    private JTable historyTable;
    private DefaultTableModel historyTableModel;

    // BUS instance
    private final AppointmentBUS appointmentBUS = new AppointmentBUS();

    public AppointmentGUI() {
        initComponents();
        loadDataToComboBoxes();
        loadDataToTable();
    }

    private void initComponents() {
        setTitle("Quản Lý Lịch Hẹn");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. Cấu trúc Layout chính bằng MigLayout
        setLayout(new MigLayout("fill, insets 10", "[420!, fill][grow, fill]", "[][grow, fill]"));

        // --- TIÊU ĐỀ ---
        JLabel lblTitle = new JLabel("QUẢN LÝ LỊCH HẸN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(lblTitle, "span, center, wrap 10");

        // --- KHU VỰC TRÁI (WEST) ---
        JPanel pnlWest = new JPanel(new MigLayout("fill, insets 0", "[fill]", "[grow, center][grow, center]"));

        // === KHU VỰC 1: ĐẶT LỊCH HẸN ===
        JPanel pnlSchedule = new JPanel(new MigLayout("wrap 2, fillx, insets 10", "[right][grow, fill]", "[]10[]10[]10[grow, fill]10[]"));
        pnlSchedule.setBorder(BorderFactory.createTitledBorder("Đặt Lịch Hẹn"));
        
        pnlSchedule.add(new JLabel("Tên Bệnh nhân:"));
        JPanel pnlPatientInput = new JPanel(new BorderLayout(5, 0));

        cboPatient = new JComboBox<>();
        cboPatient.setEditable(true);
        cboPatient.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Patient) setText(((Patient) value).getFullName());
                return this;
            }
        });
        JTextField patientEditor = (JTextField) cboPatient.getEditor().getEditorComponent();
        addLiveSearch(cboPatient, patientEditor);
        addFullListOnArrowClick(cboPatient);
        pnlPatientInput.add(cboPatient, BorderLayout.CENTER);
        pnlSchedule.add(pnlPatientInput);

        pnlSchedule.add(new JLabel("Bác sĩ:"));
        cboDoctor = new JComboBox<>();
        cboDoctor.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Doctor) setText("BS. Mã GP: " + ((Doctor) value).getLicenseNumber());
                return this;
            }
        });
        pnlSchedule.add(cboDoctor);

        pnlSchedule.add(new JLabel("Ngày hẹn:"));
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        dateChooser.setDate(new java.util.Date());
        pnlSchedule.add(dateChooser);

        pnlSchedule.add(new JLabel("Lý do:"), "aligny top");
        txtReason = new JTextArea(5, 20);
        txtReason.setLineWrap(true);
        txtReason.setWrapStyleWord(true);
        pnlSchedule.add(new JScrollPane(txtReason), "height 80:100:");

        JPanel pnlScheduleButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        JButton btnAdd = new JButton("Đặt lịch");
        btnAdd.addActionListener(e -> addAppointment());
        JButton btnDelete = new JButton("Hủy lịch (đã chọn)");
        btnDelete.addActionListener(e -> deleteAppointment());
        pnlScheduleButtons.add(btnAdd);
        pnlScheduleButtons.add(btnDelete);
        pnlSchedule.add(pnlScheduleButtons, "span 2, center");

        // === KHU VỰC 2: TRA CỨU LỊCH HẸN ===
        JPanel pnlSearch = new JPanel(new MigLayout("wrap 3, fillx, insets 10", "[right][grow, fill][]", "[]10[]10[]"));
        pnlSearch.setBorder(BorderFactory.createTitledBorder("Tra Cứu Lịch Hẹn"));

        pnlSearch.add(new JLabel("Tìm Bệnh nhân:"));

        cboSearchPatient = new JComboBox<>();
        cboSearchPatient.setEditable(true);
        cboSearchPatient.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Patient) setText(((Patient) value).getFullName());
                return this;
            }
        });
        JTextField searchPatientEditor = (JTextField) cboSearchPatient.getEditor().getEditorComponent();
        addLiveSearch(cboSearchPatient, searchPatientEditor);
        addFullListOnArrowClick(cboSearchPatient);
        pnlSearch.add(cboSearchPatient);

        JButton btnSearchByPatient = new JButton("Tra cứu theo BN");
        btnSearchByPatient.addActionListener(e -> searchAppointmentsByPatient());
        pnlSearch.add(btnSearchByPatient);

        pnlSearch.add(new JLabel("Tìm theo Bác sĩ:"));

        cboSearchDoctor = new JComboBox<>();
        cboSearchDoctor.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Doctor) setText("BS. Mã GP: " + ((Doctor) value).getLicenseNumber());
                return this;
            }
        });
        pnlSearch.add(cboSearchDoctor);

        JButton btnSearchByDoctor = new JButton("Tra cứu theo BS");
        btnSearchByDoctor.addActionListener(e -> searchAppointmentsByDoctor());
        pnlSearch.add(btnSearchByDoctor);

        JButton btnRefresh = new JButton("Làm mới danh sách");
        btnRefresh.addActionListener(e -> {
            loadDataToTable();
            loadDataToComboBoxes();
        });
        pnlSearch.add(btnRefresh, "span 3, center");

        // --- Gắn vào Panel Trái ---
        pnlWest.add(pnlSchedule, "wrap");
        pnlWest.add(pnlSearch);
        add(pnlWest, "grow");

        // --- KHU VỰC GIỮA (CENTER): BẢNG DANH SÁCH ---
        JPanel pnlCenter = new JPanel(new MigLayout("fill, insets 5", "[grow, fill]", "[grow, fill][grow, fill]"));
        pnlCenter.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Danh sách lịch hẹn", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, new Font("Segoe UI", Font.BOLD, 14)));

        activeTableModel = createTableModel();
        activeTable = new JTable(activeTableModel);
        setupTable(activeTable);

        historyTableModel = createTableModel();
        historyTable = new JTable(historyTableModel);
        setupTable(historyTable);

        JPanel pnlActive = new JPanel(new BorderLayout());
        pnlActive.setBorder(BorderFactory.createTitledBorder(" (SCHEDULED / COMPLETED) "));
        pnlActive.add(new JScrollPane(activeTable), BorderLayout.CENTER);

        JPanel pnlHistory = new JPanel(new BorderLayout());
        pnlHistory.setBorder(BorderFactory.createTitledBorder(" (CANCELLED / EXPIRED) "));
        pnlHistory.add(new JScrollPane(historyTable), BorderLayout.CENTER);

        pnlCenter.add(pnlActive, "wrap");
        pnlCenter.add(pnlHistory);

        add(pnlCenter);
    }

    // --- LOGIC ---

    private DefaultTableModel createTableModel() {
        String[] columns = {"ID", "Họ và Tên", "Tên Bác Sĩ", "Thời gian", "Trạng thái", "Lý do"};
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                switch (columnIndex) {
                    case 0: case 2: return Integer.class;
                    case 1: return String.class;
                    case 3: return LocalDateTime.class;
                    case 4: return AppointmentStatus.class;
                    default: return String.class;
                }
            }
        };
    }

    private void setupTable(JTable tbl) {
        tbl.setRowHeight(25);
        tbl.setAutoCreateRowSorter(true);
        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(JLabel.LEFT);
        tbl.getColumnModel().getColumn(0).setCellRenderer(leftRenderer);
        tbl.getColumnModel().getColumn(2).setCellRenderer(leftRenderer);
    }

    private void addFullListOnArrowClick(JComboBox<Patient> comboBox) {
        comboBox.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
                JTextField editor = (JTextField) comboBox.getEditor().getEditorComponent();
                // Chỉ load toàn bộ danh sách khi ô tìm kiếm trống
                if (editor.getText().trim().isEmpty()) {
                    List<Patient> allPatients = appointmentBUS.getAllPatients();
                    DefaultComboBoxModel<Patient> model = (DefaultComboBoxModel<Patient>) comboBox.getModel();
                    model.removeAllElements();
                    for (Patient p : allPatients) {
                        model.addElement(p);
                    }
                }
            }

            @Override
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
                // Không cần xử lý
            }

            @Override
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {
                // Không cần xử lý
            }
        });
    }

    private void addLiveSearch(JComboBox<Patient> comboBox, JTextField editor) {
        editor.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_DOWN || e.getKeyCode() == KeyEvent.VK_ENTER) {
                    return;
                }

                SwingUtilities.invokeLater(() -> {
                    String text = editor.getText();
                    int caretPosition = editor.getCaretPosition();

                    if (text.trim().length() > 0) {
                        List<Patient> patients = appointmentBUS.searchPatientsByName(text);
                        DefaultComboBoxModel<Patient> model = (DefaultComboBoxModel<Patient>) comboBox.getModel();
                        model.removeAllElements();
                        for (Patient p : patients) {
                            model.addElement(p);
                        }

                        editor.setText(text);
                        editor.setCaretPosition(Math.min(caretPosition, text.length()));

                        if (!patients.isEmpty()) {
                            comboBox.showPopup();
                        } else {
                            comboBox.hidePopup();
                        }
                    } else {
                        comboBox.hidePopup();
                        comboBox.removeAllItems();
                    }
                });
            }
        });
    }

    private void loadDataToComboBoxes() {
        cboDoctor.removeAllItems();
        cboSearchDoctor.removeAllItems();

        // Load Bác sĩ (Chỉ lấy ACTIVE)
        List<Doctor> doctors = appointmentBUS.getAllActiveDoctors();
        for (Doctor d : doctors) {
            cboDoctor.addItem(d);
            cboSearchDoctor.addItem(d);
        }
    }

    private void loadDataToTable() {
        activeTableModel.setRowCount(0);
        historyTableModel.setRowCount(0);
        List<AppointmentDisplayData> list = appointmentBUS.getAllAppointmentsForDisplay();
        populateTables(list);
    }

    private void populateTables(List<AppointmentDisplayData> list) {
        for (AppointmentDisplayData data : list) {
            Object[] rowData = new Object[]{
                data.getId(),
                data.getPatientName(),
                data.getDoctorId(),
                data.getAppointmentTime(),
                data.getStatus(),
                data.getReason()
            };
            if (data.getStatus() == AppointmentStatus.SCHEDULED || data.getStatus() == AppointmentStatus.COMPLETED) {
                activeTableModel.addRow(rowData);
            } else {
                historyTableModel.addRow(rowData);
            }
        }
    }

    private void addAppointment() {
        try {
            Object selectedPatientObject = cboPatient.getSelectedItem();
            Patient selectedPatient = null;

            // Kiểm tra xem đối tượng được chọn có phải là Patient hay không
            if (selectedPatientObject instanceof Patient) {
                selectedPatient = (Patient) selectedPatientObject;
            } else {
                // Nếu người dùng chỉ gõ chữ mà không chọn, selectedItem sẽ là String
                JOptionPane.showMessageDialog(this, "Vui lòng chọn một bệnh nhân hợp lệ từ danh sách.", "Lỗi Chọn Bệnh Nhân", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Doctor selectedDoctor = (Doctor) cboDoctor.getSelectedItem();
            String reason = txtReason.getText();

            if (selectedDoctor == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn Bác sĩ!");
                return;
            }

            // Xử lý ngày giờ
            java.util.Date datePart = dateChooser.getDate();
            if (datePart == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày!");
                return;
            }

            // Lấy ngày, gán giờ mặc định là 00:00 của ngày đó
            LocalDateTime finalDateTime = datePart.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().atStartOfDay();

            // Gọi BUS
            String result = appointmentBUS.bookAppointment(selectedPatient, selectedDoctor, finalDateTime, reason);

            if (result == null) { // Success
                JOptionPane.showMessageDialog(this, "Đặt lịch thành công!");
                loadDataToTable(); // Refresh bảng
                txtReason.setText("");
            } else {
                JOptionPane.showMessageDialog(this, result, "Lỗi Đặt Lịch", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Đã xảy ra lỗi không mong muốn: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchAppointmentsByPatient() {
        Object selected = cboSearchPatient.getSelectedItem();
        if (selected == null || selected.toString().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên hoặc chọn bệnh nhân để tra cứu!");
            return;
        }

        List<AppointmentDisplayData> resultList = appointmentBUS.searchAppointmentsByPatient(selected);

        // Cập nhật bảng kết quả
        activeTableModel.setRowCount(0);
        historyTableModel.setRowCount(0);
        populateTables(resultList);

        if (activeTableModel.getRowCount() == 0 && historyTableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy lịch hẹn nào phù hợp!");
        }
    }

    private void searchAppointmentsByDoctor() {
        Object selected = cboSearchDoctor.getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một bác sĩ để tra cứu!");
            return;
        }

        Doctor selectedDoctor = (Doctor) selected;
        List<AppointmentDisplayData> resultList = appointmentBUS.searchAppointmentsByDoctor(selectedDoctor);

        // Cập nhật bảng kết quả
        activeTableModel.setRowCount(0);
        historyTableModel.setRowCount(0);
        populateTables(resultList);

        if (activeTableModel.getRowCount() == 0 && historyTableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy lịch hẹn nào cho bác sĩ này!");
        }
    }

    private void deleteAppointment() {
        int selectedRow = activeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng ở bảng 'Hiện tại' để hủy!");
            return;
        }

        int id = (int) activeTable.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn hủy lịch hẹn ID: " + id + "? (Trạng thái sẽ chuyển thành CANCELLED)");
        
        if (confirm == JOptionPane.YES_OPTION) {
            String result = appointmentBUS.cancelAppointment(id);
            if (result == null) { // Success
                loadDataToTable();
                JOptionPane.showMessageDialog(this, "Đã hủy lịch hẹn thành công!");
            } else {
                JOptionPane.showMessageDialog(this, result, "Lỗi Hủy Lịch Hẹn", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) { 
        // Chạy thử giao diện
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new AppointmentGUI().setVisible(true);
        });
    }
}
