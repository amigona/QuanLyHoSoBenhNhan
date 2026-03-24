package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.medical;

import java.awt.Window;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS.AppointmentDisplayData;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.util.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;
import com.mycompany.quanlyhosobenhnhan.util.TableColumnUtils;

import net.miginfocom.swing.MigLayout;

public class DoctorAppointmentListPanel extends DashboardContentPanel {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final AppointmentBUS appointmentBUS = new AppointmentBUS();
    private final DoctorBUS doctorBUS = new DoctorBUS();

    private final Consumer<Integer> startExaminationHandler;

    private JTable appointmentTable;
    private DefaultTableModel appointmentTableModel;
    private JLabel lblDoctorInfo;
    private JButton btnStartExamination;
    private JButton btnRefresh;

    public DoctorAppointmentListPanel() {
        this(null);
    }

    public DoctorAppointmentListPanel(Consumer<Integer> startExaminationHandler) {
        this.startExaminationHandler = startExaminationHandler;
        initUI();
        loadAppointments();
    }

    private void initUI() {
        setLayout(new MigLayout("fill, insets 10", "[grow, fill]", "[]10[]10[grow, fill]"));

        add(createHeaderPanel(), "growx, wrap");
        add(createActionPanel(), "growx, wrap");
        add(createAppointmentTablePanel(), "grow");
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 12", "[grow][]", "[]"));
        panel.setBorder(BorderFactory.createTitledBorder("Doctor Appointments"));

        lblDoctorInfo = new JLabel("Bác sĩ hiện tại: -");
        panel.add(lblDoctorInfo, "growx");
        panel.add(new JLabel("Danh sách lịch hẹn của bác sĩ"), "align right");
        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new MigLayout("insets 10, fillx", "[grow][180!][120!]"));
        panel.setBorder(BorderFactory.createTitledBorder("Actions"));

        panel.add(new JLabel("Chọn một appointment để bắt đầu quá trình khám."), "growx");

        btnStartExamination = new JButton("Start Examination");
        btnStartExamination.addActionListener(e -> openSelectedAppointment());

        btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadAppointments());

        panel.add(btnStartExamination, "growx");
        panel.add(btnRefresh, "growx");
        return panel;
    }

    private JScrollPane createAppointmentTablePanel() {
        appointmentTableModel = new DefaultTableModel(
                new String[] { "Appointment ID", "Slot", "Time", "Patient", "Phone", "Status" },
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        appointmentTable = new JTable(appointmentTableModel);
        appointmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        appointmentTable.setRowHeight(28);
        appointmentTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        appointmentTable.getSelectionModel().addListSelectionListener(e -> updateActionState());

        TableColumnUtils.setFixedWidth(appointmentTable, 0, 120);
        TableColumnUtils.setFixedWidth(appointmentTable, 1, 90);
        TableColumnUtils.setFixedWidth(appointmentTable, 5, 120);

        JScrollPane scrollPane = new JScrollPane(appointmentTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Appointment List"));
        return scrollPane;
    }

    private void loadAppointments() {
        appointmentTableModel.setRowCount(0);

        int doctorId = getCurrentDoctorId();
        String doctorName = SessionContext.getUser() != null ? SessionContext.getUser().getFullName() : "-";
        lblDoctorInfo.setText("Bác sĩ hiện tại: " + doctorName);

        if (doctorId <= 0) {
            updateActionState();
            return;
        }

        List<AppointmentDisplayData> appointments = appointmentBUS.searchAppointmentsByDoctor(doctorId);
        for (AppointmentDisplayData appointment : appointments) {
            if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
                continue;
            }
            appointmentTableModel.addRow(new Object[] {
                    appointment.getId(),
                    formatSlot(appointment),
                    appointment.getAppointmentTime() != null ? TIME_FORMATTER.format(appointment.getAppointmentTime()) : "-",
                    appointment.getPatientName(),
                    appointment.getPatientPhone(),
                    getStatusText(appointment.getStatus())
            });
        }

        TableColumnUtils.packColumns(appointmentTable, 220, 0, 1, 5);

        if (appointmentTableModel.getRowCount() > 0) {
            appointmentTable.setRowSelectionInterval(0, 0);
        }
        updateActionState();
    }

    private void updateActionState() {
        btnStartExamination.setEnabled(appointmentTable != null && appointmentTable.getSelectedRow() >= 0);
    }

    private void openSelectedAppointment() {
        Integer appointmentId = getSelectedAppointmentId();
        if (appointmentId == null) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn appointment cần khám.",
                    "Chưa chọn appointment",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (startExaminationHandler != null) {
            startExaminationHandler.accept(appointmentId);
            return;
        }

        openStandaloneExamination(appointmentId);
    }

    private void openStandaloneExamination(int appointmentId) {
        DoctorExaminationPanel examinationPanel = new DoctorExaminationPanel(appointmentId);
        Window owner = SwingUtilities.getWindowAncestor(this);

        JFrame frame = new JFrame("Doctor Examination - Appointment #" + appointmentId);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setContentPane(examinationPanel);
        frame.setSize(1100, 760);
        frame.setLocationRelativeTo(owner != null ? owner : this);
        frame.setVisible(true);
    }

    private Integer getSelectedAppointmentId() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }

        int modelRow = appointmentTable.convertRowIndexToModel(selectedRow);
        return (int) appointmentTableModel.getValueAt(modelRow, 0);
    }

    private int getCurrentDoctorId() {
        if (SessionContext.getUser() == null) {
            return 0;
        }

        Doctor doctor = doctorBUS.getByUserId(SessionContext.getUser().getId());
        return doctor != null ? doctor.getId() : 0;
    }

    private String formatSlot(AppointmentDisplayData appointment) {
        if (appointment.getShift() == null) {
            return String.valueOf(appointment.getSlotNumber());
        }
        return appointment.getShift().getDisplayName() + " - " + appointment.getSlotNumber();
    }

    private String getStatusText(AppointmentStatus status) {
        if (status == null) {
            return "-";
        }
        return switch (status) {
            case SCHEDULED -> "Scheduled";
            case COMPLETED -> "Completed";
            case CANCELLED -> "Cancelled";
            case EXPIRED -> "Expired";
        };
    }
}
