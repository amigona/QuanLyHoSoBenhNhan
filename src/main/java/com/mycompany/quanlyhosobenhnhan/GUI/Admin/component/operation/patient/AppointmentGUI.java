package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.patient;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.beans.PropertyChangeEvent;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DepartmentBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.SpecializationBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS.AppointmentDisplayData;
import com.mycompany.quanlyhosobenhnhan.DTO.DepartmentDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.DoctorDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.SpecializationDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.enums.WorkShift;
import com.mycompany.quanlyhosobenhnhan.util.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.util.TableColumnUtils;
import com.toedter.calendar.JDateChooser;

import net.miginfocom.swing.MigLayout;

public class AppointmentGUI extends DashboardContentPanel {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final AppointmentBUS appointmentBUS = new AppointmentBUS();
    private final DepartmentBUS departmentBUS = new DepartmentBUS();
    private final SpecializationBUS specializationBUS = new SpecializationBUS();

    private JComboBox<DepartmentDTO> cboDepartment;
    private JComboBox<SpecializationDTO> cboSpecialization;
    private JComboBox<DoctorDTO> cboDoctor;
    private JComboBox<WorkShift> cboShift;
    private JComboBox<Patient> cboPatient;
    private JComboBox<Patient> cboSearchPatient;
    private JComboBox<DoctorDTO> cboSearchDoctor;
    private JDateChooser dateChooser;
    private JTextArea txtReason;
    private JLabel lblShiftInfo;
    private JTable activeTable;
    private DefaultTableModel activeTableModel;
    private JTable historyTable;
    private DefaultTableModel historyTableModel;
    private Timer patientSearchTimer;
    private Timer searchPatientTimer;
    private boolean isUpdatingPatientModel = false;

    private List<SpecializationDTO> allSpecializations = new ArrayList<>();

    public AppointmentGUI() {
        initComponents();
        initSearchTimers();
        loadInitialData();
    }

    private void initComponents() {
        setLayout(new MigLayout("fillx, insets 10", "[grow 46, fill][grow 54, fill]", "[grow, fill]"));

        JPanel leftPanel = new JPanel(new MigLayout("fill, insets 0", "[fill]", "[grow][grow]"));
        leftPanel.add(createBookingPanel(), "growx, wrap"); 
        leftPanel.add(createSearchPanel(), "growx");
        add(leftPanel, "grow");

        add(createTablePanel(), "grow");
    }

    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx, insets 10", "[90::110, right][grow, fill]"));
        panel.setBorder(BorderFactory.createTitledBorder("Đặt lịch hẹn"));

        cboDepartment = new JComboBox<>();
        cboDepartment.setRenderer(createRenderer(value -> value instanceof DepartmentDTO dto
                ? dto.getCode() + " - " + dto.getName()
                : "Chọn phòng ban"));
        cboDepartment.addActionListener(e -> {
            refreshSpecializationOptions();
            refreshDoctorOptions();
        });

        cboSpecialization = new JComboBox<>();
        cboSpecialization.setRenderer(createRenderer(value -> value instanceof SpecializationDTO dto
                ? dto.getCode() + " - " + dto.getName()
                : "Chọn chuyên khoa"));
        cboSpecialization.addActionListener(e -> refreshDoctorOptions());

        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        dateChooser.setDate(java.util.Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        dateChooser.addPropertyChangeListener("date", this::handleDateChanged);

        cboDoctor = new JComboBox<>();
        cboDoctor.setRenderer(createRenderer(value -> value instanceof DoctorDTO dto
                ? dto.getUserFullName() + " - " + dto.getLicenseNumber()
                : "Chọn bác sĩ"));
        cboDoctor.addActionListener(e -> refreshShiftOptions());

        cboShift = new JComboBox<>();
        cboShift.setRenderer(createRenderer(value -> value instanceof WorkShift shift
                ? shift.getDisplayName()
                : "Chọn buổi khám"));
        cboShift.addActionListener(e -> refreshShiftInfo());

        lblShiftInfo = new JLabel("Chọn bác sĩ và buổi để xem số ca còn lại.");

        cboPatient = new JComboBox<>();
        cboPatient.setEditable(true);
        cboPatient.setRenderer(createRenderer(value -> value instanceof Patient patient
                ? patient.getFullName()
                : ""));
        JTextField patientEditor = (JTextField) cboPatient.getEditor().getEditorComponent();
        addLiveSearch(cboPatient, patientEditor);
        addFullListOnArrowClick(cboPatient);

        txtReason = new JTextArea(4, 20);
        txtReason.setLineWrap(true);
        txtReason.setWrapStyleWord(true);

        panel.add(new JLabel("Phòng ban:"));
        panel.add(cboDepartment, "growx");

        panel.add(new JLabel("Chuyên khoa:"));
        panel.add(cboSpecialization, "growx");

        panel.add(new JLabel("Ngày khám:"));
        panel.add(dateChooser, "growx");

        panel.add(new JLabel("Bác sĩ:"));
        panel.add(cboDoctor, "growx");

        panel.add(new JLabel("Buổi khám:"));
        panel.add(cboShift, "growx");

        panel.add(new JLabel("Sức chứa:"));
        panel.add(lblShiftInfo, "growx");

        panel.add(new JLabel("Bệnh nhân:"));
        panel.add(cboPatient, "growx");

        panel.add(new JLabel("Lý do:"), "aligny top");
        panel.add(new JScrollPane(txtReason), "growx, hmin 90");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        JButton btnBook = new JButton("Đặt lịch");
        btnBook.addActionListener(e -> addAppointment());
        JButton btnCancel = new JButton("Hủy lịch đã chọn");
        btnCancel.addActionListener(e -> deleteAppointment());
        buttonPanel.add(btnBook);
        buttonPanel.add(btnCancel);
        panel.add(buttonPanel, "span 2, center");

        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 3, fillx, insets 10", "[90::110, right][grow, fill][160::210]"));
        panel.setBorder(BorderFactory.createTitledBorder("Tra cứu lịch hẹn"));

        cboSearchPatient = new JComboBox<>();
        cboSearchPatient.setEditable(true);
        cboSearchPatient.setRenderer(createRenderer(value -> value instanceof Patient patient
                ? patient.getFullName()
                : ""));
        JTextField searchPatientEditor = (JTextField) cboSearchPatient.getEditor().getEditorComponent();
        addLiveSearch(cboSearchPatient, searchPatientEditor);
        addFullListOnArrowClick(cboSearchPatient);

        cboSearchDoctor = new JComboBox<>();
        cboSearchDoctor.setRenderer(createRenderer(value -> value instanceof DoctorDTO dto
                ? dto.getUserFullName() + " - " + dto.getLicenseNumber()
                : "Chọn bác sĩ"));

        JButton btnSearchPatient = new JButton("Tra cứu theo bệnh nhân");
        btnSearchPatient.addActionListener(e -> searchAppointmentsByPatient());

        JButton btnSearchDoctor = new JButton("Tra cứu theo bác sĩ");
        btnSearchDoctor.addActionListener(e -> searchAppointmentsByDoctor());

        JButton btnRefresh = new JButton("Làm mới danh sách");
        btnRefresh.addActionListener(e -> loadInitialData());

        panel.add(new JLabel("Bệnh nhân:"));
        panel.add(cboSearchPatient, "growx");
        panel.add(btnSearchPatient);

        panel.add(new JLabel("Bác sĩ:"));
        panel.add(cboSearchDoctor, "growx");
        panel.add(btnSearchDoctor);

        panel.add(btnRefresh, "span 3, center");
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 5", "[grow]", "[grow][grow]"));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Danh sách lịch hẹn",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                panel.getFont().deriveFont(java.awt.Font.BOLD, 14f)));

        activeTableModel = createTableModel();
        activeTable = new JTable(activeTableModel);
        activeTable.setAutoCreateRowSorter(true);
        activeTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        activeTable.setRowHeight(26);
        configureTable(activeTable);

        historyTableModel = createTableModel();
        historyTable = new JTable(historyTableModel);
        historyTable.setAutoCreateRowSorter(true);
        historyTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        historyTable.setRowHeight(26);
        configureTable(historyTable);

        JPanel currentPanel = new JPanel(new BorderLayout());
        currentPanel.setBorder(BorderFactory.createTitledBorder("Lịch đang hiệu lực"));
        currentPanel.add(new JScrollPane(activeTable), BorderLayout.CENTER);

        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBorder(BorderFactory.createTitledBorder("Lịch đã hủy / quá hạn"));
        historyPanel.add(new JScrollPane(historyTable), BorderLayout.CENTER);

        panel.add(currentPanel, "grow, wrap");
        panel.add(historyPanel, "grow");
        return panel;
    }

    private DefaultTableModel createTableModel() {
        return new DefaultTableModel(new String[] {
                "ID", "Bệnh nhân", "Bác sĩ", "Ngày giờ", "Buổi", "Ca", "Trạng thái", "Lý do"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void loadInitialData() {
        loadDepartments();
        loadSearchDoctors();
        loadTables();
    }

    private void loadDepartments() {
        cboDepartment.removeAllItems();
        for (DepartmentDTO department : departmentBUS.getAllDTO()) {
            cboDepartment.addItem(department);
        }

        allSpecializations = specializationBUS.getAllDTO();
        refreshSpecializationOptions();
    }

    private void refreshSpecializationOptions() {
        DepartmentDTO selectedDepartment = (DepartmentDTO) cboDepartment.getSelectedItem();
        cboSpecialization.removeAllItems();

        if (selectedDepartment == null) {
            return;
        }

        for (SpecializationDTO specialization : allSpecializations) {
            if (selectedDepartment.getCode().equals(specialization.getDepartmentCode())) {
                cboSpecialization.addItem(specialization);
            }
        }

        refreshDoctorOptions();
    }

    private void refreshDoctorOptions() {
        cboDoctor.removeAllItems();

        SpecializationDTO specialization = (SpecializationDTO) cboSpecialization.getSelectedItem();
        LocalDate selectedDate = getSelectedDate();
        if (specialization == null || selectedDate == null) {
            refreshShiftOptions();
            return;
        }

        for (DoctorDTO doctor : appointmentBUS.getAvailableDoctorsBySpecializationAndDate(specialization.getId(), selectedDate)) {
            cboDoctor.addItem(doctor);
        }

        refreshShiftOptions();
    }

    private void refreshShiftOptions() {
        cboShift.removeAllItems();

        DoctorDTO selectedDoctor = (DoctorDTO) cboDoctor.getSelectedItem();
        LocalDate selectedDate = getSelectedDate();
        if (selectedDoctor == null || selectedDate == null) {
            refreshShiftInfo();
            return;
        }

        for (WorkShift shift : appointmentBUS.getAvailableShiftsForDoctor(selectedDoctor.getId(), selectedDate)) {
            cboShift.addItem(shift);
        }

        refreshShiftInfo();
    }

    private void refreshShiftInfo() {
        DoctorDTO selectedDoctor = (DoctorDTO) cboDoctor.getSelectedItem();
        WorkShift selectedShift = (WorkShift) cboShift.getSelectedItem();
        LocalDate selectedDate = getSelectedDate();

        if (selectedDoctor == null || selectedShift == null || selectedDate == null) {
            lblShiftInfo.setText("Chọn bác sĩ và buổi để xem số ca còn lại.");
            return;
        }

        int remaining = appointmentBUS.getRemainingSlots(selectedDoctor.getId(), selectedDate, selectedShift);
        lblShiftInfo.setText(selectedShift.getDisplayName() + " còn " + remaining + "/" + AppointmentBUS.MAX_SLOTS_PER_SHIFT + " ca.");
    }

    private void loadSearchDoctors() {
        cboSearchDoctor.removeAllItems();
        for (DoctorDTO doctor : appointmentBUS.getAllActiveDoctors()) {
            cboSearchDoctor.addItem(doctor);
        }
    }

    private void loadTables() {
        populateTables(appointmentBUS.getAllAppointmentsForDisplay());
    }

    private void populateTables(List<AppointmentDisplayData> appointments) {
        activeTableModel.setRowCount(0);
        historyTableModel.setRowCount(0);

        for (AppointmentDisplayData appointment : appointments) {
            Object[] rowData = new Object[] {
                    appointment.getId(),
                    appointment.getPatientName(),
                    appointment.getDoctorName(),
                    DATE_TIME_FORMATTER.format(appointment.getAppointmentTime()),
                    appointment.getShift() != null ? appointment.getShift().getDisplayName() : "",
                    appointment.getSlotNumber(),
                    appointment.getStatus(),
                    appointment.getReason()
            };

            if (appointment.getStatus() == AppointmentStatus.SCHEDULED
                    || appointment.getStatus() == AppointmentStatus.COMPLETED) {
                activeTableModel.addRow(rowData);
            } else {
                historyTableModel.addRow(rowData);
            }
        }

        TableColumnUtils.packColumns(activeTable, 180, 0, 4, 5);
        TableColumnUtils.packColumns(historyTable, 180, 0, 4, 5);
    }

    private void configureTable(JTable table) {
        TableColumnUtils.setFixedWidth(table, 0, 55);
        TableColumnUtils.setFixedWidth(table, 4, 75);
        TableColumnUtils.setFixedWidth(table, 5, 45);
    }

    private void addAppointment() {
        Object selectedPatientObject = cboPatient.getSelectedItem();
        if (!(selectedPatientObject instanceof Patient patient)) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn một bệnh nhân hợp lệ từ danh sách.",
                    "Lỗi chọn bệnh nhân",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        DoctorDTO doctor = (DoctorDTO) cboDoctor.getSelectedItem();
        WorkShift shift = (WorkShift) cboShift.getSelectedItem();
        LocalDate selectedDate = getSelectedDate();

        if (doctor == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn bác sĩ.", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (selectedDate == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày khám.", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (shift == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn buổi khám.", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String result = appointmentBUS.bookAppointment(patient, doctor.getId(), selectedDate, shift, txtReason.getText().trim());
        if (result == null) {
            JOptionPane.showMessageDialog(this, "Đặt lịch thành công.");
            txtReason.setText("");
            loadTables();
            refreshShiftOptions();
        } else {
            JOptionPane.showMessageDialog(this, result, "Lỗi đặt lịch", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchAppointmentsByPatient() {
        Object selected = cboSearchPatient.getSelectedItem();
        if (selected == null || selected.toString().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập tên hoặc chọn bệnh nhân để tra cứu.",
                    "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<AppointmentDisplayData> resultList = appointmentBUS.searchAppointmentsByPatient(selected);
        populateTables(resultList);

        if (resultList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy lịch hẹn phù hợp.");
        }
    }

    private void searchAppointmentsByDoctor() {
        DoctorDTO selectedDoctor = (DoctorDTO) cboSearchDoctor.getSelectedItem();
        if (selectedDoctor == null) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn bác sĩ để tra cứu.",
                    "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<AppointmentDisplayData> resultList = appointmentBUS.searchAppointmentsByDoctor(selectedDoctor.getId());
        populateTables(resultList);

        if (resultList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy lịch hẹn của bác sĩ đã chọn.");
        }
    }

    private void deleteAppointment() {
        int selectedRow = activeTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn một lịch ở bảng hiện tại để hủy.",
                    "Chưa chọn lịch",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int modelRow = activeTable.convertRowIndexToModel(selectedRow);
        int appointmentId = (int) activeTableModel.getValueAt(modelRow, 0);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn hủy lịch hẹn ID: " + appointmentId + "?",
                "Xác nhận hủy lịch",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String result = appointmentBUS.cancelAppointment(appointmentId);
        if (result == null) {
            JOptionPane.showMessageDialog(this, "Đã hủy lịch hẹn thành công.");
            loadTables();
            refreshShiftOptions();
        } else {
            JOptionPane.showMessageDialog(this, result, "Lỗi hủy lịch", JOptionPane.ERROR_MESSAGE);
        }
    }

    private LocalDate getSelectedDate() {
        if (dateChooser.getDate() == null) {
            return null;
        }
        return dateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private void handleDateChanged(PropertyChangeEvent event) {
        if ("date".equals(event.getPropertyName())) {
            refreshDoctorOptions();
        }
    }

    private void initSearchTimers() {
        patientSearchTimer = new Timer(300, e -> searchPatients(cboPatient));
        patientSearchTimer.setRepeats(false);

        searchPatientTimer = new Timer(300, e -> searchPatients(cboSearchPatient));
        searchPatientTimer.setRepeats(false);
    }

    private DefaultListCellRenderer createRenderer(java.util.function.Function<Object, String> labelBuilder) {
        return new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setText(labelBuilder.apply(value));
                return this;
            }
        };
    }

    private void addFullListOnArrowClick(JComboBox<Patient> comboBox) {
        comboBox.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
                JTextField editor = (JTextField) comboBox.getEditor().getEditorComponent();
                if (editor.getText().trim().isEmpty()) {
                    updatePatientModel(comboBox, appointmentBUS.getAllPatients());
                }
            }

            @Override
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
            }

            @Override
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {
            }
        });
    }

    private void addLiveSearch(JComboBox<Patient> comboBox, JTextField editor) {
        editor.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                debouncePatientSearch(comboBox);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                debouncePatientSearch(comboBox);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                debouncePatientSearch(comboBox);
            }
        });
    }

    private void debouncePatientSearch(JComboBox<Patient> comboBox) {
        if (isUpdatingPatientModel) return;
        Timer timer = comboBox == cboPatient ? patientSearchTimer : searchPatientTimer;
        if (timer != null) {
            timer.restart();
        }
    }

    private void searchPatients(JComboBox<Patient> comboBox) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> searchPatients(comboBox));
            return;
        }

        JTextField editor = (JTextField) comboBox.getEditor().getEditorComponent();
        String text = editor.getText();
        if (text == null || text.trim().isEmpty()) {
            comboBox.hidePopup();
            return;
        }

        List<Patient> patients = appointmentBUS.searchPatientsByName(text);
        updatePatientModel(comboBox, patients);

        if (!patients.isEmpty()) {
            comboBox.showPopup();
        } else {
            comboBox.hidePopup();
        }
    }

    private void updatePatientModel(JComboBox<Patient> comboBox, List<Patient> patients) {
        JTextField editor = (JTextField) comboBox.getEditor().getEditorComponent();
        String currentText = editor.getText();
        int caretPos = editor.getCaretPosition();
        
        isUpdatingPatientModel = true;
        
        DefaultComboBoxModel<Patient> model;
        if (comboBox.getModel() instanceof DefaultComboBoxModel<Patient> currentModel) {
            model = currentModel;
        } else {
            model = new DefaultComboBoxModel<>();
            comboBox.setModel(model);
        }

        model.removeAllElements();
        for (Patient patient : patients) {
            model.addElement(patient);
        }
        comboBox.setSelectedItem(null);
        
        editor.setText(currentText);
        editor.setCaretPosition(Math.min(caretPos, currentText.length()));
        
        isUpdatingPatientModel = false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            JFrame frame = new JFrame("Quản lý lịch hẹn");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 720);
            frame.setLocationRelativeTo(null);
            frame.setContentPane(new AppointmentGUI());
            frame.setVisible(true);
        });
    }
}
