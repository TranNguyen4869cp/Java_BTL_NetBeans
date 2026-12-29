package QL_HSBN_UI;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

/**
 * Tien ich dinh dang giao dien phang Minimalist Medical cho cac component Swing chuan.
 * Khong tao custom component de dam bao NetBeans GUI Builder keo tha 100%.
 */
public final class UITheme {

    public static final Color PRIMARY_TEAL = new Color(0x17, 0x6B, 0x67);      // #176B67
    public static final Color SECONDARY_MINT = new Color(0xDC, 0xEF, 0xEB);    // #DCEFEB
    public static final Color BG_MAIN = new Color(0xF4, 0xF6, 0xF8);           // #F4F6F8
    public static final Color BG_WHITE = new Color(0xFF, 0xFF, 0xFF);          // #FFFFFF
    public static final Color TEXT_PRIMARY = new Color(0x24, 0x34, 0x47);      // #243447
    public static final Color BORDER_COLOR = new Color(0xD5, 0xDF, 0xE5);      // #D5DFE5

    public static final Color BTN_ADD = new Color(0x21, 0x8C, 0x74);           // #218C74
    public static final Color BTN_UPDATE = new Color(0x34, 0x78, 0xB8);        // #3478B8
    public static final Color BTN_DELETE = new Color(0xD9, 0x53, 0x4F);        // #D9534F
    public static final Color BTN_REFRESH = new Color(0x64, 0x74, 0x8B);       // #64748B
    public static final Color WARNING_AMBER = new Color(0xB4, 0x53, 0x09);

    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 13);

    private UITheme() {
    }

    public static void setupLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("Button.gradient", null);
            UIManager.put("ScrollBar.width", 10);
            UIManager.put("TabbedPane.selected", SECONDARY_MINT);
            UIManager.put("TabbedPane.contentAreaColor", BG_WHITE);
            UIManager.put("ComboBox.background", BG_WHITE);
            UIManager.put("ComboBox.foreground", TEXT_PRIMARY);
            UIManager.put("ComboBox.selectionBackground", SECONDARY_MINT);
            UIManager.put("ComboBox.selectionForeground", TEXT_PRIMARY);
            UIManager.put("Table.gridColor", BORDER_COLOR);
            UIManager.put("Table.selectionBackground", SECONDARY_MINT);
            UIManager.put("Table.selectionForeground", TEXT_PRIMARY);
        } catch (Exception ignored) {
        }
    }

    public static void flattenButtons(Component root) {
        if (root instanceof JButton btn) {
            btn.setUI(new BasicButtonUI());
            btn.setFocusPainted(false);
            btn.setOpaque(true);
        }
        if (root instanceof java.awt.Container container) {
            for (Component child : container.getComponents()) {
                flattenButtons(child);
            }
        }
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT_REGULAR);
        table.setForeground(TEXT_PRIMARY);
        table.setBackground(BG_WHITE);
        table.setGridColor(BORDER_COLOR);
        table.setShowGrid(true);
        table.setRowHeight(28);
        table.setSelectionBackground(SECONDARY_MINT);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 32));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        tbl, value, isSelected, hasFocus, row, column);
                lbl.setBackground(SECONDARY_MINT);
                lbl.setForeground(TEXT_PRIMARY);
                lbl.setFont(FONT_BOLD);
                lbl.setOpaque(true);
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 2, 1, PRIMARY_TEAL),
                        BorderFactory.createEmptyBorder(4, 8, 4, 8)
                ));
                return lbl;
            }
        });

        TableCellRenderer cellRenderer = new TableCellRenderer() {
            private final JLabel lbl = new JLabel();

            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                lbl.setOpaque(true);
                lbl.setText(value == null ? "" : value.toString());
                lbl.setFont(FONT_REGULAR);
                lbl.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                if (isSelected) {
                    lbl.setBackground(SECONDARY_MINT);
                    lbl.setForeground(TEXT_PRIMARY);
                } else {
                    lbl.setBackground(BG_WHITE);
                    lbl.setForeground(TEXT_PRIMARY);
                }
                return lbl;
            }
        };
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
        if (table.getRowCount() > 0 && table.getSelectedRow() < 0) {
            table.setRowSelectionInterval(0, 0);
        }
    }

    public static void setColumnWidths(JTable table, int... widths) {
        for (int i = 0; i < widths.length && i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
    }

    public static void applyStatusRenderer(JTable table, int... columns) {
        TableCellRenderer statusRenderer = new TableCellRenderer() {
            private final JLabel lbl = new JLabel();

            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                String text = value == null ? "" : value.toString();
                lbl.setOpaque(true);
                lbl.setText(text);
                lbl.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                lbl.setBackground(isSelected ? SECONDARY_MINT : BG_WHITE);

                String lower = text.toLowerCase();
                if (lower.contains("hết hạn") || lower.contains("đã hủy") || lower.contains("bất thường")
                        || lower.contains("cảnh báo") || lower.contains("sắp hết") || lower.contains("ngừng")) {
                    lbl.setForeground(BTN_DELETE);
                    lbl.setFont(FONT_BOLD);
                } else if (lower.contains("còn hạn") || lower.contains("đã xác nhận") || lower.contains("hoàn thành")
                        || lower.contains("bình thường") || lower.contains("đang làm việc")
                        || lower.contains("hoạt động") || lower.contains("đủ tồn") || lower.contains("đã có kết quả")) {
                    lbl.setForeground(BTN_ADD);
                    lbl.setFont(FONT_BOLD);
                } else if (lower.contains("chờ") || lower.contains("tạm")) {
                    lbl.setForeground(WARNING_AMBER);
                    lbl.setFont(FONT_BOLD);
                } else if (lower.contains("đang khám") || lower.contains("chuyển khám")) {
                    lbl.setForeground(BTN_UPDATE);
                    lbl.setFont(FONT_BOLD);
                } else {
                    lbl.setForeground(TEXT_PRIMARY);
                    lbl.setFont(FONT_REGULAR);
                }
                return lbl;
            }
        };
        for (int col : columns) {
            if (col >= 0 && col < table.getColumnCount()) {
                table.getColumnModel().getColumn(col).setCellRenderer(statusRenderer);
            }
        }
    }

    public static void styleInputs(JComponent root) {
        flattenButtons(root);
    }
}
