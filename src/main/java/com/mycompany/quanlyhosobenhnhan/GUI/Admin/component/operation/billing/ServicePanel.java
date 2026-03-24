package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.billing;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

import com.mycompany.quanlyhosobenhnhan.BUS.billing.ServiceBUS;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;
import com.mycompany.quanlyhosobenhnhan.util.TableColumnUtils;

import net.miginfocom.swing.MigLayout;

public class ServicePanel extends JPanel {
    private final ServiceBUS serviceBUS = new ServiceBUS();

    private JComboBox<Service> cboServiceSuggestions;
    private final DefaultComboBoxModel<Service> suggestionModel = new DefaultComboBoxModel<>();
    private JTable serviceTable;
    private DefaultTableModel serviceTableModel;
    private JButton btnAdd;
    private JButton btnDelete;
    private Timer searchDebounceTimer;
    private JTextField serviceEditor;
    private final List<Service> currentSuggestions = new ArrayList<>();

    public ServicePanel() {
        initUI();
        initDebounce();
    }

    private void initUI() {
        setLayout(new MigLayout("fill, insets 12, wrap 1", "[grow, fill]", "[]10[grow, fill]"));
        setBorder(BorderFactory.createTitledBorder("Services"));

        add(createInputPanel(), "growx");
        add(createTablePane(), "grow");
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 0", "[95::110, right][grow, fill][pref!][pref!]", "[]"));

        panel.add(new JLabel("Dịch vụ:"));

        cboServiceSuggestions = new JComboBox<>();
        cboServiceSuggestions.setModel(suggestionModel);
        cboServiceSuggestions.setEditable(true);
        cboServiceSuggestions.setRenderer(new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Service service) {
                    setText(service.getServiceName());
                } else {
                    setText("");
                }
                return this;
            }
        });
        serviceEditor = (JTextField) cboServiceSuggestions.getEditor().getEditorComponent();
        bindSearch();
        bindSelection();
        addFullListOnArrowClick(cboServiceSuggestions);
        panel.add(cboServiceSuggestions, "growx");

        btnAdd = new JButton("Thêm");
        btnAdd.addActionListener(e -> addSelectedService());
        panel.add(btnAdd, "w 90!");

        btnDelete = new JButton("Delete");
        btnDelete.setEnabled(false);
        btnDelete.addActionListener(e -> removeSelectedService());
        panel.add(btnDelete, "w 90!");

        return panel;
    }

    private JScrollPane createTablePane() {
        serviceTableModel = new DefaultTableModel(new String[] { "Service ID", "Service Name", "Price" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        serviceTable = new JTable(serviceTableModel);
        serviceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        serviceTable.setRowHeight(28);
        serviceTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                btnDelete.setEnabled(serviceTable.getSelectedRow() >= 0);
            }
        });

        TableColumnUtils.setFixedWidth(serviceTable, 0, 90);
        TableColumnUtils.setFixedWidth(serviceTable, 2, 120);

        return new JScrollPane(serviceTable);
    }

    private void initDebounce() {
        searchDebounceTimer = new Timer(300, e -> searchService());
        searchDebounceTimer.setRepeats(false);
    }

    private void debounceSearch() {
        searchDebounceTimer.restart();
    }

    private void bindSearch() {
        serviceEditor.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                debounceSearch();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                debounceSearch();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                debounceSearch();
            }
        });

        serviceEditor.addActionListener(e -> addSelectedService());
    }

    private void searchService() {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(this::searchService);
            return;
        }

        if (serviceEditor == null || cboServiceSuggestions == null) {
            return;
        }

        String keyword = serviceEditor.getText().trim();
        if (keyword.isEmpty()) {
            suggestionModel.removeAllElements();
            currentSuggestions.clear();
            return;
        }

        List<Service> services = serviceBUS.searchByKeyword(keyword);
        currentSuggestions.clear();
        currentSuggestions.addAll(services);
        suggestionModel.removeAllElements();
        for (Service service : services) {
            suggestionModel.addElement(service);
        }
        serviceEditor.setCaretPosition(serviceEditor.getText().length());
    }

    // Removed: updateSuggestionModel and getSuggestionModel - inlined to
    // searchService with single model

    private void addSelectedService() {
        Service selectedService = null;
        Object selected = cboServiceSuggestions.getSelectedItem();
        if (selected instanceof Service service) {
            selectedService = service;
        } else if (!currentSuggestions.isEmpty()) {
            selectedService = currentSuggestions.get(0);
        }

        if (selectedService == null) {
            return;
        }

        addServiceToTable(selectedService);
        clearSearchInput();
    }

    private void addServiceToTable(Service service) {
        if (service == null) {
            return;
        }

        int existingRow = findRowByServiceId(service.getId());
        Object[] rowData = new Object[] {
                service.getId(),
                service.getServiceName(),
                formatMoney(service.getPrice())
        };

        if (existingRow >= 0) {
            for (int column = 0; column < rowData.length; column++) {
                serviceTableModel.setValueAt(rowData[column], existingRow, column);
            }
            serviceTable.setRowSelectionInterval(existingRow, existingRow);
        } else {
            serviceTableModel.addRow(rowData);
            int lastRow = serviceTableModel.getRowCount() - 1;
            serviceTable.setRowSelectionInterval(lastRow, lastRow);
        }

        TableColumnUtils.packColumns(serviceTable, 220, 0, 2);
    }

    private int findRowByServiceId(int serviceId) {
        for (int row = 0; row < serviceTableModel.getRowCount(); row++) {
            Object value = serviceTableModel.getValueAt(row, 0);
            if (value instanceof Integer currentId && currentId == serviceId) {
                return row;
            }
        }
        return -1;
    }

    private void clearSearchInput() {
        serviceEditor.setText("");
        suggestionModel.removeAllElements();
        currentSuggestions.clear();
    }

    private void addFullListOnArrowClick(JComboBox<Service> comboBox) {
        comboBox.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
                JTextField editor = (JTextField) comboBox.getEditor().getEditorComponent();
                if (editor.getText().trim().isEmpty() && suggestionModel.getSize() == 0) {
                    List<Service> services = serviceBUS.getAll();
                    currentSuggestions.clear();
                    currentSuggestions.addAll(services);
                    suggestionModel.removeAllElements();
                    for (Service service : services) {
                        suggestionModel.addElement(service);
                    }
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

    private void bindSelection() {
        cboServiceSuggestions.addActionListener(e -> {
            Object selected = cboServiceSuggestions.getSelectedItem();
            if (selected instanceof Service service) {
                serviceEditor.setText(service.getServiceName());
                serviceEditor.setCaretPosition(serviceEditor.getText().length());
            }
        });
    }

    private void removeSelectedService() {
        int selectedRow = serviceTable.getSelectedRow();
        if (selectedRow < 0) {
            return;
        }
        int modelRow = serviceTable.convertRowIndexToModel(selectedRow);
        serviceTableModel.removeRow(modelRow);
        btnDelete.setEnabled(serviceTable.getSelectedRow() >= 0);
    }

    public List<Integer> getSelectedServiceIds() {
        return java.util.stream.IntStream.range(0, serviceTableModel.getRowCount())
                .map(row -> (int) serviceTableModel.getValueAt(row, 0))
                .boxed()
                .toList();
    }

    public JTable getServiceTable() {
        return serviceTable;
    }

    public DefaultTableModel getServiceTableModel() {
        return serviceTableModel;
    }

    private String formatMoney(BigDecimal value) {
        return value == null ? "0" : value.stripTrailingZeros().toPlainString();
    }
}
