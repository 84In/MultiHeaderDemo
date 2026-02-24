package com.truvantis.mutilrowdemo;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class MultiHeaderDemo extends JFrame {

    public MultiHeaderDemo() {
        setTitle("JTable với Multi‑Header");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 300);
        setLocationRelativeTo(null);

        // ----------- Dữ liệu mẫu ----------------
        Object[][] data = {
                {"A1", "B1", "C1", "D1"},
                {"A2", "B2", "C2", "D2"},
                {"A3", "B3", "C3", "D3"}
        };

        // 1️⃣ Tạo model
        DefaultTableModel model = new DefaultTableModel(data, new Object[]{"A", "B", "C", "D"});

        // 2️⃣ Tạo JTable
        JTable table = new JTable(model);

        // ----------- Multi‑Header -----------------
        // Tạo TableColumnModel tùy chỉnh
        DefaultTableColumnModel columnModel = new DefaultTableColumnModel();

        // Mỗi cột sẽ được đưa vào columnModel
        for (int i = 0; i < table.getColumnCount(); i++) {
            TableColumn col = new TableColumn(i);
            // Cấu hình cột (đặt tên, độ rộng)
            col.setHeaderValue(table.getColumnName(i));
            columnModel.addColumn(col);
        }

        // Gán columnModel vào table
        table.setColumnModel(columnModel);

        // 3️⃣ Tạo custom header renderer để có hai hàng tiêu đề
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new MultiRowHeaderRenderer());

        // ----------- Đưa vào JScrollPane ----------
        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        setVisible(true);
    }

    // ----------------- Renderer -----------------
    /**
     * Header renderer hiển thị hai hàng tiêu đề.
     * Hàng đầu tiên: “Group 1 / Group 2” (tùy thuộc vào vị trí cột).
     * Hàng thứ hai: tên cột thực tế (được lấy từ TableColumnModel).
     */
    static class MultiRowHeaderRenderer extends DefaultTableCellRenderer {
        // Thêm thông tin nhóm cột (định nghĩa trong render)
        private final String[] groupHeaders = {"Group 1", "Group 1", "Group 2", "Group 2"};

        public MultiRowHeaderRenderer() {
            setHorizontalAlignment(SwingConstants.CENTER);
            setVerticalAlignment(SwingConstants.TOP);
        }

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            // `row` luôn là 0 vì đây là header
            JLabel label = (JLabel) super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);

            // 1️⃣ Thiết lập màu nền và viền
            label.setOpaque(true);
            label.setBackground(new Color(230, 240, 255));
            label.setBorder(BorderFactory.createMatteBorder(
                    0, 1, 1, 1, Color.GRAY));

            // 2️⃣ Tạo text hiển thị hai dòng
            String group = groupHeaders[column];
            String colName = value.toString(); // tên cột thực tế colName
            label.setText("<html><center><span style=\"color:blue;\">" + group + "</span><br/>" + colName + "</center></html>");

            return label;
        }
    }

    // ----------------- Main --------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MultiHeaderDemo::new);
    }
}
