package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorWorkScheduleBUS;
import com.mycompany.quanlyhosobenhnhan.BUS.organization.DoctorWorkScheduleBUS.WeekSummary;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.DoctorWorkSchedule;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.TableColumnUtils;
import com.mycompany.quanlyhosobenhnhan.enums.WorkShift;
import com.mycompany.quanlyhosobenhnhan.util.SessionContext;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

import net.miginfocom.swing.MigLayout;

public class DoctorScheduleGUI extends DashboardContentPanel {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final DoctorBUS doctorBUS = new DoctorBUS();
    private final DoctorWorkScheduleBUS doctorWorkScheduleBUS = new DoctorWorkScheduleBUS();

    private JTable scheduleTable;
    private DefaultTableModel scheduleTableModel;
    private JTable historyTable;
    private DefaultTableModel historyTableModel;
    private JPanel schedulePanel;
    private JLabel lblCurrentWeek;

    private LocalDate startDate;
    private int doctorId;
    private boolean suppressHistorySelectionEvent;

    public DoctorScheduleGUI() {
        initDoctorContext();
        initUI();
        loadWeek(LocalDate.now());
        refreshHistoryTable();
    }

    private void initDoctorContext() {
        if (SessionContext.getUser() == null) {
            doctorId = 0;
            return;
        }

        Doctor doctor = doctorBUS.getByUserId(SessionContext.getUser().getId());
        doctorId = doctor != null ? doctor.getId() : 0;
    }

    private void initUI() {
        setLayout(new MigLayout("fillx, insets 10", "[grow, fill][210::230, fill]", "[grow, fill][grow, fill]"));

        schedulePanel = createSchedulePanel();
        JPanel actionPanel = createActionPanel();
        JPanel historyPanel = createHistoryPanel();
        JPanel navigationPanel = createNavigationPanel();

        add(schedulePanel, "cell 0 0, grow");
        add(actionPanel, "cell 1 0, growy, top");
        add(historyPanel, "cell 0 1, grow");
        add(navigationPanel, "cell 1 1, growy, top");
    }

    private JPanel createSchedulePanel() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 10", "[grow]", "[grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Sắp xếp lịch khám tuần"));
        panel.add(createScheduleTablePane(), "grow");
        return panel;
    }

    private JScrollPane createScheduleTablePane() {
        scheduleTableModel = new DefaultTableModel(new Object[] { "Ngày", "Thứ", "Sáng", "Chiều" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column >= 2;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex >= 2 ? Boolean.class : String.class;
            }
        };

        scheduleTable = new JTable(scheduleTableModel);
        scheduleTable.setRowHeight(30);
        scheduleTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        TableColumnUtils.setFixedWidth(scheduleTable, 0, 120);
        TableColumnUtils.setFixedWidth(scheduleTable, 1, 90);
        TableColumnUtils.setFixedWidth(scheduleTable, 2, 70);
        TableColumnUtils.setFixedWidth(scheduleTable, 3, 70);

        return new JScrollPane(scheduleTable);
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 1, fillx, insets 10", "[grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Tác vụ"));

        JButton btnSave = new JButton("Lưu lịch tuần");
        btnSave.addActionListener(e -> saveWeek());

        JButton btnRefresh = new JButton("Làm mới");
        btnRefresh.addActionListener(e -> {
            loadWeek(startDate != null ? startDate : LocalDate.now());
            refreshHistoryTable();
        });

        panel.add(btnSave, "growx");
        panel.add(btnRefresh, "growx");
        return panel;
    }

    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new MigLayout("fill, insets 10", "[grow]", "[][grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Lịch sử sắp xếp tuần đã đăng ký"));

        JLabel lblHint = new JLabel("Chọn một tuần trong danh sách để mở lại lịch đã lưu.");

        historyTableModel = new DefaultTableModel(new Object[] { "Tuần bắt đầu", "Tuần kết thúc", "Số buổi" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(historyTableModel);
        historyTable.setRowHeight(28);
        historyTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        historyTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        historyTable.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting() || suppressHistorySelectionEvent) {
                return;
            }
            int row = historyTable.getSelectedRow();
            if (row >= 0) {
                int modelRow = historyTable.convertRowIndexToModel(row);
                LocalDate selectedWeek = LocalDate.parse((String) historyTableModel.getValueAt(modelRow, 0),
                        DATE_FORMATTER);
                loadWeek(selectedWeek);
            }
        });

        panel.add(lblHint, "wrap");
        panel.add(new JScrollPane(historyTable), "grow");
        return panel;
    }

    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 1, fillx, insets 10", "[grow]"));
        panel.setBorder(BorderFactory.createTitledBorder("Điều hướng tuần"));

        lblCurrentWeek = new JLabel("Chưa chọn tuần");

        JButton btnPreviousWeek = new JButton("Tuần trước");
        btnPreviousWeek
                .addActionListener(e -> loadWeek((startDate != null ? startDate : LocalDate.now()).minusWeeks(1)));

        JButton btnCurrentWeek = new JButton("Tuần hiện tại");
        btnCurrentWeek.addActionListener(e -> loadWeek(LocalDate.now()));

        JButton btnNextWeek = new JButton("Tuần sau");
        btnNextWeek.addActionListener(e -> loadWeek((startDate != null ? startDate : LocalDate.now()).plusWeeks(1)));

        panel.add(lblCurrentWeek, "growx");
        panel.add(btnPreviousWeek, "growx");
        panel.add(btnCurrentWeek, "growx");
        panel.add(btnNextWeek, "growx");
        return panel;
    }

    private void loadWeek(LocalDate anyDateInWeek) {
        startDate = anyDateInWeek.with(DayOfWeek.MONDAY);
        updateWeekTitle();
        scheduleTableModel.setRowCount(0);

        Set<String> scheduleKeys = new HashSet<>();
        if (doctorId > 0) {
            List<DoctorWorkSchedule> schedules = doctorWorkScheduleBUS.getSchedulesForWeek(doctorId, startDate);
            for (DoctorWorkSchedule schedule : schedules) {
                scheduleKeys.add(schedule.getWorkDate() + "-" + schedule.getShift().name());
            }
        }

        for (int i = 0; i < 7; i++) {
            LocalDate date = startDate.plusDays(i);
            scheduleTableModel.addRow(new Object[] {
                    DATE_FORMATTER.format(date),
                    getVietnameseDay(date.getDayOfWeek()),
                    scheduleKeys.contains(date + "-" + WorkShift.MORNING.name()),
                    scheduleKeys.contains(date + "-" + WorkShift.AFTERNOON.name())
            });
        }

        selectWeekInHistory();

        if (doctorId <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Không tìm thấy hồ sơ bác sĩ gắn với tài khoản hiện tại.",
                    "Lỗi lịch bác sĩ",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveWeek() {
        if (doctorId <= 0 || startDate == null) {
            return;
        }

        try {
            List<DoctorWorkSchedule> schedules = new ArrayList<>();

            for (int row = 0; row < scheduleTableModel.getRowCount(); row++) {
                LocalDate date = startDate.plusDays(row);
                if (Boolean.TRUE.equals(scheduleTableModel.getValueAt(row, 2))) {
                    schedules.add(createSchedule(date, WorkShift.MORNING));
                }
                if (Boolean.TRUE.equals(scheduleTableModel.getValueAt(row, 3))) {
                    schedules.add(createSchedule(date, WorkShift.AFTERNOON));
                }
            }

            doctorWorkScheduleBUS.saveWeeklySchedule(doctorId, startDate, schedules);
            JOptionPane.showMessageDialog(this, "Lưu lịch khám tuần thành công.");
            refreshHistoryTable();
            loadWeek(startDate);
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi lưu lịch", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshHistoryTable() {
        historyTableModel.setRowCount(0);
        if (doctorId <= 0) {
            return;
        }

        for (WeekSummary summary : doctorWorkScheduleBUS.getRegisteredWeeks(doctorId)) {
            historyTableModel.addRow(new Object[] {
                    DATE_FORMATTER.format(summary.getStartDate()),
                    DATE_FORMATTER.format(summary.getStartDate().plusDays(6)),
                    summary.getTotalShifts()
            });
        }

        TableColumnUtils.setFixedWidth(historyTable, 0, 120);
        TableColumnUtils.setFixedWidth(historyTable, 1, 120);
        TableColumnUtils.setFixedWidth(historyTable, 2, 90);
        selectWeekInHistory();
    }

    private void selectWeekInHistory() {
        if (startDate == null || historyTableModel == null) {
            return;
        }

        suppressHistorySelectionEvent = true;
        historyTable.clearSelection();
        for (int i = 0; i < historyTableModel.getRowCount(); i++) {
            LocalDate weekStart = LocalDate.parse((String) historyTableModel.getValueAt(i, 0), DATE_FORMATTER);
            if (weekStart.equals(startDate)) {
                historyTable.setRowSelectionInterval(i, i);
                break;
            }
        }
        suppressHistorySelectionEvent = false;
    }

    private void updateWeekTitle() {
        String weekRange = DATE_FORMATTER.format(startDate) + " - " + DATE_FORMATTER.format(startDate.plusDays(6));
        schedulePanel.setBorder(BorderFactory.createTitledBorder("Sắp xếp lịch khám tuần " + weekRange));
        lblCurrentWeek.setText("Đang xem: " + weekRange);
        schedulePanel.revalidate();
        schedulePanel.repaint();
    }

    private DoctorWorkSchedule createSchedule(LocalDate date, WorkShift shift) {
        DoctorWorkSchedule schedule = new DoctorWorkSchedule();
        schedule.setDoctorId(doctorId);
        schedule.setWorkDate(date);
        schedule.setShift(shift);
        schedule.setAvailable(true);
        return schedule;
    }

    private String getVietnameseDay(DayOfWeek dayOfWeek) {
        return switch (dayOfWeek) {
            case MONDAY -> "Thứ 2";
            case TUESDAY -> "Thứ 3";
            case WEDNESDAY -> "Thứ 4";
            case THURSDAY -> "Thứ 5";
            case FRIDAY -> "Thứ 6";
            case SATURDAY -> "Thứ 7";
            case SUNDAY -> "Chủ nhật";
        };
    }
}
