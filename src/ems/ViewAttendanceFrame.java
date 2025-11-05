package ems;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewAttendanceFrame extends JFrame {
    JTable table;

    public ViewAttendanceFrame() {
        setTitle("View Attendance");
        setSize(600, 350);
        setLocationRelativeTo(null);

        String[] cols = {"Employee ID", "Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        for (String[] a : AttendanceFrame.attendanceList) {
            model.addRow(a);
        }

        table = new JTable(model);
        add(new JScrollPane(table));
        setVisible(true);
    }
}
