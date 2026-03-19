package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component;

import java.awt.Component;
import java.awt.Container;

import javax.swing.JTable;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;

public final class TableColumnUtils {

    private TableColumnUtils() {
    }

    public static void setFixedWidth(JTable table, int columnIndex, int width) {
        TableColumn column = table.getColumnModel().getColumn(columnIndex);
        column.setMinWidth(width);
        column.setMaxWidth(width);
        column.setPreferredWidth(width);
    }

    public static void packColumns(JTable table, int maxWidth, int... skipColumns) {
        for (int columnIndex = 0; columnIndex < table.getColumnCount(); columnIndex++) {
            if (contains(skipColumns, columnIndex)) {
                continue;
            }

            int preferredWidth = getHeaderWidth(table, columnIndex);
            int rowCount = Math.min(table.getRowCount(), 200);

            for (int row = 0; row < rowCount; row++) {
                TableCellRenderer renderer = table.getCellRenderer(row, columnIndex);
                Component component = table.prepareRenderer(renderer, row, columnIndex);
                preferredWidth = Math.max(preferredWidth, component.getPreferredSize().width + 16);
            }

            TableColumn column = table.getColumnModel().getColumn(columnIndex);
            column.setPreferredWidth(Math.min(preferredWidth, maxWidth));
        }
    }

    private static int getHeaderWidth(JTable table, int columnIndex) {
        TableColumn column = table.getColumnModel().getColumn(columnIndex);
        TableCellRenderer renderer = column.getHeaderRenderer();
        if (renderer == null) {
            renderer = table.getTableHeader().getDefaultRenderer();
        }
        Component component = renderer.getTableCellRendererComponent(
                table,
                column.getHeaderValue(),
                false,
                false,
                -1,
                columnIndex);
        return component.getPreferredSize().width + 20;
    }

    private static boolean contains(int[] values, int target) {
        for (int value : values) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }

    public static void applyStandardSizingRecursively(Container root) {
        for (Component component : root.getComponents()) {
            if (component instanceof JTable table) {
                applyStandardSizing(table);
            } else if (component instanceof Container container) {
                applyStandardSizingRecursively(container);
            }
        }
    }

    public static void applyStandardSizing(JTable table) {
        if (!(table.getColumnModel() instanceof DefaultTableColumnModel)) {
            return;
        }

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        for (int i = 0; i < table.getColumnCount(); i++) {
            Object headerValue = table.getColumnModel().getColumn(i).getHeaderValue();
            String header = headerValue == null ? "" : headerValue.toString().trim();

            if ("ID".equalsIgnoreCase(header)) {
                setFixedWidth(table, i, 55);
            } else if ("HSBA".equalsIgnoreCase(header) || "Mã toa".equalsIgnoreCase(header)) {
                setFixedWidth(table, i, 60);
            }
        }
    }
}
