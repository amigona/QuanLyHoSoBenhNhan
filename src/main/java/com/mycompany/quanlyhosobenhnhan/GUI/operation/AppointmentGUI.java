package com.mycompany.quanlyhosobenhnhan.GUI.operation;

import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS.AppointmentDisplayData;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class AppointmentGUI extends JFrame {

    private JComboBox<Patient> cboPatient;
    private JComboBox<Patient> cboSearchPatient;
    private JComboBox<Doctor> cboSearchDoctor;
    private JComboBox<Doctor> cboDoctor;
    private JDateChooser dateChooser;
    private JSpinner timeSpinner;
    private JComboBox<AppointmentStatus> cboStatus;
    private JTextArea txtReason;
    private JTable table;
    private DefaultTableModel tableModel;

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

        // 1. Cấu trúc Layout chính: BorderLayout
        setLayout(new BorderLayout(10, 10));
        // Padding cho toàn bộ cửa sổ
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        // --- KHU VỰC TRÁI (WEST): FORM NHẬP LIỆU & NÚT BẤM ---
        JPanel pnlWest = new JPanel(new BorderLayout(10, 10));
        pnlWest.setPreferredSize(new Dimension(420, 0)); // Tăng chiều rộng để hiển thị đủ nút

        JTabbedPane tabbedPane = new JTabbedPane();

        // === TAB 1: ĐẶT LỊCH HẸN ===
        JPanel pnlSchedule = new JPanel(new BorderLayout(10, 10));
        pnlSchedule.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel pnlScheduleInputs = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Khoảng cách giữa các ô (Padding)
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.EAST;

        // --- Row 0: Bệnh nhân ---
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        pnlScheduleInputs.add(new JLabel("Tên Bệnh nhân:"), gbc);

        JPanel pnlPatientInput = new JPanel(new BorderLayout(5, 0));
        cboPatient = new JComboBox<>();
        cboPatient.setEditable(true); // Cho phép người dùng nhập liệu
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

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        pnlScheduleInputs.add(pnlPatientInput, gbc);

        // --- Row 1: Bác sĩ ---
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        pnlScheduleInputs.add(new JLabel("Bác sĩ:"), gbc);
        cboDoctor = new JComboBox<>();
        cboDoctor.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Doctor) setText("BS. Mã GP: " + ((Doctor) value).getLicenseNumber());
                return this;
            }
        });
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        pnlScheduleInputs.add(cboDoctor, gbc);

        // --- Row 2: Ngày hẹn ---
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        pnlScheduleInputs.add(new JLabel("Ngày hẹn:"), gbc);
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        dateChooser.setDate(new java.util.Date()); // Mặc định hôm nay
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        pnlScheduleInputs.add(dateChooser, gbc);

        // --- Row 3: Giờ hẹn ---
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        pnlScheduleInputs.add(new JLabel("Giờ:"), gbc);
        timeSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(timeSpinner, "HH:mm");
        timeSpinner.setEditor(timeEditor);
        timeSpinner.setValue(new java.util.Date()); // Set giờ hiện tại
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1.0;
        pnlScheduleInputs.add(timeSpinner, gbc);

        // --- Row 4: Trạng thái ---
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        pnlScheduleInputs.add(new JLabel("Trạng thái:"), gbc);
        cboStatus = new JComboBox<>(AppointmentStatus.values());
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 1.0;
        pnlScheduleInputs.add(cboStatus, gbc);

        // --- Row 5: Lý do khám ---
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHEAST; // Căn góc trên phải
        pnlScheduleInputs.add(new JLabel("Lý do:"), gbc);
        txtReason = new JTextArea(3, 20);
        txtReason.setLineWrap(true);
        txtReason.setWrapStyleWord(true);
        JScrollPane scrollReason = new JScrollPane(txtReason);
        gbc.gridx = 1; gbc.gridy = 5; gbc.weightx = 0; gbc.weighty = 0; // Cho phép giãn dọc
        gbc.fill = GridBagConstraints.BOTH;
        pnlScheduleInputs.add(scrollReason, gbc);

        JPanel pnlScheduleButtons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnAdd = new JButton("Đặt lịch");
        btnAdd.addActionListener(e -> addAppointment());
        pnlScheduleButtons.add(btnAdd);

        pnlSchedule.add(pnlScheduleInputs, BorderLayout.CENTER);
        pnlSchedule.add(pnlScheduleButtons, BorderLayout.SOUTH);

        // === TAB 2: TRA CỨU LỊCH HẸN ===
        JPanel pnlSearch = new JPanel(new GridBagLayout());
        pnlSearch.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbcSearch = new GridBagConstraints();
        gbcSearch.insets = new Insets(5, 5, 5, 5);
        gbcSearch.fill = GridBagConstraints.HORIZONTAL;

        // Search Patient
        gbcSearch.gridx = 0; gbcSearch.gridy = 0; gbcSearch.weightx = 0;
        pnlSearch.add(new JLabel("Tìm Bệnh nhân:"), gbcSearch);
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
        gbcSearch.gridx = 1; gbcSearch.gridy = 0; gbcSearch.weightx = 1.0;
        pnlSearch.add(cboSearchPatient, gbcSearch);
        JButton btnSearchByPatient = new JButton("Tra cứu theo BN");
        btnSearchByPatient.addActionListener(e -> searchAppointmentsByPatient());
        gbcSearch.gridx = 2; gbcSearch.gridy = 0; gbcSearch.weightx = 0;
        pnlSearch.add(btnSearchByPatient, gbcSearch);

        // Search Doctor
        gbcSearch.gridx = 0; gbcSearch.gridy = 1; gbcSearch.weightx = 0;
        pnlSearch.add(new JLabel("Tìm theo Bác sĩ:"), gbcSearch);
        cboSearchDoctor = new JComboBox<>();
        cboSearchDoctor.setRenderer(new DefaultListCellRenderer() {
             @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Doctor) setText("BS. Mã GP: " + ((Doctor) value).getLicenseNumber());
                return this;
            }
        });
        gbcSearch.gridx = 1; gbcSearch.gridy = 1; gbcSearch.weightx = 1.0;
        pnlSearch.add(cboSearchDoctor, gbcSearch);
        JButton btnSearchByDoctor = new JButton("Tra cứu theo BS");
        btnSearchByDoctor.addActionListener(e -> searchAppointmentsByDoctor());
        gbcSearch.gridx = 2; gbcSearch.gridy = 1; gbcSearch.weightx = 0;
        pnlSearch.add(btnSearchByDoctor, gbcSearch);

        // --- LẮP RÁP TABS VÀ PANEL WEST ---
        tabbedPane.addTab("Đặt Lịch Hẹn", pnlSchedule);
        tabbedPane.addTab("Tra Cứu Lịch Hẹn", pnlSearch);

        // --- PANEL NÚT BẤM TOÀN CỤC ---
        JPanel pnlGlobalButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnDelete = new JButton("Hủy lịch (Xóa)");
        btnDelete.addActionListener(e -> deleteAppointment());
        JButton btnRefresh = new JButton("Làm mới");
        btnRefresh.addActionListener(e -> {
            loadDataToTable();
            loadDataToComboBoxes();
        });
        pnlGlobalButtons.add(btnDelete);
        pnlGlobalButtons.add(btnRefresh);

        // Lắp ráp Panel West
        pnlWest.add(tabbedPane, BorderLayout.CENTER);
        pnlWest.add(pnlGlobalButtons, BorderLayout.SOUTH);
        add(pnlWest, BorderLayout.WEST);

        // --- KHU VỰC GIỮA (CENTER): BẢNG DANH SÁCH ---
        JPanel pnlCenter = new JPanel(new BorderLayout());
        pnlCenter.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Danh sách lịch hẹn", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, new Font("Segoe UI", Font.BOLD, 14)));

        String[] columns = {"ID", "Họ và Tên", "Bác sĩ ID", "Thời gian", "Trạng thái", "Lý do"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho sửa trực tiếp trên bảng
            }

            // Ghi đè phương thức này để trình sắp xếp biết cách so sánh các cột
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                switch (columnIndex) {
                    case 0: // ID
                    case 2: // Bác sĩ ID
                        return Integer.class;
                    case 1: // Họ và Tên
                        return String.class;
                    case 3: // Thời gian
                        return LocalDateTime.class;
                    case 4: // Trạng thái
                        return AppointmentStatus.class;
                    default:
                        return String.class; // Các cột còn lại là String
                }
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        
        // Kích hoạt chức năng sắp xếp cho bảng.
        // Người dùng có thể nhấp vào tiêu đề cột để sắp xếp.
        table.setAutoCreateRowSorter(true);

        // Căn lề trái cho cột ID (index 0) và Bác sĩ ID (index 2)
        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(JLabel.LEFT);
        table.getColumnModel().getColumn(0).setCellRenderer(leftRenderer);
        table.getColumnModel().getColumn(2).setCellRenderer(leftRenderer);

        // JScrollPane bao quanh Table
        pnlCenter.add(new JScrollPane(table), BorderLayout.CENTER);

        add(pnlCenter, BorderLayout.CENTER);
    }

    // --- LOGIC ---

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
        tableModel.setRowCount(0); // Xóa dữ liệu cũ
        List<AppointmentDisplayData> list = appointmentBUS.getAllAppointmentsForDisplay();
        for (AppointmentDisplayData data : list) {
            tableModel.addRow(new Object[]{
                data.getId(),
                data.getPatientName(),
                data.getDoctorId(),
                data.getAppointmentTime(),
                data.getStatus(),
                data.getReason()
            });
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
            java.util.Date timePart = (java.util.Date) timeSpinner.getValue();
            
            if (datePart == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày!");
                return;
            }

            // Gộp ngày và giờ thành LocalDateTime
            LocalDateTime localDate = datePart.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
            LocalDateTime localTime = timePart.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
            
            LocalDateTime finalDateTime = LocalDateTime.of(
                localDate.getYear(), localDate.getMonth(), localDate.getDayOfMonth(),
                localTime.getHour(), localTime.getMinute()
            );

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
        tableModel.setRowCount(0);
        for (AppointmentDisplayData data : resultList) {
            tableModel.addRow(new Object[]{
                data.getId(),
                data.getPatientName(),
                data.getDoctorId(),
                data.getAppointmentTime(),
                data.getStatus(),
                data.getReason()
            });
        }

        if (tableModel.getRowCount() == 0) {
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
        tableModel.setRowCount(0);
        for (AppointmentDisplayData data : resultList) {
            tableModel.addRow(new Object[]{
                data.getId(),
                data.getPatientName(),
                data.getDoctorId(),
                data.getAppointmentTime(),
                data.getStatus(),
                data.getReason()
            });
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy lịch hẹn nào cho bác sĩ này!");
        }
    }

    private void deleteAppointment() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng để xóa!");
            return;
        }

        int id = (int) table.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa lịch hẹn ID: " + id + "?");
        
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
