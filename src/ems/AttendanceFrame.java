package ems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class AttendanceFrame extends JFrame implements ActionListener {
    public static ArrayList<String[]> attendanceList = new ArrayList<>();
    JTextField txtEmpId, txtDate;
    JComboBox<String> cmbStatus;
    JButton btnMark, btnClear;

    public AttendanceFrame() {
        setTitle("Employee Attendance");
        setSize(420, 260);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));
        ((JComponent)getContentPane()).setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        add(new JLabel("Employee ID:"));
        txtEmpId = new JTextField();
        add(txtEmpId);

        add(new JLabel("Date (DD/MM/YYYY):"));
        txtDate = new JTextField();
        add(txtDate);

        add(new JLabel("Status:"));
        cmbStatus = new JComboBox<>(new String[]{"Present", "Absent", "Leave"});
        add(cmbStatus);

        btnMark = new JButton("Mark Attendance");
        btnClear = new JButton("Clear");
        add(btnMark); add(btnClear);

        btnMark.addActionListener(this);
        btnClear.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnMark) {
            String empId = txtEmpId.getText();
            String date = txtDate.getText();
            String status = (String) cmbStatus.getSelectedItem();

            if (empId.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            attendanceList.add(new String[]{empId, date, status});
            JOptionPane.showMessageDialog(this, "Attendance marked!");
            txtEmpId.setText(""); txtDate.setText("");
        } else {
            txtEmpId.setText(""); txtDate.setText("");
        }
    }
}

